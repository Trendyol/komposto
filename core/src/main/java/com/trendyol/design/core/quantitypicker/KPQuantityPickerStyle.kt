package com.trendyol.design.core.quantitypicker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.trendyol.design.core.annotation.ExperimentalKompostoApi

/**
 * Predefined [QuantityPickerStyle] variants for [KPQuantityPicker].
 */
@ExperimentalKompostoApi
@Immutable
public sealed interface KPQuantityPickerStyle : QuantityPickerStyle {

    /**
     * Standard Komposto quantity picker style using Primary theme tokens, gray border (`colorBorder`),
     * `12.sp` bold quantity typography, and `85.dp x 30.dp` default expanded dimensions.
     */
    public data object Default : KPQuantityPickerStyle {

        override val colors: KPQuantityPickerColors
            @Composable
            get() = KPQuantityPickerDefaults.colors()

        override val textStyle: TextStyle
            @Composable
            get() = KPQuantityPickerDefaults.textStyle

        override val shape: Shape
            get() = KPQuantityPickerDefaults.shape

        override val borderWidth: Dp
            get() = KPQuantityPickerDefaults.borderWidth

        override val defaultWidth: Dp
            get() = KPQuantityPickerDefaults.defaultWidth

        override val defaultHeight: Dp
            get() = KPQuantityPickerDefaults.defaultHeight
    }
}
