@file:OptIn(ExperimentalKompostoApi::class)

package com.trendyol.design.core.quantitypicker

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.trendyol.design.core.annotation.ExperimentalKompostoApi

internal data class KPQuantityPickerPreviewState(
    val quantityData: KPQuantityPickerData,
    val direction: KPQuantityPickerDirection = KPQuantityPickerDirection.Horizontal,
    val showLoading: Boolean = false,
    val useFilledCollapsed: Boolean = false,
)

internal class KPQuantityPickerPreviewParameterProvider :
    PreviewParameterProvider<KPQuantityPickerPreviewState> {
    override val values: Sequence<KPQuantityPickerPreviewState> = sequenceOf(
        KPQuantityPickerPreviewState(
            quantityData = KPQuantityPickerData(currentQuantity = 0),
        ),
        KPQuantityPickerPreviewState(
            quantityData = KPQuantityPickerData(currentQuantity = 0),
            useFilledCollapsed = true,
        ),
        KPQuantityPickerPreviewState(
            quantityData = KPQuantityPickerData(currentQuantity = 1),
        ),
        KPQuantityPickerPreviewState(
            quantityData = KPQuantityPickerData(currentQuantity = 2),
        ),
        KPQuantityPickerPreviewState(
            quantityData = KPQuantityPickerData(currentQuantity = PREVIEW_MULTI_DIGIT_QUANTITY),
        ),
        KPQuantityPickerPreviewState(
            quantityData = KPQuantityPickerData(
                currentQuantity = PREVIEW_MAX_QUANTITY,
                maxQuantity = PREVIEW_MAX_QUANTITY,
            ),
        ),
        KPQuantityPickerPreviewState(
            quantityData = KPQuantityPickerData(
                currentQuantity = 2,
                minQuantity = 2,
            ),
        ),
        KPQuantityPickerPreviewState(
            quantityData = KPQuantityPickerData(currentQuantity = 2),
            showLoading = true,
        ),
        KPQuantityPickerPreviewState(
            quantityData = KPQuantityPickerData(currentQuantity = 1),
            direction = KPQuantityPickerDirection.Vertical,
        ),
        KPQuantityPickerPreviewState(
            quantityData = KPQuantityPickerData(
                currentQuantity = PREVIEW_MAX_QUANTITY,
                maxQuantity = PREVIEW_MAX_QUANTITY,
            ),
            direction = KPQuantityPickerDirection.Vertical,
        ),
        KPQuantityPickerPreviewState(
            quantityData = KPQuantityPickerData(currentQuantity = 2),
            direction = KPQuantityPickerDirection.Vertical,
            showLoading = true,
        ),
    )
}

private const val PREVIEW_MAX_QUANTITY = 5
private const val PREVIEW_MULTI_DIGIT_QUANTITY = 99
