package ru.nb.shine

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import ru.nb.shine.di.initKoin

fun main() {
    initKoin()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Shine",
        ) {
            App()
        }
    }
}