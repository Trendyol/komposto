# KPQuantityPicker — Komposto Component Standardı ve Yeniden Yazım Planı

Bu doküman:
1. Komposto `:core` modülü altındaki component geliştirme, test ve Showkase standartlarını özetler.
2. Referans [`quantity-picker-compose`](https://github.com/Trendyol/android-ui-components/tree/master/libraries/quantity-picker-compose) ve eski XML [`QuantityPickerView`](https://github.com/Trendyol/android-ui-components/tree/master/libraries/quantity-picker-view) implementasyonlarının teknik analizini içerir.
3. Komposto tasarım dili (`KPDesign`) ile `KPQuantityPicker` yeniden yazım mimarisini, XML uyumlu oval adet arka planı ölçüm tasarımını, dosya planını ve doğrulama adımlarını tanımlar.

---

## 1. Komposto `:core` Component Standardı

Repo analizine göre `:core` altındaki tüm component'ler aşağıdaki kurallara tabidir:

### 1.1 Modül ve Paket Yapısı
- **Component kaynak kodu:** `core/src/main/java/com/trendyol/design/core/<component>/`
- **Tema token'ları:** `:theme` modülü (`KPDesign.colors.*`, `KPDesign.typography.*`)
- **Demo / Showkase:** `app/src/main/java/com/trendyol/design/ui/component/<component>/`
- **Screenshot & Interaction testleri:** `app/src/androidTest/java/<component>/`

### 1.2 Kotlin, API ve Statik Analiz Kuralları
- **Explicit API Mode (`explicitApi()`):** `LibraryConventionPlugin.kt` içinde aktif. Tüm public composable, sınıf, interface, property ve fonksiyonlar açıkça `public` modifier ile işaretlenmelidir.
- **Experimental API Anotasyonu:** Yeni eklenen public API'ler `@ExperimentalKompostoApi` (`com.trendyol.design.core.annotation.ExperimentalKompostoApi`) ile işaretlenir.
- **Binary Compatibility Validator:** Public API değiştiğinde `./gradlew :core:apiDump` çalıştırılıp `core/api/core.api` güncellenir.
- **Detekt + Compose Rules (`config/detekt/detekt.yml`, `detekt-compose.yml`):**
  - `maxIssues: 0` (sıfır uyarı/hata zorunlu).
  - `LongParameterList`: Default değeri olmayan parametre sayısı en fazla `6`.
  - `MagicNumber`: Aktif (`core/icon/icons/**` hariç). Sayısal sabitler `private val` / `private const val` olarak adlandırılır.
  - `ModifierMissing`, `ModifierWithoutDefault`, `ModifierReused`: Her public composable'da `modifier: Modifier = Modifier` bulunur ve yalnızca root layout'a uygulanır.
  - `PreviewPublic` & `PreviewNaming`: Tüm `@Preview` fonksiyonları `private` olur ve `PreviewTheme { ... }` ile sarılır.
  - `MaximumLineLength`: 120 karakter, wildcard import yasak (`NoWildcardImports`).
- **KDoc:** Tüm public composable, sınıf ve fonksiyonlarda `@param`, açıklama ve kullanım örneği yer alır.

### 1.3 Tasarım Dili ve Bileşen Konvansiyonları
- **Adlandırma:** Public composable `KP<ComponentName>` (örn. `KPQuantityPicker`), yardımcı tipler `KPQuantityPickerDefaults`, `KPQuantityPickerColors`, `KPQuantityPickerDirection`, `KPQuantityPickerData`, `KPQuantityPickerIcons`.
- **Renkler:** Hardcoded hex renk kullanılmaz. Tüm varsayılan renkler `KPDesign.colors` token'larından okunur (`colorPrimary`, `colorPrimaryVariant1`, `colorOnPrimary`, `colorSurface`, `colorOnSurfaceVariant1`, `colorBorder`).
- **Tipografi & Metin:** `androidx.compose.material.Text` yerine `KPText` (`com.trendyol.design.core.text.KPText`) ve `KPDesign.typography.*` kullanılır (`KPTextDefaults.platformStyle` ile `includeFontPadding = false` otomatik sağlanır).
- **İkonlar:** `@DrawableRes` yerine `ImageVector` tabanlı `KPIcon` ve `KPIcons.Fill.*` / `KPIcons.Outline.*` kullanılır.
- **Immutability & State:** Model sınıfları `@Immutable` ile işaretlenir; gereksiz recomposition önlenir; state hoisting uygulanır.

### 1.4 Showkase Standardı
- `app/src/main/java/com/trendyol/design/ui/component/common/Group.kt` içine grup sabiti (`QUANTITY_PICKER = "Quantity Picker"`).
- `app/src/main/java/com/trendyol/design/ui/component/common/Component.kt` içine bileşen (ve yeni ikonlar için ikon) sabitleri.
- `app/src/main/java/com/trendyol/design/ui/component/quantitypicker/` altında `@ShowkaseComposable` + `@Preview` fonksiyonları (`TrendyolTheme` ile sarılı).

### 1.5 Test Standardı
- **Screenshot Testleri (`app/.cursor/rules/screenshot-rule.mdc`):**
  - `DesignScreenshotTest` sınıfından kalıtım alır.
  - Her `@Test` metodu `runScreenShotTest(testName = "<methodName>", contents = listOf(...))` çağırır (`testName == methodName`).
  - Her senaryo `DesignScreenshotTestContainer("Label") { BoxWithHorizontalPadding { ... } }` içine sarılır.
  - Tüm yönelim (Horizontal / Vertical), adet (0, 1, 2, 2+ hane), limit (min/max disabled), loading ve özel renk varyasyonları kapsanır.
- **Interaction Testleri (`core.InteractionTest`):**
  - `@InteractionTest` anotasyonu ile işaretlenir (CI'da screenshot testlerinden ayrı koşulur).
  - `createComposeRule()` + `TrendyolTheme` kullanılır.
  - Add/subtract tıklamaları, min/max limitlerinde butonların disable olması, `showLoading = true` iken tıklamaların engellenmesi, `currentQuantity == 0` iken collapsed (sadece add ikonu) durumu doğrulanır.

---

## 2. Referans İmplementasyonların Analizi

### 2.1 `quantity-picker-compose` (v1.0.1) İncelemesi
Referans kütüphanedeki yapı ve Komposto'ya taşırken düzeltilecek noktalar:

| Alan | Eski `quantity-picker-compose` | Tespit Edilen Sorun / Eksik | Komposto `KPQuantityPicker` Çözümü |
|---|---|---|---|
| **Renkler** | Hardcoded yeşil (`#42AF2A`, `#E1F6DD`, `#999999`, `Color.White`) | Tema bağımsız, Komposto `KPDesign.colors` ile uyumsuz | `KPQuantityPickerDefaults.colors(...)` ile `KPDesign.colors.colorPrimary` / `colorPrimaryVariant1` varsayılan + tamamen özelleştirilebilir `KPQuantityPickerColors` |
| **İkonlar** | `@DrawableRes` (`ic_plus`, `ic_subtract`, `ic_trash`) | Resource bağımlılığı, Komposto `KPIcons` standardına aykırı | `ImageVector` tabanlı `KPIcons.Fill.Plus`, `KPIcons.Fill.Subtract`, `KPIcons.Fill.Trash` + `KPIcon` (`KPIconSize.XXSmall` = `12.dp`) |
| **Add Buton State'i** | `QuantityAddIcon` içinde `remember { mutableStateOf(...) }` + `LaunchedEffect(currentQuantity)` | `maxQuantity` veya `colors` değiştiğinde tint güncellenmiyor; her recomposition'da yeni `MutableInteractionSource()` üretiliyor | Türetilmiş (derived) renkler + `animateColorAsState` + `remember { MutableInteractionSource() }` |
| **Loading Koruması** | `showLoading = true` iken add/subtract hâlâ tıklanabilir | XML `QuantityPickerView`'da loading sırasında tıklama engelleniyordu | `enabled = !showLoading && ...` ile loading sırasında çift istek engellenir |
| **Adet Metni & Arka Plan** | `TextMeasurer` ile sadece tek satır yüksekliği ölçülüp `.size(heightInDp)` sabit kare veriliyor | 2+ haneli sayılarda ("10", "99") kırpılma/taşma; 2dp dikey padding yok; eski XML ölçümüne uymuyor | Bölüm 3'teki XML uyumlu dinamik oval ölçüm tasarımı |
| **Erişilebilirlik** | `contentDescription = null` | Screen reader desteği yok | Add / Subtract / Remove için özelleştirilebilir `contentDescription` parametreleri |

### 2.2 Eski XML `QuantityPickerView` İncelemesi (Madde 4 İçin Kaynak)
`libraries/quantity-picker-view` incelendiğinde adet alanı şöyle çalışır:
- **`view_quantity_picker.xml` (Horizontal):**
  - `image_subtract` ve `image_add`: `wrap_content`, `1:1` oran, default `paddingHorizontal = 8dp`, `paddingVertical = 8dp` -> konteyner yüksekliğini butonlar belirler (`12dp + 16dp = 28dp`).
  - `imageQuantityBackground`: `layout_width="wrap_content"`, `layout_height="0dp"` (parent yüksekliğine bağlı), `adjustViewBounds="true"`, `paddingVertical="2dp"`. Oval drawable uygulandığında arka planın yüksekliği `containerHeight - 4dp` olur.
  - `text`: `layout_width="0dp"`, `layout_height="0dp"`, `layout_constraintDimensionRatio="w, 1:1"`, `gravity="center"`, `includeFontPadding="false"`, `maxLines="1"`, `minEms="2"`.
- **`view_quantity_picker_vertical.xml` (Vertical) + `rotateQuantityBackgroundPadding()`:**
  - `imageQuantityBackground`: `layout_width="0dp"` (parent genişliğine bağlı), `layout_height="wrap_content"`, `paddingHorizontal="2dp"` (vertical padding yataya döndürülür).
  - `text`: `layout_constraintDimensionRatio="h, 1:1"`.

---

## 3. Adet Metni ve Oval Arka Plan Ölçüm Tasarımı (Madde 4)

Gereksinim:
> "quantity text arka planı XML’de adet arka planı oval. Sabit bir radius veya genişlik tanımlanmamış. Adet metni 12 sp, bold, arka planın dikey padding’i 2 dp. Görünen genişlik, eski QuantityPickerView’ın arka planı nasıl ölçtüğüne bağlı. Bu compose componenttte bu şekilde olmalı."

Compose implementasyon tasarımı:
1. **Metin Stili:** `KPDesign.typography.body1Bold` (`fontSize = 12.sp`, `fontFamily = bold`) + `KPText` (`includeFontPadding = false`, `maxLines = 1`, `softWrap = false`, `textAlign = TextAlign.Center`).
2. **Şekil:** `CircleShape` (Compose'da `RoundedCornerShape(50)` — sabit `dp` corner radius yok; kare olduğunda tam daire, genişlediğinde tam oval/pill çizer).
3. **Sabit Genişlik Yok — Dinamik Ölçüm:**
   - **Horizontal yönelimde:**
     - Dış `Row`, `Modifier.height(IntrinsicSize.Min)` kullanır; böylece satır yüksekliği add/subtract butonları tarafından belirlenir.
     - Adet konteyneri `Modifier.fillMaxHeight().padding(vertical = 2.dp)` alır -> oval arka planın yüksekliği tam olarak `containerHeight - 4.dp` olur (XML'deki `imageQuantityBackground` `paddingVertical = 2dp` ile birebir aynı).
     - Oval arka plan üzerine custom `Modifier.layout` uygulanır:
       - Mevcut `constraints.maxHeight` (oval yüksekliği, `H`) alınır.
       - İçerik (`KPText`) ölçülür (`textWidth`).
       - Oval genişliği `W = maxOf(H, textWidth + horizontalContentPadding)` olarak belirlenir.
       - Sonuç: Tek haneli ("1", "9") ve dar sayılarda `W == H` (1:1 tam daire, XML'deki `1:1` ratio + oval görünümü); geniş sayılarda ("99", "999") metin taşmadan oval/pill olarak yatayda büyür.
   - **Vertical yönelimde:**
     - Dış `Column`, `Modifier.width(IntrinsicSize.Min)` kullanır; kolon genişliği add/subtract butonları tarafından belirlenir.
     - Adet konteyneri `Modifier.fillMaxWidth().padding(horizontal = 2.dp)` alır (XML'deki `rotateQuantityBackgroundPadding()` ile birebir aynı).
     - Oval yüksekliği `H = maxOf(W, textHeight + verticalContentPadding)` olarak ölçülür -> 1:1 tam daire.
   - **Loading Durumu:**
     - `CircularProgressIndicator`, aynı ölçülen oval alan içinde (`strokeWidth = 2.dp`) ortalanarak çizilir; loading geçişinde boyut zıplaması olmaz.

---

## 4. `KPQuantityPicker` Public API Tasarımı

### 4.1 Yeni İkonlar (`:core` — Public `KPIcons.Fill`)
`KPIcons.Fill.Trash` zaten mevcuttur. Eksik iki ikon aynı standartta eklenecektir:
- `KPIcons.Fill.Plus` (`core/src/main/java/com/trendyol/design/core/icon/icons/fill/Plus.kt`)
- `KPIcons.Fill.Subtract` (`core/src/main/java/com/trendyol/design/core/icon/icons/fill/Subtract.kt`)

### 4.2 Ana Composable İmzası
```kotlin
@ExperimentalKompostoApi
@Composable
public fun KPQuantityPicker(
    quantityData: KPQuantityPickerData,
    modifier: Modifier = Modifier,
    onAddClick: () -> Unit,
    onSubtractClick: () -> Unit,
    onQuantityTextClick: (() -> Unit)? = null,
    direction: KPQuantityPickerDirection = KPQuantityPickerDirection.Horizontal,
    style: QuantityPickerStyle = KPQuantityPickerStyle.Default,
    showLoading: Boolean = false,
    colors: KPQuantityPickerColors = style.colors,
    icons: KPQuantityPickerIcons = KPQuantityPickerDefaults.icons(),
    textStyle: TextStyle = style.textStyle,
    shape: Shape = style.shape,
    borderWidth: Dp = style.borderWidth,
    addContentDescription: String? = KPQuantityPickerDefaults.ADD_CONTENT_DESCRIPTION,
    subtractContentDescription: String? = KPQuantityPickerDefaults.SUBTRACT_CONTENT_DESCRIPTION,
    removeContentDescription: String? = KPQuantityPickerDefaults.REMOVE_CONTENT_DESCRIPTION,
)
```
> Not: Default değeri olmayan parametre sayısı yalnızca `3` (`quantityData`, `onAddClick`, `onSubtractClick`) olduğu için Detekt `LongParameterList` kuralına (limit 6) tam uyumludur. `onQuantityTextClick` yalnızca `null` olmadığında ve `!showLoading` durumunda adet metnini tıklanabilir yapar (eski XML `QuantityPickerView`'daki `onQuantityTextClicked` davranışına paralel).

### 4.3 Yardımcı Tipler ve Varsayılanlar (Primary Only + Özelleştirilebilir Colors)
- **`KPQuantityPickerData` (`@Immutable`):**
  - `currentQuantity: Int = 0`
  - `minQuantity: Int = NO_LIMIT` (`-1`)
  - `maxQuantity: Int = NO_LIMIT` (`-1`)
  - Yardımcı property'ler: `isAddEnabled`, `isSubtractEnabled`, `isExpanded` (`currentQuantity > 0`), `isRemoveMode` (`currentQuantity <= 1`).
- **`KPQuantityPickerDirection`:**
  - `Horizontal`, `Vertical`
- **`KPQuantityPickerColors` (`@Immutable`):**
  - `containerColor: Color` — varsayılan: `KPDesign.colors.colorSurface`
  - `borderColor: Color` — varsayılan: `KPDesign.colors.colorBorder`
  - `iconColor: Color` — varsayılan: `KPDesign.colors.colorPrimary`
  - `disabledIconColor: Color` — varsayılan: `borderColor` (`KPDesign.colors.colorBorder`)
  - `collapsedAddBackgroundColor: Color` — varsayılan: `KPDesign.colors.colorSurface` (isteğe bağlı `colorPrimary` verilerek dolu "+" butonu yapılabilir)
  - `collapsedAddIconColor: Color` — varsayılan: `KPDesign.colors.colorPrimary` (dolu "+" butonunda `colorOnPrimary` verilebilir)
  - `quantityBackgroundColor: Color` — varsayılan: `KPDesign.colors.colorPrimaryVariant1`
  - `quantityTextColor: Color` — varsayılan: `KPDesign.colors.colorPrimary`
  - `progressColor: Color` — varsayılan: `KPDesign.colors.colorPrimary`
- **`KPQuantityPickerIcons` (`@Immutable`):**
  - `addIcon: ImageVector = KPIcons.Fill.Plus`
  - `subtractIcon: ImageVector = KPIcons.Fill.Subtract`
  - `removeIcon: ImageVector? = KPIcons.Fill.Trash` (`null` verilirse adet 1 iken de `subtractIcon` gösterilir)
- **`KPQuantityPickerDefaults`:**
  - `const val ADD_CONTENT_DESCRIPTION: String = "Add"`
  - `const val SUBTRACT_CONTENT_DESCRIPTION: String = "Subtract"`
  - `const val REMOVE_CONTENT_DESCRIPTION: String = "Remove"`
  - `colors(...)`
  - `icons(...)`
  - `textStyle` -> `KPDesign.typography.body1Bold` (`12.sp`, bold)
  - `shape` -> `CircleShape` (capsule/pill dış konteyner)
  - `borderWidth` -> `1.dp`
  - `defaultWidth` -> `85.dp` (expanded horizontal genişlik / vertical yükseklik)
  - `defaultHeight` -> `30.dp` (horizontal yükseklik / vertical genişlik / collapsed çap)

---

## 5. Dosya ve İmplementasyon Planı

### Faz 1 — `:core` İkonlar ve Component
1. `core/src/main/java/com/trendyol/design/core/icon/icons/fill/Plus.kt` (yeni)
2. `core/src/main/java/com/trendyol/design/core/icon/icons/fill/Subtract.kt` (yeni)
3. `core/src/main/java/com/trendyol/design/core/quantitypicker/KPQuantityPickerDirection.kt` (yeni)
4. `core/src/main/java/com/trendyol/design/core/quantitypicker/KPQuantityPickerData.kt` (yeni)
5. `core/src/main/java/com/trendyol/design/core/quantitypicker/KPQuantityPickerColors.kt` (yeni)
6. `core/src/main/java/com/trendyol/design/core/quantitypicker/KPQuantityPickerIcons.kt` (yeni)
7. `core/src/main/java/com/trendyol/design/core/quantitypicker/KPQuantityPickerDefaults.kt` (yeni)
8. `core/src/main/java/com/trendyol/design/core/quantitypicker/QuantityAddButton.kt` (yeni, `internal`)
9. `core/src/main/java/com/trendyol/design/core/quantitypicker/QuantitySubtractButton.kt` (yeni, `internal`)
10. `core/src/main/java/com/trendyol/design/core/quantitypicker/QuantityText.kt` (yeni, `internal` — XML uyumlu oval ölçüm + loading)
11. `core/src/main/java/com/trendyol/design/core/quantitypicker/KPQuantityPicker.kt` (yeni — public API + `@Preview`'lar)
12. `core/api/core.api` (`./gradlew :core:apiDump` ile güncelleme)

### Faz 2 — `:app` Showkase Entegrasyonu
13. `app/src/main/java/com/trendyol/design/ui/component/common/Group.kt` (`QUANTITY_PICKER` ekleme)
14. `app/src/main/java/com/trendyol/design/ui/component/common/Component.kt` (`PLUS_ICON`, `SUBTRACT_ICON`, `QUANTITY_PICKER_HORIZONTAL`, `QUANTITY_PICKER_VERTICAL` ekleme)
15. `app/src/main/java/com/trendyol/design/ui/component/icons/fill/Plus.kt` (yeni)
16. `app/src/main/java/com/trendyol/design/ui/component/icons/fill/Subtract.kt` (yeni)
17. `app/src/main/java/com/trendyol/design/ui/component/quantitypicker/QuantityPicker.kt` (yeni — Horizontal, Vertical, Collapsed, Loading, Disabled Limit, Multi-digit ve Interactive Showkase örnekleri)

### Faz 3 — Testler (`:app` androidTest)
18. `app/src/androidTest/java/icon/AllIconsTest.kt` (`Plus` ve `Subtract` ikonlarını ekleme)
19. `app/src/androidTest/java/quantitypicker/KPQuantityPickerTest.kt` (yeni — `DesignScreenshotTest` tabanlı screenshot testleri:
    - `horizontalDirectionStatesTest` (collapsed 0, qty 1 trash, qty 2 subtract, multi-digit 99)
    - `verticalDirectionStatesTest` (collapsed 0, qty 1 trash, qty 2 subtract, multi-digit 99)
    - `disabledLimitsTest` (maxQuantity reached, minQuantity reached)
    - `loadingStateTest` (horizontal & vertical loading)
    - `customColorsTest` (filled collapsed add button, custom border/background colors))
20. `app/src/androidTest/java/quantitypicker/KPQuantityPickerInteractionTest.kt` (yeni — `@InteractionTest`:
    - Add / Subtract / QuantityText tıklama callback'leri (`onQuantityTextClick` verildiğinde tetiklenmesi, `null` iken tıklanabilir olmaması)
    - `currentQuantity == 0` iken subtract ve text görünmemesi
    - `maxQuantity` sınırında add tıklamasının tetiklenmemesi
    - `minQuantity` sınırında subtract tıklamasının tetiklenmemesi
    - `showLoading = true` iken add/subtract/quantityText tıklamalarının engellenmesi)

---

## 6. Doğrulama Komutları

İmplementasyon tamamlandığında sırasıyla çalıştırılacak doğrulamalar:

```bash
# 1. Binary API dump ve kontrolü
./gradlew :core:apiDump
./gradlew :core:apiCheck

# 2. Detekt & Compose lint kontrolleri
./gradlew :core:detekt :app:detekt

# 3. Derleme kontrolü (main + androidTest)
./gradlew :core:assembleDebug :app:assembleDebug :app:assembleDebugAndroidTest

# 4. Interaction testleri (bağlı cihaz/emülatörde)
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=quantitypicker.KPQuantityPickerInteractionTest

# 5. Screenshot testleri (Pixel 6 API 32 emülatör / CI)
./gradlew executeScreenshotTests -Precord -Pandroid.testInstrumentationRunnerArguments.class=quantitypicker.KPQuantityPickerTest
```
