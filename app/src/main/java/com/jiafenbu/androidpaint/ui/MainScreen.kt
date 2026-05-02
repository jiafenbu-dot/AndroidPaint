package com.jiafenbu.androidpaint.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jiafenbu.androidpaint.ui.canvas.DrawingCanvas
import com.jiafenbu.androidpaint.ui.toolbar.ToolBar

@Composable
fun MainScreen() {
    var selectedColor by remember { mutableStateOf(0xFF000000.toInt()) }
    var brushSize by remember { mutableFloatStateOf(8f) }
    var currentTool by remember { mutableStateOf("pen") }

    Column(modifier = Modifier.fillMaxSize()) {
        // 工具栏
        ToolBar(
            selectedColor = selectedColor,
            onColorChange = { selectedColor = it },
            brushSize = brushSize,
            onBrushSizeChange = { brushSize = it },
            currentTool = currentTool,
            onToolChange = { currentTool = it }
        )

        // 画布
        DrawingCanvas(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(8.dp),
            selectedColor = selectedColor,
            brushSize = brushSize,
            currentTool = currentTool
        )
    }
}