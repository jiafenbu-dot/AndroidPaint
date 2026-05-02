package com.jiafenbu.androidpaint.ui.canvas

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

data class DrawPath(
    val path: Path,
    val color: Color,
    val strokeWidth: Float
)

@Composable
fun DrawingCanvas(
    modifier: Modifier = Modifier,
    selectedColor: Int = 0xFF000000.toInt(),
    brushSize: Float = 8f,
    currentTool: String = "pen"
) {
    var paths by remember { mutableStateOf(listOf<DrawPath>()) }
    var currentPath by remember { mutableStateOf<Path?>(null) }

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .pointerInput(true) {
                detectDragGestures(
                    onDragStart = { offset ->
                        val newPath = Path().apply {
                            moveTo(offset.x, offset.y)
                        }
                        currentPath = newPath
                    },
                    onDrag = { change, _ ->
                        change.consume()
                        val newPath = currentPath?.apply {
                            lineTo(change.position.x, change.position.y)
                        }
                        currentPath = newPath
                    },
                    onDragEnd = {
                        currentPath?.let {
                            paths = paths + DrawPath(
                                path = it,
                                color = Color(selectedColor),
                                strokeWidth = brushSize
                            )
                        }
                        currentPath = null
                    }
                )
            }
    ) {
        // 绘制已完成的路径
        paths.forEach { drawPath ->
            drawPath(
                path = drawPath.path,
                color = drawPath.color,
                style = Stroke(
                    width = drawPath.strokeWidth,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )
        }

        // 绘制当前路径
        currentPath?.let { path ->
            drawPath(
                path = path,
                color = Color(selectedColor),
                style = Stroke(
                    width = brushSize,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )
        }
    }
}