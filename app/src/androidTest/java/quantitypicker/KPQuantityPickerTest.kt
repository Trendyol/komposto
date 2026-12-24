@file:OptIn(ExperimentalKompostoApi::class)

package quantitypicker

import com.trendyol.design.core.annotation.ExperimentalKompostoApi
import com.trendyol.design.core.quantitypicker.KPQuantityPicker
import com.trendyol.design.core.quantitypicker.KPQuantityPickerData
import com.trendyol.design.core.quantitypicker.KPQuantityPickerDefaults
import com.trendyol.design.core.quantitypicker.KPQuantityPickerDirection
import com.trendyol.theme.KPDesign
import core.BoxWithHorizontalPadding
import core.DesignScreenshotTest
import core.DesignScreenshotTestContainer
import org.junit.Test

internal class KPQuantityPickerTest : DesignScreenshotTest() {

    private val collapsedQuantity = 0
    private val singleQuantity = 1
    private val multipleQuantity = 2
    private val twoDigitQuantity = 99
    private val threeDigitQuantity = 999

    @Test
    fun horizontalDirectionStatesTest() = runScreenShotTest(
        testName = "horizontalDirectionStatesTest",
        contents = listOf(
            DesignScreenshotTestContainer("Horizontal - Collapsed (0)") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = collapsedQuantity),
                        direction = KPQuantityPickerDirection.Horizontal,
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
            DesignScreenshotTestContainer("Horizontal - Quantity 1 (Trash)") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = singleQuantity),
                        direction = KPQuantityPickerDirection.Horizontal,
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
            DesignScreenshotTestContainer("Horizontal - Quantity 2 (Subtract)") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = multipleQuantity),
                        direction = KPQuantityPickerDirection.Horizontal,
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
            DesignScreenshotTestContainer("Horizontal - Multi Digit (99)") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = twoDigitQuantity),
                        direction = KPQuantityPickerDirection.Horizontal,
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
            DesignScreenshotTestContainer("Horizontal - Three Digit (999)") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = threeDigitQuantity),
                        direction = KPQuantityPickerDirection.Horizontal,
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
        ),
    )

    @Test
    fun verticalDirectionStatesTest() = runScreenShotTest(
        testName = "verticalDirectionStatesTest",
        contents = listOf(
            DesignScreenshotTestContainer("Vertical - Collapsed (0)") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = collapsedQuantity),
                        direction = KPQuantityPickerDirection.Vertical,
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
            DesignScreenshotTestContainer("Vertical - Quantity 1 (Trash)") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = singleQuantity),
                        direction = KPQuantityPickerDirection.Vertical,
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
            DesignScreenshotTestContainer("Vertical - Quantity 2 (Subtract)") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = multipleQuantity),
                        direction = KPQuantityPickerDirection.Vertical,
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
            DesignScreenshotTestContainer("Vertical - Multi Digit (99)") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = twoDigitQuantity),
                        direction = KPQuantityPickerDirection.Vertical,
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
        ),
    )

    @Test
    fun disabledLimitsTest() = runScreenShotTest(
        testName = "disabledLimitsTest",
        contents = listOf(
            DesignScreenshotTestContainer("Add Disabled (Max Reached)") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(
                            currentQuantity = multipleQuantity,
                            maxQuantity = multipleQuantity,
                        ),
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
            DesignScreenshotTestContainer("Subtract Disabled (Min Reached)") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(
                            currentQuantity = multipleQuantity,
                            minQuantity = multipleQuantity,
                        ),
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
        ),
    )

    @Test
    fun loadingStateTest() = runScreenShotTest(
        testName = "loadingStateTest",
        contents = listOf(
            DesignScreenshotTestContainer("Horizontal - Loading") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = multipleQuantity),
                        direction = KPQuantityPickerDirection.Horizontal,
                        showLoading = true,
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
            DesignScreenshotTestContainer("Vertical - Loading") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = multipleQuantity),
                        direction = KPQuantityPickerDirection.Vertical,
                        showLoading = true,
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
        ),
    )

    @Test
    fun customColorsTest() = runScreenShotTest(
        testName = "customColorsTest",
        contents = listOf(
            DesignScreenshotTestContainer("Collapsed Filled Primary") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = collapsedQuantity),
                        colors = KPQuantityPickerDefaults.colors(
                            collapsedAddBackgroundColor = KPDesign.colors.colorPrimary,
                            collapsedAddIconColor = KPDesign.colors.colorOnPrimary,
                        ),
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
            DesignScreenshotTestContainer("Custom Green Palette") {
                BoxWithHorizontalPadding {
                    KPQuantityPicker(
                        quantityData = KPQuantityPickerData(currentQuantity = multipleQuantity),
                        colors = KPQuantityPickerDefaults.colors(
                            borderColor = KPDesign.colors.colorGreen,
                            iconColor = KPDesign.colors.colorGreen,
                            quantityBackgroundColor = KPDesign.colors.colorGreenVariant1,
                            quantityTextColor = KPDesign.colors.colorGreen,
                            progressColor = KPDesign.colors.colorGreen,
                        ),
                        onAddClick = {},
                        onSubtractClick = {},
                    )
                }
            },
        ),
    )
}
