package com.example.pantrypal.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.media.Image
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.example.pantrypal.data.DatabaseProvider
import com.example.pantrypal.data.normalizeItems
import com.example.pantrypal.entities.GroceryItem
import com.example.pantrypal.repository.GroceryRepository
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScanBillScreen() {

    // ---------- STATE ----------
    var scannedItems by remember { mutableStateOf<List<String>>(emptyList()) }
    var showResult by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var imageCapture: ImageCapture? by remember { mutableStateOf(null) }
    val scope = rememberCoroutineScope()
    // ---------- PERMISSION ----------
    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val launcher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted -> hasPermission = granted }

    LaunchedEffect(Unit) {
        if (!hasPermission) launcher.launch(Manifest.permission.CAMERA)
    }

    if (!hasPermission) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Camera permission required")
        }
        return
    }

    // ---------- CAMERA UI ----------
    Box(Modifier.fillMaxSize()) {

        // 📸 Camera Preview
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { ctx ->

                val previewView = PreviewView(ctx)

                val cameraProviderFuture =
                    ProcessCameraProvider.getInstance(ctx)

                cameraProviderFuture.addListener({

                    val cameraProvider = cameraProviderFuture.get()

                    val preview = Preview.Builder().build().also {
                        it.setSurfaceProvider(previewView.surfaceProvider)
                    }

                    val capture = ImageCapture.Builder().build()
                    imageCapture = capture

                    cameraProvider.unbindAll()

                    cameraProvider.bindToLifecycle(
                        lifecycleOwner,
                        CameraSelector.DEFAULT_BACK_CAMERA,
                        preview,
                        capture
                    )

                }, ContextCompat.getMainExecutor(ctx))

                previewView
            }
        )

        // 🔘 Capture Button
        Button(
            onClick = {

                val capture = imageCapture ?: return@Button

                capture.takePicture(
                    ContextCompat.getMainExecutor(context),
                    object : ImageCapture.OnImageCapturedCallback() {

                        override fun onCaptureSuccess(image: ImageProxy) {

                            processImage(image) { text ->

                                val raw = extractItems(text)
                                val normalized = normalizeItems(raw)

                                scannedItems = normalized
                                showResult = true
                            }

                            image.close()
                        }

                        override fun onError(exc: ImageCaptureException) {
                            Log.e("Scan", "Capture failed", exc)
                        }
                    }
                )
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(24.dp)
        ) {
            Text("Scan Bill")
        }
    }

    // ---------- RESULT BOTTOM SHEET ----------
    if (showResult) {

        ModalBottomSheet(
            onDismissRequest = { showResult = false }
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    "Detected Items",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(Modifier.height(12.dp))

//                LazyColumn {
//
//                    items(scannedItems) { item ->
//                        Text(
//                            text = "• $item",
//                            modifier = Modifier.padding(8.dp)
//                        )
//                    }
//                }
                LazyColumn(
                    modifier = Modifier.heightIn(max = 300.dp)
                ) {
                    items(scannedItems) { item ->
                        Text("• $item", modifier = Modifier.padding(8.dp))
                    }
                }
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = {

                        val groceryItems = toGroceryItems(scannedItems)

                        scope.launch(Dispatchers.IO) {

                            val db = DatabaseProvider.getDatabase(context)
                            val repo = GroceryRepository(db.groceryDao())

                            repo.updateGrocery(groceryItems)

                            Log.d("DB_TEST", "Saved to DB")

                            // Switch to Main thread to close sheet
                            launch(Dispatchers.Main) {
                                showResult = false
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add to Grocery")
                }
            }
        }
    }
}

///////////////////////////////////////////////////////////////////////////
// OCR PROCESSING
///////////////////////////////////////////////////////////////////////////

fun processImage(
    image: ImageProxy,
    onResult: (String) -> Unit
) {

    val mediaImage: Image? = image.image

    if (mediaImage == null) {
        onResult("No image data")
        return
    }

    val inputImage = InputImage.fromMediaImage(
        mediaImage,
        image.imageInfo.rotationDegrees
    )

    val recognizer =
        TextRecognition.getClient(
            TextRecognizerOptions.DEFAULT_OPTIONS
        )

    recognizer.process(inputImage)
        .addOnSuccessListener { visionText ->
            onResult(visionText.text)
        }
        .addOnFailureListener {
            onResult("Failed to read text")
        }
}

///////////////////////////////////////////////////////////////////////////
// TEXT → ITEMS PARSER
///////////////////////////////////////////////////////////////////////////

fun extractItems(text: String): List<String> {

    val items = mutableListOf<String>()

    text.lines().forEach { line ->

        val clean = line.trim()

        if (
            clean.isNotEmpty() &&
            clean.any { it.isLetter() }
        ) {
            items.add(clean)
        }
    }

    return items
}

///////////////////////////////////////////////////////////////////////////
// CONVERT TO DB ENTITY
///////////////////////////////////////////////////////////////////////////

fun toGroceryItems(names: List<String>): List<GroceryItem> {

    return names.map {
        GroceryItem(
            name = it,
            quantity = 1f,
            unit = "pcs",
            expiryDate = null
        )
    }
}