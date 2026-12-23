package com.trendyol.design.core.quantitypicker

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.vector.ImageVector
import com.trendyol.design.core.annotation.ExperimentalKompostoApi
import com.trendyol.design.core.icon.KPIcons
import com.trendyol.design.core.icon.icons.fill.Plus
import com.trendyol.design.core.icon.icons.fill.Subtract
import com.trendyol.design.core.icon.icons.fill.Trash

/**
 * Immutable icon configuration for [KPQuantityPicker].
 *
 * @param addIcon [ImageVector] displayed for the increment action. Defaults to [KPIcons.Fill.Plus].
 * @param subtractIcon [ImageVector] displayed for the decrement action when `currentQuantity > 1`.
 * Defaults to [KPIcons.Fill.Subtract].
 * @param removeIcon Optional [ImageVector] displayed when `currentQuantity <= 1`. When `null`, [subtractIcon]
 * is used instead. Defaults to [KPIcons.Fill.Trash].
 */
@ExperimentalKompostoApi
@Immutable
public data class KPQuantityPickerIcons(
    public val addIcon: ImageVector = KPIcons.Fill.Plus,
    public val subtractIcon: ImageVector = KPIcons.Fill.Subtract,
    public val removeIcon: ImageVector? = KPIcons.Fill.Trash,
)
