
package com.example.a193251_drnorizal_lab1

import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.barcode.BarcodeScanner
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.common.InputImage

class QrCodeAnalyzer(
    private val onQrCodeDetected: (String) -> Unit
) : ImageAnalysis.Analyzer {

    private val options = BarcodeScannerOptions.Builder()
        .setBarcodeFormats(Barcode.FORMAT_QR_CODE)
        .build()

    private val scanner: BarcodeScanner =
        BarcodeScanning.getClient(options)

    private var lastScannedValue: String? = null
    private var lastScanTime = 0L

    override fun analyze(imageProxy: ImageProxy) {

        val mediaImage = imageProxy.image

        if (mediaImage == null) {
            imageProxy.close()
            return
        }

        val image = InputImage.fromMediaImage(
            mediaImage,
            imageProxy.imageInfo.rotationDegrees
        )

        scanner.process(image)
            .addOnSuccessListener { barcodes ->

                val result = barcodes.firstOrNull {
                    it.rawValue != null
                }?.rawValue

                if (result != null) {

                    val currentTime = System.currentTimeMillis()

                    val shouldNotify = synchronized(this) {
                        if (
                            result != lastScannedValue ||
                            currentTime - lastScanTime >= 2000
                        ) {
                            lastScannedValue = result
                            lastScanTime = currentTime
                            true
                        } else {
                            false
                        }
                    }

                    if (shouldNotify) {
                        onQrCodeDetected(result)
                    }
                }
            }
            .addOnFailureListener {
                // Ignore individual scanning errors.
            }
            .addOnCompleteListener {
                imageProxy.close()
            }
    }

    fun close() {
        scanner.close()
    }
}
