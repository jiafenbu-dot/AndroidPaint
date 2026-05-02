package com.jiafenbu.androidpaint.ui.toolbar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// 预置颜色
val presetColors = listOf(
    0xFF000000, 0xFFFFFFFF, 0xFFFF0000, 0xFF00FF00,
    0xFF0000FF, 0xFFFFFF00, 0xFFFF00FF, 0xFF00FFFF,
    0xFF808080, 0xFF8B4513, 0xFFFFA500, 0xFF800080
)

@Composable
fun ToolBar(
    selectedColor: Int,
    onColorChange: (Int) -> Unit,
    brushSize: Float,
    onBrushSizeChange: (Float) -> Unit,
    currentTool: String,
    onToolChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5))
            .padding(8.dp)
    ) {
        // 工具行
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 笔刷类型
            FilterChip(
                selected = currentTool == "pen",
                onClick = { onToolChange("pen") },
                label = { Text("✏️") }
            )
            FilterChip(
                selected = currentTool == "marker",
                onClick = { onToolChange("marker") },
                label = { Text("🖊️") }
            )
            FilterChip(
                selected = currentTool == "eraser",
                onClick = { onToolChange("eraser") },
                label = { Text("🧹") }
            )

            Spacer(modifier = Modifier.weight(1f))

            // 撤销按钮
            IconButton(onClick = { /* TODO: undo */ }) {
                Icon(Icons.Default.Undo, contentDescription = "撤销")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 笔刷大小
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("笔刷大小", style = MaterialTheme.typography.bodySmall)
            Slider(
                value = brushSize,
                onValueChange = onBrushSizeChange,
                valueRange = 1f..50f,
                modifier = Modifier.weight(1f)
            )
            Text("${brushSize.toInt()}", style = MaterialTheme.typography.bodySmall)
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 颜色选择
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            presetColors.forEach { color ->
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(Color(color))
                        .then(
                            if (selectedColor == color) {
                                Modifier.padding(2.dp)
                            } else Modifier
                        )
                        .let { mod ->
                            mod.clickable { onColorChange(color) }
                        }
                )
            }
        }
    }
}

private fun Modifier.clickable(onClick: () -> Unit): Modifier {
    return this.then(
        Modifier
    )
}