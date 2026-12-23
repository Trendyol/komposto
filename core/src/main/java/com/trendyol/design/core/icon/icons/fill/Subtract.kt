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
private fun SubtractPreview() {
    KPIcon(imageVector = KPIcons.Fill.Subtract, size = KPIconSize.XXXLarge)
}

public val KPIcons.Fill.Subtract: ImageVector by lazy {
    ImageVector.Builder(
        name = "Subtract",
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
            moveTo(0f, 6f)
            curveTo(0f, 5.183f, 0.663f, 4.52f, 1.48f, 4.52f)
            horizontalLineTo(10.52f)
            curveTo(11.337f, 4.52f, 12f, 5.183f, 12f, 6f)
            curveTo(12f, 6.817f, 11.337f, 7.48f, 10.52f, 7.48f)
            horizontalLineTo(1.48f)
            curveTo(0.663f, 7.48f, 0f, 6.817f, 0f, 6f)
            close()
        }
    }.build()
}
