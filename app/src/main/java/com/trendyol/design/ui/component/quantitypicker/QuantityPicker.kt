@file:OptIn(ExperimentalKompostoApi::class)

package com.trendyol.design.ui.component.quantitypicker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.airbnb.android.showkase.annotation.ShowkaseComposable
import com.trendyol.design.core.annotation.ExperimentalKompostoApi
import com.trendyol.design.core.quantitypicker.KPQuantityPicker
import com.trendyol.design.core.quantitypicker.KPQuantityPickerData
import com.trendyol.design.core.quantitypicker.KPQuantityPickerDefaults
import com.trendyol.design.core.quantitypicker.KPQuantityPickerDirection
import com.trendyol.design.ui.component.common.Component
import com.trendyol.design.ui.component.common.Group
import com.trendyol.design.ui.theme.TrendyolTheme
import com.trendyol.theme.KPDesign
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Preview(showBackground = true)
@ShowkaseComposable(
    group = Group.QUANTITY_PICKER,
    name = Component.QUANTITY_PICKER_HORIZONTAL,
    styleName = "1.Interactive - Min Limit Disabled",
)
@Composable
internal fun QuantityPicker_Horizontal_Interactive_MinLimit() = TrendyolTheme {
    var quantity by remember { mutableIntStateOf(1) }
    KPQuantityPicker(
        quantityData = KPQuantityPickerData(
            currentQuantity = quantity,
            minQuantity = 1,
            maxQuantity = 10,
        ),
        direction = KPQuantityPickerDirection.Horizontal,
        collapsible = false,
        onAddClick = { quantity++ },
        onSubtractClick = { if (quantity > 1) quantity-- },
        onQuantityTextClick = { quantity = 1 },
    )
}

@Preview(showBackground = true)
@ShowkaseComposable(
    group = Group.QUANTITY_PICKER,
    name = Component.QUANTITY_PICKER_HORIZONTAL,
    styleName = "2.Interactive - Collapsible",
)
@Composable
internal fun QuantityPicker_Horizontal_Interactive_Collapsible() = TrendyolTheme {
    var quantity by remember { mutableIntStateOf(1) }
    KPQuantityPicker(
        quantityData = KPQuantityPickerData(
            currentQuantity = quantity,
            minQuantity = 0,
            maxQuantity = 10,
        ),
        direction = KPQuantityPickerDirection.Horizontal,
        collapsible = true,
        onAddClick = { quantity++ },
        onSubtractClick = { if (quantity > 0) quantity-- },
        onQuantityTextClick = { quantity = 0 },
    )
}

@Preview(showBackground = true)
@ShowkaseComposable(
    group = Group.QUANTITY_PICKER,
    name = Component.QUANTITY_PICKER_HORIZONTAL,
    styleName = "3.Interactive - Loading",
)
@Composable
internal fun QuantityPicker_Horizontal_Interactive_Loading() = TrendyolTheme {
    var quantity by remember { mutableIntStateOf(1) }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    fun updateWithLoading(newQuantity: Int) {
        scope.launch {
            isLoading = true
            delay(LOADING_SIMULATION_DELAY_MS)
            quantity = newQuantity
            isLoading = false
        }
    }

    KPQuantityPicker(
        quantityData = KPQuantityPickerData(
            currentQuantity = quantity,
            minQuantity = 0,
            maxQuantity = 10,
        ),
        direction = KPQuantityPickerDirection.Horizontal,
        collapsible = true,
        showLoading = isLoading,
        onAddClick = { updateWithLoading(quantity + 1) },
        onSubtractClick = { if (quantity > 0) updateWithLoading(quantity - 1) },
    )
}

@Preview(showBackground = true)
@ShowkaseComposable(
    group = Group.QUANTITY_PICKER,
    name = Component.QUANTITY_PICKER_HORIZONTAL,
    styleName = "4.States",
)
@Composable
internal fun QuantityPicker_Horizontal_States() = TrendyolTheme {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 0),
            onAddClick = {},
            onSubtractClick = {},
        )
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 0),
            colors = KPQuantityPickerDefaults.colors(
                collapsedAddBackgroundColor = KPDesign.colors.colorPrimary,
                collapsedAddIconColor = KPDesign.colors.colorOnPrimary,
            ),
            onAddClick = {},
            onSubtractClick = {},
        )
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 1),
            onAddClick = {},
            onSubtractClick = {},
        )
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 2),
            onAddClick = {},
            onSubtractClick = {},
        )
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 99),
            onAddClick = {},
            onSubtractClick = {},
        )
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 5, maxQuantity = 5),
            onAddClick = {},
            onSubtractClick = {},
        )
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 2, minQuantity = 2),
            onAddClick = {},
            onSubtractClick = {},
        )
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 2),
            showLoading = true,
            onAddClick = {},
            onSubtractClick = {},
        )
    }
}

@Preview(showBackground = true)
@ShowkaseComposable(
    group = Group.QUANTITY_PICKER,
    name = Component.QUANTITY_PICKER_VERTICAL,
    styleName = "1.Interactive - Min Limit Disabled",
)
@Composable
internal fun QuantityPicker_Vertical_Interactive_MinLimit() = TrendyolTheme {
    var quantity by remember { mutableIntStateOf(1) }
    KPQuantityPicker(
        quantityData = KPQuantityPickerData(
            currentQuantity = quantity,
            minQuantity = 1,
            maxQuantity = 10,
        ),
        direction = KPQuantityPickerDirection.Vertical,
        collapsible = false,
        onAddClick = { quantity++ },
        onSubtractClick = { if (quantity > 1) quantity-- },
        onQuantityTextClick = { quantity = 1 },
    )
}

@Preview(showBackground = true)
@ShowkaseComposable(
    group = Group.QUANTITY_PICKER,
    name = Component.QUANTITY_PICKER_VERTICAL,
    styleName = "2.Interactive - Collapsible",
)
@Composable
internal fun QuantityPicker_Vertical_Interactive_Collapsible() = TrendyolTheme {
    var quantity by remember { mutableIntStateOf(1) }
    KPQuantityPicker(
        quantityData = KPQuantityPickerData(
            currentQuantity = quantity,
            minQuantity = 0,
            maxQuantity = 10,
        ),
        direction = KPQuantityPickerDirection.Vertical,
        collapsible = true,
        onAddClick = { quantity++ },
        onSubtractClick = { if (quantity > 0) quantity-- },
        onQuantityTextClick = { quantity = 0 },
    )
}

@Preview(showBackground = true)
@ShowkaseComposable(
    group = Group.QUANTITY_PICKER,
    name = Component.QUANTITY_PICKER_VERTICAL,
    styleName = "3.Interactive - Loading",
)
@Composable
internal fun QuantityPicker_Vertical_Interactive_Loading() = TrendyolTheme {
    var quantity by remember { mutableIntStateOf(1) }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    fun updateWithLoading(newQuantity: Int) {
        scope.launch {
            isLoading = true
            delay(LOADING_SIMULATION_DELAY_MS)
            quantity = newQuantity
            isLoading = false
        }
    }

    KPQuantityPicker(
        quantityData = KPQuantityPickerData(
            currentQuantity = quantity,
            minQuantity = 0,
            maxQuantity = 10,
        ),
        direction = KPQuantityPickerDirection.Vertical,
        collapsible = true,
        showLoading = isLoading,
        onAddClick = { updateWithLoading(quantity + 1) },
        onSubtractClick = { if (quantity > 0) updateWithLoading(quantity - 1) },
    )
}

@Preview(showBackground = true)
@ShowkaseComposable(
    group = Group.QUANTITY_PICKER,
    name = Component.QUANTITY_PICKER_VERTICAL,
    styleName = "4.States",
)
@Composable
internal fun QuantityPicker_Vertical_States() = TrendyolTheme {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top,
    ) {
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 0),
            direction = KPQuantityPickerDirection.Vertical,
            onAddClick = {},
            onSubtractClick = {},
        )
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 1),
            direction = KPQuantityPickerDirection.Vertical,
            onAddClick = {},
            onSubtractClick = {},
        )
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 2),
            direction = KPQuantityPickerDirection.Vertical,
            onAddClick = {},
            onSubtractClick = {},
        )
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 99),
            direction = KPQuantityPickerDirection.Vertical,
            onAddClick = {},
            onSubtractClick = {},
        )
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 5, maxQuantity = 5),
            direction = KPQuantityPickerDirection.Vertical,
            onAddClick = {},
            onSubtractClick = {},
        )
        KPQuantityPicker(
            quantityData = KPQuantityPickerData(currentQuantity = 2),
            direction = KPQuantityPickerDirection.Vertical,
            showLoading = true,
            onAddClick = {},
            onSubtractClick = {},
        )
    }
}

private const val LOADING_SIMULATION_DELAY_MS = 800L
