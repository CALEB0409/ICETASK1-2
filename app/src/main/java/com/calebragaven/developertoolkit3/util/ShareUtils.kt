package com.calebragaven.developertoolkit3.util

import android.content.Context
import android.content.Intent
import com.calebragaven.developertoolkit3.model.DeviceInfo

fun shareDeviceInfo(context: Context, device: DeviceInfo) {
    val text = """
        Device: ${device.name}
        Brand: ${device.brand}
        Category: ${device.category}
        Price: R${"%.2f".format(device.price)}
    """.trimIndent()

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }

    context.startActivity(Intent.createChooser(intent, "Share device"))
}