package com.trendyol.design.core.icon.icons.fill

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.trendyol.design.core.icon.KPIcon
import com.trendyol.design.core.icon.KPIconSize
import com.trendyol.design.core.icon.KPIcons

@Preview
@Composable
private fun PlusPreview() {
    KPIcon(imageVector = KPIcons.Fill.Plus, size = KPIconSize.XXXLarge)
}

public val KPIcons.Fill.Plus: ImageVector by lazy {
    ImageVector.Builder(
        name = "Plus",
        defaultWidth = 12.dp,
        defaultHeight = 12.dp,
        viewportWidth = 12f,
        viewportHeight = 12f,
    ).apply {
        path(
            fill = SolidColor(Color(0xFF666666)),
            fillAlpha = 1.0f,
            stroke = null,
            strokeAlpha = 1.0f,
            strokeLineWidth = 1.0f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Miter,
            strokeLineMiter = 1.0f,
            pathFillType = PathFillType.NonZero,
        ) {
            moveTo(10.686f, 7.316f)
            horizontalLineTo(7.317f)
            verticalLineTo(10.691f)
            curveTo(7.317f, 11.42f, 6.724f, 12f, 6.003f, 12f)
            curveTo(5.282f, 12f, 4.683f, 11.42f, 4.683f, 10.691f)
            verticalLineTo(7.316f)
            horizontalLineTo(1.314f)
            curveTo(0.593f, 7.316f, 0f, 6.729f, 0f, 6f)
            curveTo(0f, 5.271f, 0.593f, 4.684f, 1.314f, 4.684f)
            horizontalLineTo(4.683f)
            verticalLineTo(1.316f)
            curveTo(4.683f, 0.594f, 5.276f, 0f, 6.003f, 0f)
            curveTo(6.731f, 0f, 7.317f, 0.594f, 7.317f, 1.316f)
            verticalLineTo(4.684f)
            horizontalLineTo(10.686f)
            curveTo(11.414f, 4.684f, 12f, 5.278f, 12f, 6f)
            curveTo(12f, 6.729f, 11.414f, 7.316f, 10.686f, 7.316f)
            close()
        }
    }.build()
}
