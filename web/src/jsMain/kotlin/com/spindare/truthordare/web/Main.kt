package com.spindare.truthordare.web

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*
import org.jetbrains.compose.web.renderComposable
import com.spindare.truthordare.web.ui.App
import com.spindare.truthordare.web.ui.theme.SpinAndDareTheme

fun main() {
    renderComposable(rootElementId = "root") {
        SpinAndDareTheme {
            Surface(
                modifier = Modifier.fillMaxSize()
            ) {
                App()
            }
        }
    }
}

