package com.example.pantrypal.ml

import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions

class OcrProcessor {

    fun processBill(
        image: InputImage,
        onTextReady: (String) -> Unit
    ) {

        val recognizer = TextRecognition
            .getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

        recognizer.process(image)
            .addOnSuccessListener { visionText ->
                onTextReady(visionText.text)
            }
    }
}
