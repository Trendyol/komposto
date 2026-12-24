package com.trendyol.design.core.quantitypicker

import androidx.compose.runtime.Immutable
import com.trendyol.design.core.annotation.ExperimentalKompostoApi

/**
 * Immutable data model representing the state and bounds of [KPQuantityPicker].
 *
 * @param currentQuantity The current selected quantity value. When `0`, the picker collapses to show only
 * the add button (unless loading is active).
 * @param minQuantity Optional minimum allowed quantity. Defaults to [NO_LIMIT] (`-1`), meaning no lower bound
 * beyond `0` is enforced. When set, the subtract button is disabled once `currentQuantity <= minQuantity`.
 * @param maxQuantity Optional maximum allowed quantity. Defaults to [NO_LIMIT] (`-1`), meaning no upper bound
 * is enforced. When set, the add button is disabled once `currentQuantity >= maxQuantity`.
 */
@ExperimentalKompostoApi
@Immutable
public data class KPQuantityPickerData(
    public val currentQuantity: Int = 0,
    public val minQuantity: Int = NO_LIMIT,
    public val maxQuantity: Int = NO_LIMIT,
) {

    /**
     * Whether the add button should be enabled based on [maxQuantity].
     */
    public val isAddEnabled: Boolean
        get() = maxQuantity == NO_LIMIT || currentQuantity < maxQuantity

    /**
     * Whether the subtract/remove button should be enabled based on [minQuantity].
     */
    public val isSubtractEnabled: Boolean
        get() = currentQuantity > minQuantity

    /**
     * Whether the picker is expanded (showing quantity text and subtract/remove button).
     */
    public val isExpanded: Boolean
        get() = currentQuantity > 0

    /**
     * Whether the subtract button should display the remove (trash) icon instead of the subtract icon.
     */
    public val isRemoveMode: Boolean
        get() = currentQuantity <= 1

    public companion object {
        public const val NO_LIMIT: Int = -1
    }
}
