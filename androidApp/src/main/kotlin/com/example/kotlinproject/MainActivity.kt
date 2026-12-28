package com.example.kotlinproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App()
        }

        // Arrange: preparar
        val devices = listOf(Device("Z", false))
        val expected: List<String> = devices.filter{ device -> device.connected }.map { device -> device.name ?: "Unnamed" }

        // Act: ejecutar
        val actual = connectedNames(devices)

    }
}

val devices = listOf(
    Device("A", true),
    Device(null, false),
    Device("C", true),
    Device(null, true)
)

private fun connectedNames(devices: List<Device>): List<String> {
    return devices.filter{ device -> device.connected }.map { device -> device.name ?: "Unnamed" }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}