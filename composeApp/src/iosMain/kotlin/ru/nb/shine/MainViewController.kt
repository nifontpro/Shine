package ru.nb.shine

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController
import ru.nb.shine.di.initKoin

fun MainViewController(): UIViewController {
    initKoin()
    return ComposeUIViewController { App() }
}