
package com.hisaab.app
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.awaitLongPressOrCancellation
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.math.roundToInt
import kotlin.math.cos
import kotlin.math.sin
import androidx.compose.ui.window.PopupProperties
import androidx.compose.ui.unit.IntOffset
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.window.Popup
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import android.graphics.BitmapFactory
import android.graphics.Bitmap
import android.net.Uri
import java.io.File
import java.io.FileOutputStream
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.material3.TextButton
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Text as MaterialText
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private data class Entry(
    val title: String,
    val amount: Double,
    val income: Boolean,
    val time: String
)
private data class PieceRate(
    val name: String,
    val rate: Double
)

   

private data class ScreenDesign(
    val enabled: Boolean = false,
    val gradientEnabled: Boolean = false,
    val color1: Long = 0x664D8CA6L,
    val color2: Long = 0x44334270L,
    val colors: List<Long> = listOf(
        0xFF4D8CA6L,
        0xFF334270L
    ),
    val transparency: Float = 0.65f,
    val depth: Float = 12f,
    val glow: Float = 0.5f,
    val gradientAngle: Float = 45f,
    val gradientType: String = "linear",
    val shading: Float = 0.35f,
        val colorPositions: List<Float> = listOf(0f, 0.25f, 0.5f, 0.75f, 1f),
    val windowBackgroundColor: Long = 0xFF102B40L,
    val windowTextColor: Long = 0xFFFFFFFFL,
    val windowSecondaryTextColor: Long = 0xFFCFD8E8L,
    val optionCardColor: Long = 0xFF24445CL,
    val optionTextColor: Long = 0xFFFFFFFFL,
    val titleTextColor: Long = 0xFF17324AL,
    val subtitleTextColor: Long = 0xFF808080L,
    val bodyTextColor: Long = 0xFF17324AL,
    val iconColor: Long = 0xFF176B61L,
    val textGlow: Float = 0f,
    val textGradientEnabled: Boolean = false,
    val textDepth: Float = 0f,
    val windowOverlayAlpha: Float = 0.35f)
    private data class TextDesign(
    val styleId: Int = 0,
    val fontFamily: String = "sans",
    val fontSize: Float = 18f,
    val fontWeight: Int = 700,
    val letterSpacing: Float = 0f,
    val lineHeight: Float = 1.1f,
    val textColor: Long = 0xFFFFFFFFL,
    val gradientEnabled: Boolean = false,
    val gradientStartColor: Long = 0xFFFFD54FL,
    val gradientEndColor: Long = 0xFF00D4FFL,
    val gradientAngle: Float = 0f,
    val glow: Float = 0f,
    val depth: Float = 0f,
    val italic: Boolean = false,
    val textEffect: String = "none",
    val unicodeStyleId: Int = 0
)
    private fun studioFontFamily(name: String): FontFamily {
    return when (name) {
        "caveat" -> FontFamily(
            androidx.compose.ui.text.font.Font(R.font.caveat)
        )

        "dancing_script", "cursive" -> FontFamily(
            androidx.compose.ui.text.font.Font(R.font.dancing_script)
        )

        "pacifico" -> FontFamily(
            androidx.compose.ui.text.font.Font(R.font.pacifico)
        )

        "kalam" -> FontFamily(
            androidx.compose.ui.text.font.Font(R.font.kalam)
        )

        "hind" -> FontFamily(
            androidx.compose.ui.text.font.Font(R.font.hind)
        )

        "yatra_one" -> FontFamily(
            androidx.compose.ui.text.font.Font(R.font.yatra_one)
        )

        "serif" -> FontFamily.Serif
        "monospace" -> FontFamily.Monospace
        else -> FontFamily.SansSerif
    }
    }
   private data class PieceBoxLayout(
    val x: Float = 0f,
    val y: Float = 0f,
    val width: Float = 0f,
    val height: Float = 0f)
    private data class HistoryCardStyle(
    val backgroundColor: Long = 0xFF263B59L,
    val textColor: Long = 0xFFFFFFFFL,
    val secondaryTextColor: Long = 0xFFCFD8E8L,
    val accentColor: Long = 0xFF65E6D2L,
    val fontSize: Float = 16f,
    val fontStyle: String = "bold",
    val cornerRadius: Float = 20f,
    val widthPercent: Float = 100f,
    val heightDp: Float = 0f,
    val horizontalPadding: Float = 16f,
    val verticalPadding: Float = 16f,
    val borderColor: Long = 0xFF65E6D2L,
    val borderWidth: Float = 1f,
    val gradientColors: List<Long> = listOf(
        0xFF263B59L,
        0xFF315A80L,
        0xFF4169A1L,
        0xFF6756A5L,
        0xFF65E6D2L
    ),
    val gradientAngle: Float = 45f
)

private data class MainCardStyle(
    val widthPercent: Float = 100f,
    val heightDp: Float = 0f,
    val backgroundColor: Long = 0xFF263B59L,
    val textColor: Long = 0xFFFFFFFFL,
    val fontSize: Float = 16f,
    val fontStyle: String = "bold",
    val text3D: Boolean = false,
    val cornerRadius: Float = 25f,
    val gradientColors: List<Long> = listOf(
        0xFF263B59L,
        0xFF315A80L,
        0xFF4169A1L,
        0xFF6756A5L,
        0xFF65E6D2L
    )
)

private data class DesignPreset(
    val id: String,
    val name: String,
    val category: String,
    val colors: List<Long>,
    val effect: String,
    val angle: Float = 135f,
    val depth: Float = 12f,
    val glow: Float = 0.4f
)

private val designCategories = listOf(
    "Material",
    "Texture",
    "3D Shape & Surface",
    "Light & Effects",
    "Gradient",
    "Colors",
    "Shading",
    "Border & Edge",
    "Shadow",
    "Glass Effects",
    "Metallic Effects"
)

private val designPresets = designCategories.flatMapIndexed { categoryIndex, category ->
    val metallicStyles = listOf(
        Triple("Silver", "metal-silver", listOf(0xFF343A40L, 0xFFBFC7CEL, 0xFF707A83L, 0xFFF8FAFCL, 0xFF525B64L)),
        Triple("Gold", "metal-gold", listOf(0xFF4B3100L, 0xFFD6A43BL, 0xFFFFE7A0L, 0xFF9B6B12L, 0xFFFFF0B8L)),
        Triple("Rose Gold", "metal-rose-gold", listOf(0xFF613B42L, 0xFFE8A6A2L, 0xFFFFE0D8L, 0xFFAD666BL, 0xFFFFC5B8L)),
        Triple("Chrome", "metal-chrome", listOf(0xFF101820L, 0xFFE9F4FFL, 0xFF52616BL, 0xFFFFFFFFL, 0xFF202A33L)),
        Triple("Brushed Metal", "metal-brushed", listOf(0xFF343B42L, 0xFFB7C0C8L, 0xFF59636DL, 0xFFE4E9EDL, 0xFF414950L))
    )

    (1..30).map { index ->
        if (category == "Metallic Effects") {
            val metal = metallicStyles[(index - 1) % metallicStyles.size]
            DesignPreset(
                id = "${categoryIndex}_${index}",
                name = "${metal.first} ${((index - 1) / 5 + 1).toString().padStart(2, '0')}",
                category = category,
                colors = metal.third,
                effect = metal.second,
                angle = (index * 12f) % 360f,
                depth = 12f,
                glow = 0.6f
            )
        } else {
            val hue1 = ((index * 37 + categoryIndex * 29) % 360).toFloat()
            val hue2 = (hue1 + 55f) % 360f
            val color1 = android.graphics.Color.HSVToColor(
                floatArrayOf(hue1, 0.72f, 0.95f)
            ).toLong() and 0xFFFFFFFFL
            val color2 = android.graphics.Color.HSVToColor(
                floatArrayOf(hue2, 0.68f, 0.78f)
            ).toLong() and 0xFFFFFFFFL

            DesignPreset(
                id = "${categoryIndex}_${index}",
                name = "$category ${index.toString().padStart(2, '0')}",
                category = category,
                colors = listOf(color1, color2),
                effect = category,
                angle = (index * 12f) % 360f,
                depth = 5f + (index % 6) * 5f,
                glow = (index % 10) / 10f
            )
        }
    }
}

private val boxDesignTargetGroups = listOf(
    "पेज बैकग्राउंड" to listOf(
        "home",
        "pieces",
        "history",
        "settings"
    ),
    "मुख्य स्क्रीन" to listOf(
        "balance_card",
        "income_card",
        "expense_card",
        "main_buttons",
        "income_action_button",
        "expense_action_button",
        "home_title",
        "home_recent_card"
    ),
    "पीस हिसाब पेज" to listOf(
        "pieces_title",
        "pieces_entry_card",
        "pieces_rate_card",
        "pieces_saved_title"
    ),
    "हिस्ट्री पेज" to listOf(
        "history_title",
        "history_piece_card",
        "history_entry_card"
    ),
    "सेटिंग पेज" to listOf(
        "settings_header",
        "settings_rate_card",
        "settings_rates_menu",
        "settings_design_menu",
        "settings_gradient_menu"
    ),
    "एंट्री विंडो" to listOf(
        "entry_dialog"
    )
)


private val boxDesignTargets =
    boxDesignTargetGroups.flatMap { it.second }

private val designScreens = listOf(
    "home",
    "home_title",
    "home_recent_card",
    "income_card",
    "expense_card",
    "balance_card",
    "income_action_button",
    "expense_action_button",
    "main_buttons",
    "entry_dialog",
    "pieces",
    "pieces_title",
    "pieces_entry_card",
    "pieces_rate_card",
    "pieces_saved_title",
    "history",
    "history_piece_card",
    "history_title",
    "history_entry_card",
    "settings",
    "settings_header",
    "settings_rate_card",
    "settings_menu",
    "settings_icon",
    "settings_rates_menu",
    "settings_design_menu",
    "settings_gradient_menu",
    "clock",
    "clock_date",
    "clock_custom_text",
    "gradient_window"
)

private fun defaultDesignFor(screen: String): ScreenDesign {
    val colors = when (screen) {
        "home" -> listOf(
            0xFF102B55L, 0xFF174A78L, 0xFF087E8BL
        )

        "history", "history_piece_card", "history_entry_card",
        "history_title" -> listOf(
            0xFF35205FL, 0xFF56358AL, 0xFF8052A0L
        )

        "settings", "settings_header", "settings_menu",
        "settings_design_menu", "settings_gradient_menu",
        "settings_rates_menu" -> listOf(
            0xFF39205FL, 0xFF633A91L, 0xFF9256A8L
        )

        "pieces", "pieces_title" -> listOf(
            0xFF064B62L, 0xFF087E8BL, 0xFF16A6A0L
        )

        "pieces_entry_card", "pieces_rate_card" -> listOf(
            0xFF075B70L, 0xFF087F91L, 0xFF20A6A0L
        )

        "pieces_saved_title" -> listOf(
            0xFF254A78L, 0xFF386DB0L, 0xFF548FD0L
        )

        "income_card", "income_action_button" -> listOf(
            0xFF075B42L, 0xFF0B8B5BL, 0xFF21B47AL
        )

        "expense_card", "expense_action_button" -> listOf(
            0xFF7A2B25L, 0xFFC34A36L, 0xFFE87842L
        )

        "balance_card" -> listOf(
            0xFF07566BL, 0xFF078B9BL, 0xFF20B8B0L
        )

        "main_buttons" -> listOf(
            0xFF183B68L, 0xFF245F91L, 0xFF3689B0L
        )

        "entry_dialog" -> listOf(
            0xFF183B58L, 0xFF245E78L, 0xFF328B91L
        )

        else -> listOf(
            0xFF24466BL, 0xFF386E91L, 0xFF438FA0L
        )
    }

    val textColor = 0xFFFFFFFFL
    val secondaryColor = 0xFFE3F2F8L

    val accentColor = when {
        screen.contains("income") -> 0xFF70F0B0L
        screen.contains("expense") -> 0xFFFFB18AL
        screen.contains("history") -> 0xFFE0B8FFL
        screen.contains("settings") -> 0xFFE8C8FFL
        else -> 0xFF8CEBEBL
    }

    return ScreenDesign(
        enabled = false,
        gradientEnabled = true,
        color1 = colors.first(),
        color2 = colors.last(),
        colors = colors,
        gradientAngle = 45f,
        gradientType = "linear",
        titleTextColor = textColor,
        subtitleTextColor = secondaryColor,
        bodyTextColor = textColor,
        iconColor = accentColor,
        windowBackgroundColor = 0xFF172C4AL,
        windowTextColor = 0xFFFFFFFFL,
        windowSecondaryTextColor = 0xFFE3F2F8L,
        optionCardColor = 0xFF294F75L,
        optionTextColor = 0xFFFFFFFFL
    )
}
            

private data class PieceRecord(
    val name: String,
    val rate: Double,
    val quantity: Int,
    val total: Double,
    val time: String,
    val photoPath: String = "",
    val hasRate: Boolean = true
)
private data class ClockDateConfig(
    val mode: String = "Digital",
    val design: Int = 1,
    val clockColor: Long = 0xFFFFFFFFL,
    val hourHandColor: Long = 0xFFFFFFFFL,
    val minuteHandColor: Long = 0xFF65E6D2L,
    val secondHandColor: Long = 0xFFFF5252L,
    val dateColor: Long = 0xFFCFD8E8L,
    val dateTextSize: Float = 12f,
    val customTextSize: Float = 12f,
    val customTextColor: Long = 0xFFFFD166L,
    val dayColor: Long = 0xFF65E6D2L,
    val dayTextSize: Float = 12f,
    val yearColor: Long = 0xFFFFD166L,
    val dayFontWeight: String = "bold",
    val yearTextSize: Float = 12f,
    val textSize: Float = 32f,
    val textStyle: String = "bold",
    val digitalFontFamily: String = "sans",
    val dateFontWeight: String = "bold",
    val dayFontFamily: String = "sans",
    val dateFontFamily: String = "sans",
    val yearFontFamily: String = "sans",
    val yearFontWeight: String = "bold",
    val text3D: Boolean = true,
    val showSeconds: Boolean = true,
    val use24Hour: Boolean = false,
    val showAmPm: Boolean = true,
    val showDate: Boolean = true,
    val showDay: Boolean = true,
    val customText: String = "",
    val showCustomText: Boolean = false,
    val customTextFontWeight: String = "bold",
    val customTextPosition: String = "bottom",
        val customTextFontFamily: String = "sans",
    val clockSizeDp: Float = 140f,
    val clockVerticalOffset: Float = 0f,
    val clockItemSpacing: Float = 4f,
        val clockBackgroundAlpha: Float = 0f,
        val textGradientEnabled: Boolean = false,
    val textGradientColors: List<Long> =
        listOf(0xFFFFD166L, 0xFF65E6D2L, 0xFF8EAAFFL),
    val textGradientAngle: Float = 0f,
        val textPreset: Int = 0,
    val textItalic: Boolean = false,
    val settingsTextColor: Long = 0xFFFFFFFFL
)
    private data class ClockTextPreset(
    val name: String,
    val family: String,
    val weight: String,
    val italic: Boolean
)

private val clockTextPresets = listOf(
    "sans" to "आधुनिक",
    "serif" to "क्लासिक",
    "mono" to "डिजिटल",
    "cursive" to "स्टाइलिश",
    "default" to "सामान्य"
).flatMap { (family, familyName) ->
    listOf(
        "thin" to "Thin",
        "light" to "Light",
        "normal" to "Regular",
        "medium" to "Medium",
        "bold" to "Bold"
    ).flatMap { (weight, weightName) ->
        listOf(false, true).map { italic ->
            ClockTextPreset(
                name = "$familyName $weightName" +
                    if (italic) " Italic" else "",
                family = family,
                weight = weight,
                italic = italic
            )
        }
    }
}
private fun clockFontFamily(name: String): FontFamily {
    return when (name) {
        "serif" -> FontFamily.Serif
        "mono" -> FontFamily.Monospace
        "cursive" -> FontFamily.Cursive
        "default" -> FontFamily.Default
        else -> FontFamily.SansSerif
    }
}
private fun clockFontWeight(name: String): FontWeight {
    return when (name) {
        "thin" -> FontWeight.Thin
        "light" -> FontWeight.Light
        "normal" -> FontWeight.Normal
        "medium" -> FontWeight.Medium
        else -> FontWeight.Bold
    }
}
private fun clockLabelStyle(
    color: Color,
    enabled: Boolean
): androidx.compose.ui.text.TextStyle {
    return androidx.compose.ui.text.TextStyle(
        shadow = if (enabled) {
            androidx.compose.ui.graphics.Shadow(
                color = color.copy(alpha = 0.75f),
                offset = Offset(1.5f, 2f),
                blurRadius = 3f
            )
        } else {
            null
        }
    )
}
private fun clockTextStyle(
    color: Color,
    config: ClockDateConfig
): androidx.compose.ui.text.TextStyle {
    val preset = clockTextPresets.getOrElse(
        config.textPreset.coerceIn(0, clockTextPresets.lastIndex)
    ) { clockTextPresets[0] }

    val weight = when (preset.weight) {
        "thin" -> FontWeight.Thin
        "light" -> FontWeight.Light
        "normal" -> FontWeight.Normal
        "medium" -> FontWeight.Medium
        else -> FontWeight.Bold
    }

    val base = clockLabelStyle(color, config.text3D).copy(
        fontFamily = clockFontFamily(preset.family),
        fontWeight = weight,
        fontStyle = if (config.textItalic)
            FontStyle.Italic else FontStyle.Normal
    )

    return if (
        config.textGradientEnabled &&
        config.textGradientColors.size >= 3
    ) {
        base.copy(
            brush = Brush.linearGradient(
                colors = config.textGradientColors.map { Color(it) },
                start = Offset.Zero,
                end = Offset(
                    cos(Math.toRadians(config.textGradientAngle.toDouble())).toFloat(),
                    sin(Math.toRadians(config.textGradientAngle.toDouble())).toFloat()
                )
            )
        )
    } else {
        base
    }
}

private fun applyMasterClockTextDesign(
    base: androidx.compose.ui.text.TextStyle,
    fallbackColor: Color,
    design: ScreenDesign
): androidx.compose.ui.text.TextStyle {
    val colors = design.colors
        .take(20)
        .map { Color(it) }

    if (design.textGradientEnabled && colors.size >= 2) {
        val stops = colors.mapIndexed { index, color ->
            val position =
                if (design.colorPositions.size == colors.size) {
                    design.colorPositions[index].coerceIn(0f, 1f)
                } else {
                    index.toFloat() / (colors.size - 1)
                }
            position to color
        }.sortedBy { it.first }.toTypedArray()

        val angle = Math.toRadians(
            design.gradientAngle.toDouble()
        )

        return base.copy(
    brush = Brush.linearGradient(
        colorStops = stops,
        start = Offset.Zero,
        end = Offset(
            cos(angle).toFloat() * 1000f,
            sin(angle).toFloat() * 1000f
        )
    )
)
    }

    val selectedColor =
        if (design.titleTextColor != ScreenDesign().titleTextColor) {
            Color(design.titleTextColor)
        } else {
            fallbackColor
        }

    return base.copy(brush = null).copy(
    color = selectedColor
)
}

private fun loadClockConfig(
    prefs: android.content.SharedPreferences
): ClockDateConfig {
    
    val json = try {
        JSONObject(prefs.getString("clock_date_config", "{}") ?: "{}")
    } catch (e: Exception) {
        JSONObject()
    }

    return ClockDateConfig(
        mode = json.optString("mode", "Digital"),
        design = json.optInt("design", 1),
        clockColor = json.optLong("clockColor", 0xFFFFFFFFL),
        hourHandColor = json.optLong("hourHandColor", 0xFFFFFFFFL),
        minuteHandColor = json.optLong("minuteHandColor", 0xFF65E6D2L),
        secondHandColor = json.optLong("secondHandColor", 0xFFFF5252L),
        dateColor = json.optLong("dateColor", 0xFFCFD8E8L),
        dateTextSize = json.optDouble("dateTextSize", 12.0).toFloat(),
        customTextColor = json.optLong("customTextColor", 0xFFFFD166L),
        customTextSize = json.optDouble("customTextSize", 12.0).toFloat(),
        textSize = json.optDouble("textSize", 32.0).toFloat(),
        dayColor = json.optLong("dayColor", 0xFF65E6D2L),
        yearColor = json.optLong("yearColor", 0xFFFFD166L),
        dayTextSize = json.optDouble("dayTextSize", 12.0).toFloat(),
        textStyle = json.optString("textStyle", "bold"),
        digitalFontFamily = json.optString("digitalFontFamily", "sans"),
        dayFontFamily = json.optString("dayFontFamily", "sans"),
        dateFontFamily = json.optString("dateFontFamily", "sans"),
        yearFontFamily = json.optString("yearFontFamily", "sans"),
        dayFontWeight = json.optString("dayFontWeight", "bold"),
        text3D = json.optBoolean("text3D", false),
        yearTextSize = json.optDouble("yearTextSize", 12.0).toFloat(),
        dateFontWeight = json.optString("dateFontWeight", "bold"),
        yearFontWeight = json.optString("yearFontWeight", "bold"),
        showSeconds = json.optBoolean("showSeconds", true),
        use24Hour = json.optBoolean("use24Hour", false),
        showAmPm = json.optBoolean("showAmPm", true),
        showDate = json.optBoolean("showDate", true),
        showDay = json.optBoolean("showDay", true),
        customText = json.optString("customText", ""),
        showCustomText = json.optBoolean("showCustomText", false),
        customTextFontWeight = json.optString("customTextFontWeight", "bold"),
        customTextPosition = json.optString("customTextPosition", "bottom"),
                customTextFontFamily = json.optString("customTextFontFamily", "sans"),
                clockSizeDp = json.optDouble("clockSizeDp", 140.0).toFloat(),
        clockVerticalOffset = json.optDouble("clockVerticalOffset", 0.0).toFloat(),
        clockItemSpacing = json.optDouble("clockItemSpacing", 4.0).toFloat(),
                clockBackgroundAlpha = json.optDouble("clockBackgroundAlpha", 0.0).toFloat(),
                textGradientEnabled = json.optBoolean("textGradientEnabled", false),
        textGradientColors = run {
            val savedColors = json.optJSONArray("textGradientColors")
            if (savedColors != null && savedColors.length() >= 3) {
                (0..2).map { savedColors.optLong(it) }
            } else {
                listOf(0xFFFFD166L, 0xFF65E6D2L, 0xFF8EAAFFL)
            }
        },
        textGradientAngle = json.optDouble("textGradientAngle", 0.0).toFloat(),
        textPreset = json.optInt("textPreset", 0),
                textItalic = json.optBoolean("textItalic", false),
        settingsTextColor = json.optLong("settingsTextColor", 0xFFFFFFFFL)
    )
}


private fun saveClockConfig(
    prefs: android.content.SharedPreferences,
    config: ClockDateConfig
) {
    val json = JSONObject().apply {
        put("mode", config.mode)
        put("design", config.design)
        put("clockColor", config.clockColor)
        put("hourHandColor", config.hourHandColor)
        put("minuteHandColor", config.minuteHandColor)
        put("secondHandColor", config.secondHandColor)
        put("dateTextSize", config.dateTextSize.toDouble())
        put("dateColor", config.dateColor)
        put("customTextColor", config.customTextColor)
        put("textSize", config.textSize.toDouble())
        put("customTextSize", config.customTextSize.toDouble())
        put("dayColor", config.dayColor)
        put("textStyle", config.textStyle)
        put("digitalFontFamily", config.digitalFontFamily)
        put("dayFontFamily", config.dayFontFamily)
        put("dateFontFamily", config.dateFontFamily)
        put("yearFontFamily", config.yearFontFamily)
        put("dayTextSize", config.dayTextSize.toDouble())
        put("dayFontWeight", config.dayFontWeight)
        put("text3D", config.text3D)
        put("yearColor", config.yearColor)
        put("showSeconds", config.showSeconds)
        put("use24Hour", config.use24Hour)
        put("yearTextSize", config.yearTextSize.toDouble())
        put("dateFontWeight", config.dateFontWeight)
        put("yearFontWeight", config.yearFontWeight)
        put("showAmPm", config.showAmPm)
        put("showDate", config.showDate)
        put("showDay", config.showDay)
        put("customText", config.customText)
        put("showCustomText", config.showCustomText)
        put("customTextFontWeight", config.customTextFontWeight)
        put("customTextPosition", config.customTextPosition)
        put("customTextFontFamily", config.customTextFontFamily)
        put("clockSizeDp", config.clockSizeDp.toDouble())
        put("clockVerticalOffset", config.clockVerticalOffset.toDouble())
        put("clockItemSpacing", config.clockItemSpacing.toDouble())
        put("clockBackgroundAlpha", config.clockBackgroundAlpha.toDouble())

                put("textGradientEnabled", config.textGradientEnabled)
        put("textGradientColors", JSONArray().apply {
            config.textGradientColors.take(3).forEach { put(it) }
        })
        put("textGradientAngle", config.textGradientAngle.toDouble())
        put("textPreset", config.textPreset)
                put("textItalic", config.textItalic)
        put("settingsTextColor", config.settingsTextColor)
    }

    prefs.edit()
        .putString("clock_date_config", json.toString())
        .apply()
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HisaabApp()
        }
    }
}

private val bg = Color(0xFF07111F)
private val glass = Color(0xFF172B43)
private val mint = Color(0xFF65E6D2)
private val red = Color(0xFFFF929F)

@Composable
private fun HisaabApp() {
    val context = LocalContext.current
    val prefs = remember {
        context.getSharedPreferences("hisaab_local", 0)
    }

    var entries by remember {
        mutableStateOf(loadEntries(prefs))
    }

    var rates by remember {
        mutableStateOf(loadRates(prefs))
    }

    var records by remember {
        mutableStateOf(loadPieces(prefs))
    }

   
var designs by remember {
    mutableStateOf(loadDesigns(prefs))
}

var textDesigns by remember {
    mutableStateOf(loadTextDesigns(prefs))
}

var previewTextDesigns by remember {
    mutableStateOf(emptyMap<String, TextDesign>())
}

val visibleTextDesigns = textDesigns + previewTextDesigns

val updateTextDesign: (String, TextDesign) -> Unit =
    { target, design ->
        val updated = textDesigns + (target to design)
        textDesigns = updated
        previewTextDesigns = previewTextDesigns - target
        saveTextDesigns(prefs, updated)
    }

val appGlobalTextDesign =
    visibleTextDesigns["app_global"]
        ?: listOf(
            "home_balance_value",
            "home_balance_label",
            "home_income_value",
            "home_income_label",
            "home_expense_value",
            "home_expense_label",
            "home_title"
        ).mapNotNull {
            visibleTextDesigns[it]
        }.firstOrNull()

val mainSettingsTextDesign =
    visibleTextDesigns["main_settings"]

var pieceBoxLayouts by remember {
    mutableStateOf(loadPieceBoxLayouts(prefs))
}


var pieceHistoryStyle by remember {
    mutableStateOf(
        loadHistoryCardStyle(prefs, "piece_history_style")
    )
}

var entryHistoryStyle by remember {
    mutableStateOf(
        loadHistoryCardStyle(prefs, "entry_history_style")
    )
}


var selectedBoxTargets by remember {
    mutableStateOf<Set<String>>(emptySet())
}

val updateScreenDesign: (String, ScreenDesign) -> Unit =
    { screen, design ->
        val updated = if (screen == "__all__") {
            selectedBoxTargets.fold(designs) { result, target ->
                val current = result[target] ?: ScreenDesign()
                result + (
                    target to current.copy(
                        color1 = design.color1,
                        color2 = design.color2,
                        colors = design.colors,
                        colorPositions = design.colorPositions,
                        gradientType = design.gradientType,
                        gradientAngle = design.gradientAngle,
                        depth = design.depth,
                        glow = design.glow,
                        shading = design.shading,
                        gradientEnabled = true
                    )
                )
            }
        } else {
            designs + (screen to design)
        }

        designs = updated
        saveDesigns(prefs, updated)
    }
    
    var page by remember { mutableStateOf(0) }

var selectedDesignTarget by remember {
    mutableStateOf("home")
}

var longPressSeconds by remember {
    mutableFloatStateOf(
        prefs.getFloat("long_press_seconds", 2f)
            .coerceIn(0.5f, 5f)
    )
}
var showSettingsPanel by remember {
    mutableStateOf(false)
}

var settingsPanelMinimized by remember {
    mutableStateOf(false)
}

var settingsPanelWidth by remember {
    mutableFloatStateOf(
        prefs.getFloat("settings_panel_width", 0.52f)
    )
}

var settingsPanelHeight by remember {
    mutableFloatStateOf(
        prefs.getFloat("settings_panel_height", 0.58f)
    )
}

var settingsPanelPosition by remember {
    mutableStateOf(
        prefs.getString("settings_panel_position", "bottom_end") ?: "bottom_end"
    )
}

var settingsPanelOffsetX by remember {
    mutableFloatStateOf(
        prefs.getFloat("settings_panel_offset_x", 0f)
    )
}

var settingsPanelOffsetY by remember {
    mutableFloatStateOf(
        prefs.getFloat("settings_panel_offset_y", 0f)
    )
}
var showTextPresetDialog by remember {
    mutableStateOf(false)
}
var showClockStudio by remember {
    mutableStateOf(false)
}
var showTextStudio by remember {
    mutableStateOf(false)
}
var showAnimationStudio by remember {
    mutableStateOf(false)
}
var clockStudioWidth by remember {
    mutableFloatStateOf(
        prefs.getFloat("clock_studio_width", 0.58f)
    )
}

var clockStudioHeight by remember {
    mutableFloatStateOf(
        prefs.getFloat("clock_studio_height", 0.72f)
    )
}
var clockStudioPosition by remember {
    mutableStateOf(
        prefs.getString("clock_studio_position", "bottom_end") ?: "bottom_end"
    )
}
var clockStudioOffsetX by remember {
    mutableFloatStateOf(
        prefs.getFloat("clock_studio_offset_x", 0f)
    )
}

var clockStudioOffsetY by remember {
    mutableFloatStateOf(
        prefs.getFloat("clock_studio_offset_y", 0f)
    )
}
var clockConfig by remember {
    mutableStateOf(loadClockConfig(prefs))
}
val clockDateDesign = designs["clock_date"] ?: ScreenDesign()
val clockCustomTextDesign = designs["clock_custom_text"] ?: ScreenDesign()
val clockFaceDesign = designs["clock"] ?: ScreenDesign()


var clockNow by remember {
    mutableStateOf(System.currentTimeMillis())
}

LaunchedEffect(Unit) {
    while (true) {
        clockNow = System.currentTimeMillis()
        kotlinx.coroutines.delay(1000)
    }
}
LaunchedEffect(clockConfig) {
    saveClockConfig(prefs, clockConfig)
}
val resetAllAppColors: () -> Unit = {
    val updatedDesigns = designs.mapValues { (screen, current) ->
        val defaults = defaultDesignFor(screen)

        current.copy(
            enabled = defaults.enabled,
            gradientEnabled = defaults.gradientEnabled,
            color1 = defaults.color1,
            color2 = defaults.color2,
            colors = defaults.colors,
            transparency = defaults.transparency,
            glow = defaults.glow,
            gradientAngle = defaults.gradientAngle,
            gradientType = defaults.gradientType,
            shading = defaults.shading,
            colorPositions = defaults.colorPositions,
            windowBackgroundColor = defaults.windowBackgroundColor,
            windowTextColor = defaults.windowTextColor,
            windowSecondaryTextColor = defaults.windowSecondaryTextColor,
            optionCardColor = defaults.optionCardColor,
            optionTextColor = defaults.optionTextColor,
            titleTextColor = defaults.titleTextColor,
            subtitleTextColor = defaults.subtitleTextColor,
            bodyTextColor = defaults.bodyTextColor,
            iconColor = defaults.iconColor,
            textGradientEnabled = defaults.textGradientEnabled,
            textGlow = defaults.textGlow,
            windowOverlayAlpha = defaults.windowOverlayAlpha
        )
    }

    designs = updatedDesigns
    saveDesigns(prefs, updatedDesigns)

    val updatedTextDesigns = textDesigns.mapValues { (_, current) ->
        current.copy(
            textColor = TextDesign().textColor,
            gradientEnabled = false,
            gradientStartColor = TextDesign().gradientStartColor,
            gradientEndColor = TextDesign().gradientEndColor,
            gradientAngle = TextDesign().gradientAngle,
            glow = TextDesign().glow
        )
    }

    textDesigns = updatedTextDesigns
    saveTextDesigns(prefs, updatedTextDesigns)

    val defaultClock = ClockDateConfig()

    clockConfig = clockConfig.copy(
        clockColor = defaultClock.clockColor,
        hourHandColor = defaultClock.hourHandColor,
        minuteHandColor = defaultClock.minuteHandColor,
        secondHandColor = defaultClock.secondHandColor,
        dateColor = defaultClock.dateColor,
        customTextColor = defaultClock.customTextColor,
        dayColor = defaultClock.dayColor,
        yearColor = defaultClock.yearColor,
        settingsTextColor = defaultClock.settingsTextColor,
        textGradientEnabled = false,
        textGradientColors = defaultClock.textGradientColors,
        textGradientAngle = defaultClock.textGradientAngle
    )

    pieceHistoryStyle = pieceHistoryStyle.copy(
        backgroundColor = HistoryCardStyle().backgroundColor,
        textColor = HistoryCardStyle().textColor,
        secondaryTextColor = HistoryCardStyle().secondaryTextColor,
        accentColor = HistoryCardStyle().accentColor,
        borderColor = HistoryCardStyle().borderColor,
        gradientColors = HistoryCardStyle().gradientColors,
        gradientAngle = HistoryCardStyle().gradientAngle
    )

    entryHistoryStyle = entryHistoryStyle.copy(
        backgroundColor = HistoryCardStyle().backgroundColor,
        textColor = HistoryCardStyle().textColor,
        secondaryTextColor = HistoryCardStyle().secondaryTextColor,
        accentColor = HistoryCardStyle().accentColor,
        borderColor = HistoryCardStyle().borderColor,
        gradientColors = HistoryCardStyle().gradientColors,
        gradientAngle = HistoryCardStyle().gradientAngle
    )

    saveHistoryCardStyle(
        prefs,
        "piece_history_style",
        pieceHistoryStyle
    )

    saveHistoryCardStyle(
        prefs,
        "entry_history_style",
        entryHistoryStyle
    )
}
var dialog by remember { mutableStateOf("") }

    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var isIncome by remember { mutableStateOf(true) }

    var pieceName by remember { mutableStateOf("") }
    var pieceRate by remember { mutableStateOf("") }
    var selectedPiece by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    
var entryPieceName by remember { mutableStateOf("") }
var entryQuantity by remember { mutableStateOf("") }
var entryRateMenuExpanded by remember { mutableStateOf(false) }
var entryRateText by remember { mutableStateOf("") }
var piecePhoto by remember { mutableStateOf<Bitmap?>(null) }
var piecePhotoUri by remember { mutableStateOf<Uri?>(null) }

val galleryLauncher =
    rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        piecePhotoUri = uri
        piecePhoto = null
    }

val cameraLauncher =
    rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        piecePhoto = bitmap
        piecePhotoUri = null
    }
    
    val income =
        entries.filter { it.income }.sumOf { it.amount } +
        records.sumOf { it.total }

    val expense =
        entries.filter { !it.income }.sumOf { it.amount }

    val balance = income - expense

    val selectedRate =
        rates.find { it.name == selectedPiece }?.rate ?: 0.0
    
val entrySelectedRate =
    entryRateText.toDoubleOrNull() ?: 0.0

val entryQty = entryQuantity.toIntOrNull() ?: 0
val entryTotal = entrySelectedRate * entryQty
    
    val qty = quantity.toIntOrNull() ?: 0
    val pieceTotal = selectedRate * qty

BackHandler(
    enabled = showAnimationStudio ||
        showTextStudio ||
        showClockStudio ||
        showTextPresetDialog ||
        dialog.isNotBlank() ||
        showSettingsPanel ||
        page != 0
) {
    when {
    showAnimationStudio -> showAnimationStudio = false
    showTextStudio -> showTextStudio = false
        showClockStudio -> showClockStudio = false
        showTextPresetDialog -> showTextPresetDialog = false
        dialog.isNotBlank() -> dialog = ""
        showSettingsPanel -> {
            showSettingsPanel = false
            settingsPanelMinimized = false
        }
        page != 0 -> page = 0
    }
}

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = bg,
            surface = glass,
            primary = mint
        )
    ) {
        Column(
    Modifier
        .fillMaxSize()
        .then(
if (page == 0) {
    Modifier.designBackground(
        designs["home"] ?: ScreenDesign()
    )
} else if (page == 1) {
    Modifier.designBackground(
        designs["history"] ?: ScreenDesign()
    )
} else if (page == 2) {
    Modifier.designBackground(
        designs["pieces"] ?: ScreenDesign()
    )
} else {
    Modifier.background(
        Brush.linearGradient(
            listOf(
                bg,
                Color(0xFF102D48),
                Color(0xFF201B43)
            )
        )
    )
}
        )
) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
    modifier = Modifier
        .weight(1f)
        .fillMaxWidth()
) {
                    Text(
                        "HISAAB",
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )

      Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically
) {
    Column(
    modifier = Modifier
        .weight(1f)
        .offset(y = clockConfig.clockVerticalOffset.dp),
    verticalArrangement = Arrangement.spacedBy(clockConfig.clockItemSpacing.dp)
) {
                if (clockConfig.showCustomText &&
            clockConfig.customTextPosition == "top" &&
            clockConfig.customText.isNotBlank()
        ) {
            Text(
    clockConfig.customText,
    color = Color.Unspecified,
    fontSize = clockConfig.customTextSize.sp,
    fontWeight = clockFontWeight(clockConfig.customTextFontWeight),
fontFamily = clockFontFamily(clockConfig.customTextFontFamily),
style = applyMasterClockTextDesign(
    clockTextStyle(Color(clockConfig.customTextColor), clockConfig),
    Color(clockConfig.customTextColor),
    clockCustomTextDesign
)
)
                }
        
      if (clockConfig.mode == "Analog") {
        AnalogClockFace(
        timeMillis = clockNow,
        clockColor = Color(clockConfig.clockColor),
        showSeconds = clockConfig.showSeconds,
        design = clockConfig.design,
        hourHandColor = Color(clockConfig.hourHandColor),
        minuteHandColor = Color(clockConfig.minuteHandColor),
        secondHandColor = Color(clockConfig.secondHandColor),
        sizeDp = clockConfig.clockSizeDp.toInt(),
backgroundTransparency = clockConfig.clockBackgroundAlpha,
       masterDesign = clockFaceDesign     
    )

} else {
        
    DigitalClockFace(
        timeMillis = clockNow,
        clockColor = Color(clockConfig.clockColor),
        textSize = clockConfig.textSize,
        design = clockConfig.design,
        textStyle = clockConfig.textStyle,
        text3D = clockConfig.text3D,
        showSeconds = clockConfig.showSeconds,
        use24Hour = clockConfig.use24Hour,
        showAmPm = clockConfig.showAmPm,
        digitalFontFamily = clockConfig.digitalFontFamily,
                textItalic = clockConfig.textItalic,
        sizeDp = clockConfig.clockSizeDp.toInt(),
backgroundTransparency = clockConfig.clockBackgroundAlpha,
        masterDesign = clockFaceDesign
    )

        }

                if (clockConfig.showDay) {
            Text(
                SimpleDateFormat("EEEE", Locale.getDefault())
                    .format(Date(clockNow)),
                color = Color.Unspecified,
                fontSize = clockConfig.dayTextSize.sp,
                fontWeight = clockFontWeight(clockConfig.dayFontWeight),
fontFamily = clockFontFamily(clockConfig.dayFontFamily),
style = applyMasterClockTextDesign(
    clockTextStyle(Color(clockConfig.dayColor), clockConfig),
    Color(clockConfig.dayColor),
    clockDateDesign
)
            )
        }

        if (clockConfig.showCustomText &&
            clockConfig.customTextPosition == "middle" &&
            clockConfig.customText.isNotBlank()
        ) {
            Text(
    clockConfig.customText,
    color = Color.Unspecified,
    fontSize = clockConfig.customTextSize.sp,
    fontWeight = clockFontWeight(clockConfig.customTextFontWeight),
    fontFamily = clockFontFamily(clockConfig.customTextFontFamily),
style = applyMasterClockTextDesign(
    clockTextStyle(Color(clockConfig.customTextColor), clockConfig),
    Color(clockConfig.customTextColor),
    clockCustomTextDesign
)
)
        }

if (clockConfig.showDate) {
    Text(
        SimpleDateFormat("dd MMM", Locale.getDefault())
            .format(Date(clockNow)),
        color = Color.Unspecified,
        fontSize = clockConfig.dateTextSize.sp,
        fontWeight = clockFontWeight(clockConfig.dateFontWeight),
fontFamily = clockFontFamily(clockConfig.dateFontFamily),
style = applyMasterClockTextDesign(
    clockTextStyle(Color(clockConfig.dateColor), clockConfig),
    Color(clockConfig.dateColor),
    clockDateDesign
)
    )
        Text(
        SimpleDateFormat("yyyy", Locale.getDefault())
            .format(Date(clockNow)),
        color = Color.Unspecified,
        fontSize = clockConfig.yearTextSize.sp,
        fontWeight = clockFontWeight(clockConfig.yearFontWeight),
        fontFamily = clockFontFamily(clockConfig.yearFontFamily),
        style = applyMasterClockTextDesign(
    clockTextStyle(Color(clockConfig.yearColor), clockConfig),
    Color(clockConfig.yearColor),
    clockDateDesign
)
    )
                if (clockConfig.showCustomText &&
            clockConfig.customTextPosition == "bottom" &&
            clockConfig.customText.isNotBlank()
        ) {
            Text(
    clockConfig.customText,
    color = Color.Unspecified,
    fontSize = clockConfig.customTextSize.sp,
    fontWeight = when (clockConfig.customTextFontWeight) {
        "thin" -> FontWeight.Thin
        "normal" -> FontWeight.Normal
        else -> FontWeight.Bold
    },
    fontFamily = clockFontFamily(clockConfig.customTextFontFamily),
style = applyMasterClockTextDesign(
    clockTextStyle(Color(clockConfig.customTextColor), clockConfig),
    Color(clockConfig.customTextColor),
    clockCustomTextDesign
)
)
        }
    }

                        }
Spacer(
    modifier = Modifier.weight(1f)
)
                    // Clock Design Settings Icon
                    IconButton(
                        onClick = {
                            showClockStudio = true
                        }
                    ) {
                        Text(
                            "🎨",
                            fontSize = 22.sp
                        )
                    }

                    // Main Settings Icon
                    IconButton(
                        onClick = {
    showSettingsPanel = true
    settingsPanelMinimized = false
}
                    ) {
                        Icon(
                            Icons.Default.Settings,
                            "Settings",
                            tint = Color((designs["settings_icon"] ?: ScreenDesign()).iconColor)
                        )
                    }
                    }

            
Box(
    Modifier
        .fillMaxSize()
        .pointerInput(page) {
            var drag = 0f

            detectHorizontalDragGestures(
                onHorizontalDrag = { change, amount ->
                    drag += amount
                    change.consume()
                },
                onDragEnd = {
                    if (drag < -80f) {
                        page = (page + 1).coerceAtMost(2)
                    } else if (drag > 80f) {
                        page = (page - 1).coerceAtLeast(0)
                    }
                    drag = 0f
                },
                onDragCancel = {
                    drag = 0f
                }
            )
        }
) {
                        
        when (page) {
        0 -> HomePage(
            design = designs["home"] ?: ScreenDesign(),
            balanceDesign = designs["balance_card"] ?: ScreenDesign(),
            incomeDesign = designs["income_card"] ?: ScreenDesign(),
            expenseDesign = designs["expense_card"] ?: ScreenDesign(),
            homeTitleDesign = designs["home_title"] ?: ScreenDesign(),
            mainButtonsDesign = designs["main_buttons"] ?: ScreenDesign(),
            incomeActionButtonDesign = designs["income_action_button"] ?: ScreenDesign(),
            expenseActionButtonDesign = designs["expense_action_button"] ?: ScreenDesign(),
            recentCardDesign = designs["home_recent_card"] ?: ScreenDesign(),
            income = income,
            expense = expense,
            balance = balance,
            records = records,
            textDesign = appGlobalTextDesign,
            onIncome = {
                isIncome = true
                title = ""
                amount = ""
                entryPieceName = ""
                entryQuantity = ""
                entryRateText = ""
                piecePhoto = null
                piecePhotoUri = null
                dialog = "entry"
            },
            onExpense = {
                isIncome = false
                title = ""
                amount = ""
                dialog = "entry"
            },
onDesignTargetLongPress = { target ->
    selectedDesignTarget = target
    showSettingsPanel = true
},
longPressSeconds = longPressSeconds
        )
                2 -> PiecePage(
                    design = designs["pieces"] ?: ScreenDesign(),
                    entryCardDesign = designs["pieces_entry_card"] ?: ScreenDesign(),
                    rateCardDesign = designs["pieces_rate_card"] ?: ScreenDesign(),
                    titleDesign = designs["pieces_title"] ?: ScreenDesign(),
                                        savedPiecesTitleDesign = designs["pieces_saved_title"] ?: ScreenDesign(),
                    boxLayouts = pieceBoxLayouts,
                    onBoxLayoutChange = { key, layout ->
                        pieceBoxLayouts = pieceBoxLayouts + (key to layout)
                        savePieceBoxLayouts(prefs, pieceBoxLayouts)
                    },
                    rates = rates,
                    records = records,
                    selectedPiece = selectedPiece,
                    onSelect = { selectedPiece = it },
                    quantity = quantity,
                    onQuantity = { quantity = it },
                    selectedRate = selectedRate,
                    pieceTotal = pieceTotal,
                    onSave = {
                        if (
                            selectedPiece.isNotBlank() &&
                            qty > 0 &&
                            selectedRate > 0
                        ) {
                            records = records + PieceRecord(
                                selectedPiece,
                                selectedRate,
                                qty,
                                pieceTotal,
                                now()
                            )
                            savePieces(prefs, records)
                            quantity = ""
                        }
                    },
                                        onDeleteRate = { name ->
                        rates = rates.filterNot {
                            it.name == name
                        }
                        saveRates(prefs, rates)

                        if (selectedPiece == name) {
                            selectedPiece = ""
                        }
                    },
                                        longPressSeconds = longPressSeconds,
                    onDesignTargetLongPress = { target ->
    selectedDesignTarget = target
    showSettingsPanel = true
},
textDesign = appGlobalTextDesign
                    )
1 -> HistoryPage(
    design = designs["history"] ?: ScreenDesign(),
    pieceCardStyle = pieceHistoryStyle,
    historyTitleDesign = designs["history_title"] ?: ScreenDesign(),
    entryCardStyle = entryHistoryStyle,
    pieceDesign = designs["history_piece_card"] ?: ScreenDesign(),
    entryDesign = designs["history_entry_card"] ?: ScreenDesign(),
    onPieceStyleChange = { style ->
        pieceHistoryStyle = style
        saveHistoryCardStyle(
            prefs,
            "piece_history_style",
            style
        )
    },
    onEntryStyleChange = { style ->
        entryHistoryStyle = style
        saveHistoryCardStyle(
            prefs,
            "entry_history_style",
            style
        )
    },
    
    records = records,
    entries = entries,
    onDeleteRecord = { index ->
        records = records.filterIndexed { i, _ -> i != index }
        savePieces(prefs, records)
    },
    onUpdateRecord = { index, updatedRecord ->
    records = records.mapIndexed { i, oldRecord ->
        if (i == index) updatedRecord else oldRecord
    }
    savePieces(prefs, records)
},
    onDeleteEntry = { index ->
        entries = entries.filterIndexed { i, _ -> i != index }
        saveEntries(prefs, entries)
    },
    onClearAll = {
    records = emptyList()
    entries = emptyList()
    savePieces(prefs, records)
    saveEntries(prefs, entries)
},
textDesign = appGlobalTextDesign
)



3 -> SettingsPage(
    designs = designs,
    onDesignChange = updateScreenDesign,
    headerDesign = designs["settings_header"] ?: ScreenDesign(),
    rateCardDesign = designs["settings_rate_card"] ?: ScreenDesign(),
    pieceName = pieceName,
    onPieceName = { pieceName = it },
    pieceRate = pieceRate,
    onPieceRate = { pieceRate = it },
    onSaveRate = {
        val r = pieceRate.toDoubleOrNull()

        if (
            pieceName.isNotBlank() &&
            r != null &&
            r > 0
        ) {
            val updated = rates.filterNot {
                it.name.equals(pieceName.trim(), true)
            }

            rates = updated + PieceRate(
                pieceName.trim(),
                r
            )

            saveRates(prefs, rates)
            pieceName = ""
            pieceRate = ""
        }
    },
    initialDesignTarget = selectedDesignTarget,
    selectedBoxTargets = selectedBoxTargets,
onBoxTargetsChange = { selectedBoxTargets = it },
onOpenTextStudio = {
    showTextStudio = true
},
onOpenAnimationStudio = {
    showAnimationStudio = true
},
textDesign = mainSettingsTextDesign,
onResetAppColors = resetAllAppColors
    )
}
    if (showSettingsPanel) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = when (settingsPanelPosition) {
            "top_start" -> Alignment.TopStart
            "top_end" -> Alignment.TopEnd
            "bottom_start" -> Alignment.BottomStart
            else -> Alignment.BottomEnd
        }
    ) {
Column(
    modifier = Modifier
        .fillMaxWidth(settingsPanelWidth)
        .fillMaxHeight(settingsPanelHeight)
        .offset {
            IntOffset(
                settingsPanelOffsetX.roundToInt(),
                settingsPanelOffsetY.roundToInt()
            )
        }
        .clip(RoundedCornerShape(24.dp))
        .designBackground(
            designs["settings_menu"] ?: ScreenDesign()
        )
        .padding(8.dp)
) {
            
            Row(
    modifier = Modifier.fillMaxWidth().height(30.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween
) {
    Text(
        "Settings Window",
        color = Color((designs["settings_menu"] ?: ScreenDesign()).titleTextColor),
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .weight(1f)
            .pointerInput(Unit) {
                detectDragGestures { _, dragAmount ->
                    settingsPanelOffsetX += dragAmount.x
                    settingsPanelOffsetY += dragAmount.y

                    prefs.edit()
                        .putFloat("settings_panel_offset_x", settingsPanelOffsetX)
                        .putFloat("settings_panel_offset_y", settingsPanelOffsetY)
                        .apply()
                }
            }
    )

    TextButton(
        onClick = {
            settingsPanelMinimized = true
        }
    ) {
        Text("Hide", color = Color((designs["settings_menu"] ?: ScreenDesign()).bodyTextColor), fontSize = 11.sp)
    }

    TextButton(
        onClick = {
            showSettingsPanel = false
            settingsPanelMinimized = false
        }
    ) {
        Text("✕", color = Color((designs["settings_menu"] ?: ScreenDesign()).iconColor), fontSize = 14.sp)
    }
            }

                        Row(
    modifier = Modifier
        .fillMaxWidth()
        .height(34.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(6.dp)
) {
    Column(modifier = Modifier.weight(1f)) {
        Text(
            "चौड़ाई ${(settingsPanelWidth * 100).toInt()}%",
            color = Color.White,
            fontSize = 9.sp
        )
        Slider(
            modifier = Modifier
                .fillMaxWidth()
                .height(16.dp),
            value = settingsPanelWidth,
            onValueChange = {
                settingsPanelWidth = it
                prefs.edit()
                    .putFloat("settings_panel_width", it)
                    .apply()
            },
            valueRange = 0.35f..0.95f
        )
    }

    Column(modifier = Modifier.weight(1f)) {
        Text(
            "ऊँचाई ${(settingsPanelHeight * 100).toInt()}%",
            color = Color.White,
            fontSize = 9.sp
        )
        Slider(
            modifier = Modifier
                .fillMaxWidth()
                .height(16.dp),
            value = settingsPanelHeight,
            onValueChange = {
                settingsPanelHeight = it
                prefs.edit()
                    .putFloat("settings_panel_height", it)
                    .apply()
            },
            valueRange = 0.35f..0.90f
        )
    }
}
            Row(
    modifier = Modifier
        .fillMaxWidth()
        .height(26.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceEvenly
) {
    Text("जगह:", color = Color.White, fontSize = 9.sp)

    TextButton(onClick = {
        settingsPanelPosition = "top_start"
        prefs.edit().putString("settings_panel_position", "top_start").apply()
    }) {
        Text("↖", color = Color.White, fontSize = 13.sp)
    }

    TextButton(onClick = {
        settingsPanelPosition = "top_end"
        prefs.edit().putString("settings_panel_position", "top_end").apply()
    }) {
        Text("↗", color = Color.White, fontSize = 13.sp)
    }

    TextButton(onClick = {
        settingsPanelPosition = "bottom_start"
        prefs.edit().putString("settings_panel_position", "bottom_start").apply()
    }) {
        Text("↙", color = Color.White, fontSize = 13.sp)
    }

    TextButton(onClick = {
        settingsPanelPosition = "bottom_end"
        prefs.edit().putString("settings_panel_position", "bottom_end").apply()
    }) {
        Text("↘", color = Color.White, fontSize = 13.sp)
    }
            }
            
            Box(
                modifier = Modifier.weight(1f)
            ) {
                SettingsPage(
                    designs = designs,
                    onDesignChange = updateScreenDesign,
                    headerDesign = designs["settings_header"] ?: ScreenDesign(),
                    rateCardDesign = designs["settings_rate_card"] ?: ScreenDesign(),
                    pieceName = pieceName,
                    onPieceName = { pieceName = it },
                    pieceRate = pieceRate,
                    onPieceRate = { pieceRate = it },
                    onSaveRate = {
                        val r = pieceRate.toDoubleOrNull()
                        if (pieceName.isNotBlank() && r != null && r > 0) {
                            val updated = rates.filterNot {
                                it.name.equals(pieceName.trim(), true)
                            }
                            rates = updated + PieceRate(pieceName.trim(), r)
                            saveRates(prefs, rates)
                            pieceName = ""
                            pieceRate = ""
                        }
                    },
                    initialDesignTarget = selectedDesignTarget,
                    selectedBoxTargets = selectedBoxTargets,
onBoxTargetsChange = { selectedBoxTargets = it },
longPressSeconds = longPressSeconds,
onSaveLongPressSeconds = { value ->
    longPressSeconds = value.coerceIn(0.5f, 5f)
    prefs.edit()
        .putFloat("long_press_seconds", longPressSeconds)
        .apply()
},
onOpenTextStudio = {
    showTextStudio = true
},
onOpenAnimationStudio = {
    showAnimationStudio = true
},
textDesign = mainSettingsTextDesign
)
            }
        }
    }
    }

if (showTextStudio) {
    TextStudioWindow(
        textDesigns = textDesigns,
        onTextDesignChange = updateTextDesign,
        onPreviewTextDesignChange = { target, design ->
            previewTextDesigns =
                previewTextDesigns + (target to design)
        },
        onClose = {
            previewTextDesigns = emptyMap()
            showTextStudio = false
        }
    )
}
if (showAnimationStudio) {
    AnimationStudioWindow(
        onClose = {
            showAnimationStudio = false
        }
    )
}    

    if (showClockStudio) {
        Dialog(
        onDismissRequest = {
            showClockStudio = false
        },
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = when (clockStudioPosition) {
    "top_start" -> Alignment.TopStart
    "top_end" -> Alignment.TopEnd
    "bottom_start" -> Alignment.BottomStart
    else -> Alignment.BottomEnd
            }
        ) {
            Column(
            modifier = Modifier
    .fillMaxWidth(clockStudioWidth)
    .fillMaxHeight(clockStudioHeight)
    .offset {
        IntOffset(
            clockStudioOffsetX.roundToInt(),
            clockStudioOffsetY.roundToInt()
        )
    }
    
    .background(
        Color(0xFF101B2B),
        RoundedCornerShape(18.dp)
    )
    .padding(10.dp)
            ) {
                                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
    "घड़ी और तारीख की सजावट",
    color = Color(clockConfig.settingsTextColor),
    fontSize = 12.sp,
    fontWeight = FontWeight.Bold,
    modifier = Modifier
        .weight(1f)
        .pointerInput(Unit) {
            detectDragGestures { _, dragAmount ->
                clockStudioOffsetX += dragAmount.x
                clockStudioOffsetY += dragAmount.y

                prefs.edit()
                    .putFloat("clock_studio_offset_x", clockStudioOffsetX)
                    .putFloat("clock_studio_offset_y", clockStudioOffsetY)
                    .apply()
            }
        }
)

                    TextButton(
                        onClick = {
                            showClockStudio = false
                        }
                    ) {
                        Text("✕", color = Color(clockConfig.settingsTextColor))
                    }
                                }

                
                                Row(
    modifier = Modifier.fillMaxWidth().height(30.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(4.dp)
) {
    Column(modifier = Modifier.weight(1f)) {
        Text(
            "चौड़ाई ${(clockStudioWidth * 100).toInt()}%",
            color = Color(clockConfig.settingsTextColor),
            fontSize = 8.sp,
            maxLines = 1
        )
        Slider(
            modifier = Modifier
                .fillMaxWidth()
                .height(20.dp)
                .graphicsLayer { scaleY = 0.38f },
            value = clockStudioWidth,
            onValueChange = {
                clockStudioWidth = it
                prefs.edit().putFloat("clock_studio_width", it).apply()
            },
            valueRange = 0.40f..0.95f
        )
    }

    Column(modifier = Modifier.weight(1f)) {
        Text(
            "ऊँचाई ${(clockStudioHeight * 100).toInt()}%",
            color = Color(clockConfig.settingsTextColor),
            fontSize = 8.sp,
            maxLines = 1
        )
        Slider(
            modifier = Modifier
                .fillMaxWidth()
                .height(20.dp)
                .graphicsLayer { scaleY = 0.38f },
            value = clockStudioHeight,
            onValueChange = {
                clockStudioHeight = it
                prefs.edit().putFloat("clock_studio_height", it).apply()
            },
            valueRange = 0.40f..0.95f
        )
    }
}

Row(
    modifier = Modifier.fillMaxWidth().height(24.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceEvenly
) {
    Text("जगह:", color = Color(clockConfig.settingsTextColor), fontSize = 9.sp)

    TextButton(
        onClick = {
            clockStudioPosition = "top_start"
            prefs.edit().putString("clock_studio_position", "top_start").apply()
        },
        modifier = Modifier.height(23.dp),
        contentPadding = PaddingValues(horizontal = 5.dp, vertical = 0.dp)
    ) { Text("↖", color = Color.White, fontSize = 13.sp) }

    TextButton(
        onClick = {
            clockStudioPosition = "top_end"
            prefs.edit().putString("clock_studio_position", "top_end").apply()
        },
        modifier = Modifier.height(23.dp),
        contentPadding = PaddingValues(horizontal = 5.dp, vertical = 0.dp)
    ) { Text("↗", color = Color.White, fontSize = 13.sp) }

    TextButton(
        onClick = {
            clockStudioPosition = "bottom_start"
            prefs.edit().putString("clock_studio_position", "bottom_start").apply()
        },
        modifier = Modifier.height(23.dp),
        contentPadding = PaddingValues(horizontal = 5.dp, vertical = 0.dp)
    ) { Text("↙", color = Color.White, fontSize = 13.sp) }

    TextButton(
        onClick = {
            clockStudioPosition = "bottom_end"
            prefs.edit().putString("clock_studio_position", "bottom_end").apply()
        },
        modifier = Modifier.height(23.dp),
        contentPadding = PaddingValues(horizontal = 5.dp, vertical = 0.dp)
    ) { Text("↘", color = Color.White, fontSize = 13.sp) }
}
                
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(
                            androidx.compose.foundation.rememberScrollState()
                        ),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                Text(
    "घड़ी का प्रकार",
    color = Color(clockConfig.settingsTextColor),
    fontSize = 10.sp,
    fontWeight = FontWeight.SemiBold
)

Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
    OutlinedButton(
        onClick = {
            clockConfig = clockConfig.copy(mode = "Digital")
        },
        modifier = Modifier.height(28.dp),
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp)
    ) {
        Text("Digital", fontSize = 10.sp, color = Color.White)
    }

    OutlinedButton(
        onClick = {
            clockConfig = clockConfig.copy(mode = "Analog")
        },
        modifier = Modifier.height(28.dp),
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp)
    ) {
        Text("Analog", fontSize = 10.sp, color = Color.White)
    }
}
                Card(
    modifier = Modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(
        containerColor = Color(0xFF17243A)
    )
) {
    Column(
    modifier = Modifier
        .fillMaxWidth()
        .padding(7.dp)
        .offset(y = clockConfig.clockVerticalOffset.dp),
    verticalArrangement = Arrangement.spacedBy(clockConfig.clockItemSpacing.dp),
    horizontalAlignment = Alignment.CenterHorizontally
) {
        Text(
            "LIVE PREVIEW",
            color = Color(clockConfig.settingsTextColor),
            fontSize = 11.sp
        )
               
        if (clockConfig.showCustomText &&
            clockConfig.customTextPosition == "top" &&
            clockConfig.customText.isNotBlank()
        ) {
            Text(
                clockConfig.customText,
                color = Color.Unspecified,
                fontSize = clockConfig.customTextSize.sp,
                fontWeight = clockFontWeight(clockConfig.customTextFontWeight),
                fontFamily = clockFontFamily(clockConfig.customTextFontFamily),
                style = applyMasterClockTextDesign(
                    clockTextStyle(Color(clockConfig.customTextColor), clockConfig),
                    Color(clockConfig.customTextColor),
                    clockCustomTextDesign
                )
            )
        }

        if (clockConfig.mode == "Analog") {
            AnalogClockFace(
                timeMillis = clockNow,
                clockColor = Color(clockConfig.clockColor),
                showSeconds = clockConfig.showSeconds,
                design = clockConfig.design,
                hourHandColor = Color(clockConfig.hourHandColor),
                minuteHandColor = Color(clockConfig.minuteHandColor),
                secondHandColor = Color(clockConfig.secondHandColor),
                sizeDp = clockConfig.clockSizeDp.toInt(),
backgroundTransparency = clockConfig.clockBackgroundAlpha,
                masterDesign = clockFaceDesign
            )
        } else {
            DigitalClockFace(
                timeMillis = clockNow,
                clockColor = Color(clockConfig.clockColor),
                textSize = clockConfig.textSize,
                design = clockConfig.design,
                textStyle = clockConfig.textStyle,
                text3D = clockConfig.text3D,
                showSeconds = clockConfig.showSeconds,
                use24Hour = clockConfig.use24Hour,
                showAmPm = clockConfig.showAmPm,
                digitalFontFamily = clockConfig.digitalFontFamily,
                textItalic = clockConfig.textItalic,
                sizeDp = clockConfig.clockSizeDp.toInt(),
backgroundTransparency = clockConfig.clockBackgroundAlpha,
                masterDesign = clockFaceDesign
            )
        }

        if (clockConfig.showDay) {
            Text(
                SimpleDateFormat("EEEE", Locale.getDefault())
                    .format(Date(clockNow)),
                color = Color.Unspecified,
                fontSize = clockConfig.dayTextSize.sp,
                fontWeight = clockFontWeight(clockConfig.dayFontWeight),
                fontFamily = clockFontFamily(clockConfig.dayFontFamily),
                style = applyMasterClockTextDesign(
                    clockTextStyle(Color(clockConfig.dayColor), clockConfig),
                    Color(clockConfig.dayColor),
                    clockDateDesign
                )
            )
        }

        if (clockConfig.showCustomText &&
            clockConfig.customTextPosition == "middle" &&
            clockConfig.customText.isNotBlank()
        ) {
            Text(
                clockConfig.customText,
                color = Color.Unspecified,
                fontSize = clockConfig.customTextSize.sp,
                fontWeight = clockFontWeight(clockConfig.customTextFontWeight),
                fontFamily = clockFontFamily(clockConfig.customTextFontFamily),
                style = applyMasterClockTextDesign(
                    clockTextStyle(Color(clockConfig.customTextColor), clockConfig),
                    Color(clockConfig.customTextColor),
                    clockCustomTextDesign
                )
            )
        }

        if (clockConfig.showDate) {
                        Text(
                SimpleDateFormat("dd MMM", Locale.getDefault())
                    .format(Date(clockNow)),
                color = Color.Unspecified,
                fontSize = clockConfig.dateTextSize.sp,
                fontWeight = clockFontWeight(clockConfig.dateFontWeight),
                fontFamily = clockFontFamily(clockConfig.dateFontFamily),
                style = applyMasterClockTextDesign(
                    clockTextStyle(Color(clockConfig.dateColor), clockConfig),
                    Color(clockConfig.dateColor),
                    clockDateDesign
                )
            )
                        Text(
                SimpleDateFormat("yyyy", Locale.getDefault())
                    .format(Date(clockNow)),
                color = Color.Unspecified,
                fontSize = clockConfig.yearTextSize.sp,
                fontWeight = clockFontWeight(clockConfig.yearFontWeight),
                fontFamily = clockFontFamily(clockConfig.yearFontFamily),
                style = applyMasterClockTextDesign(
                    clockTextStyle(Color(clockConfig.yearColor), clockConfig),
                    Color(clockConfig.yearColor),
                    clockDateDesign
                )
            )
        }

        if (clockConfig.showCustomText &&
            clockConfig.customTextPosition == "bottom" &&
            clockConfig.customText.isNotBlank()
        ) {
                                Text(
                    clockConfig.customText,
                    color = Color.Unspecified,
                    fontSize = clockConfig.customTextSize.sp,
                    fontWeight = clockFontWeight(clockConfig.customTextFontWeight),
                    fontFamily = clockFontFamily(clockConfig.customTextFontFamily),
                    style = applyMasterClockTextDesign(
                        clockTextStyle(Color(clockConfig.customTextColor), clockConfig),
                        Color(clockConfig.customTextColor),
                        clockCustomTextDesign
                    )
                )
        }
    }
}
              
                val clockDesignNames = listOf(
                    "क्लासिक", "प्रीमियम", "मिनिमल", "स्क्वायर",
                    "रोमन", "गोल्ड", "नियोन", "मॉडर्न",
                    "एलिगेंट", "लक्स", "डार्क", "ग्लास",
                    "रॉयल", "फ्यूचर", "सिल्वर", "डिजिटल",
                    "ऑरा", "मेटल", "क्लीन", "अल्ट्रा"
                )
                
                Text(
    "डिजाइन ${clockConfig.design}/20 — ${clockDesignNames[clockConfig.design - 1]}",
    color = Color(clockConfig.settingsTextColor),
    fontSize = 15.sp,
    fontWeight = FontWeight.Bold
)

                Column(
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    (1..20).chunked(4).forEach { group ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            group.forEach { number ->
                                OutlinedButton(
                                    onClick = {
                                        clockConfig =
                                            clockConfig.copy(design = number)
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(50.dp),
                                    contentPadding = PaddingValues(2.dp),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor =
                                            if (clockConfig.design == number)
                                                Color(0xFF24516A)
                                            else
                                                Color(0xFF17243A),
                                        contentColor = Color.White
                                    )
                                ) {
                                    Column(
                                        horizontalAlignment =
                                            Alignment.CenterHorizontally
                                    ) {
                                        if (clockConfig.mode == "Analog") {
    AnalogClockFace(
        timeMillis = clockNow,
        clockColor = Color(clockConfig.clockColor),
        showSeconds = clockConfig.showSeconds,
        design = number,
        hourHandColor = Color(clockConfig.hourHandColor),
        minuteHandColor = Color(clockConfig.minuteHandColor),
        secondHandColor = Color(clockConfig.secondHandColor),
        sizeDp = 30,
        masterDesign = clockFaceDesign
    )
} else {
    DigitalClockFace(
        timeMillis = clockNow,
        clockColor = Color(clockConfig.clockColor),
        textSize = 9f,
        design = number,
        textStyle = clockConfig.textStyle,
        text3D = clockConfig.text3D,
        showSeconds = clockConfig.showSeconds,
        use24Hour = clockConfig.use24Hour,
        showAmPm = clockConfig.showAmPm,
        digitalFontFamily = clockConfig.digitalFontFamily,
                textItalic = clockConfig.textItalic,
        sizeDp = 42,
        masterDesign = clockFaceDesign
    )
                                        }
                                        }

                                        
                                        Text(
    if (clockConfig.design == number)
        "✓ ${number}. ${clockDesignNames[number - 1]}"
    else
        "${number}. ${clockDesignNames[number - 1]}",
    fontSize = 8.sp,
    maxLines = 1,
    color = if (clockConfig.design == number)
        Color(clockConfig.settingsTextColor) else Color(clockConfig.settingsTextColor),
    fontWeight = if (clockConfig.design == number)
        FontWeight.Bold else FontWeight.Normal
)
                                    }
                                }
                            }
                        }
                    }
               

                Text(
    "घड़ी का आकार: ${clockConfig.textSize.toInt()}",
    color = Color(clockConfig.settingsTextColor)
)

                Slider(
                    value = clockConfig.textSize,
                    onValueChange = {
                        clockConfig =
                            clockConfig.copy(textSize = it)
                    },
                    valueRange = 16f..60f
                )
                Text(
    "टेक्स्ट स्टाइल",
    color = Color(clockConfig.settingsTextColor)
)

OutlinedButton(
    onClick = {
        showTextPresetDialog = true
    },
    modifier = Modifier.fillMaxWidth()
) {
    Text(
        "50 स्टाइल देखें  •  ${clockConfig.textPreset + 1} चुना हुआ"
    )
}

Text(
    "डिजिटल घड़ी का फ़ॉन्ट",
    color = Color(clockConfig.settingsTextColor)
)

Row(
    horizontalArrangement = Arrangement.spacedBy(5.dp)
) {
    listOf(
        "sans" to "आधुनिक",
        "serif" to "क्लासिक",
        "mono" to "डिजिटल",
        "cursive" to "स्टाइलिश",
        "default" to "सामान्य"
    ).forEach { (font, label) ->
        OutlinedButton(
            onClick = {
                clockConfig = clockConfig.copy(
                    digitalFontFamily = font
                )
            },
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor =
                    if (clockConfig.digitalFontFamily == font)
                        Color(0xFF24516A)
                    else Color.Transparent,
                contentColor = Color.White
            ),
            contentPadding = PaddingValues(
                horizontal = 7.dp,
                vertical = 5.dp
            )
        ) {
            Text(label, fontSize = 10.sp)
        }
    }
}

Row(
    verticalAlignment = Alignment.CenterVertically
) {
    Text(
    "3D उभरा हुआ टेक्स्ट",
    color = Color(clockConfig.settingsTextColor)
)
    Spacer(Modifier.weight(1f))
    Switch(
        checked = clockConfig.text3D,
        onCheckedChange = {
            clockConfig = clockConfig.copy(text3D = it)
        }
    )
}
 
Text(
    "घड़ी का वास्तविक आकार: ${clockConfig.clockSizeDp.toInt()} dp",
    color = Color(clockConfig.settingsTextColor)
)
Slider(
    value = clockConfig.clockSizeDp,
    onValueChange = {
        clockConfig = clockConfig.copy(clockSizeDp = it)
    },
    valueRange = 80f..220f
)

Text(
    "घड़ी की ऊँचाई: ${clockConfig.clockVerticalOffset.toInt()} dp",
    color = Color(clockConfig.settingsTextColor)
)
Slider(
    value = clockConfig.clockVerticalOffset,
    onValueChange = {
        clockConfig = clockConfig.copy(clockVerticalOffset = it)
    },
    valueRange = -40f..80f
)

Text(
    "तारीख और दिन के बीच दूरी: ${clockConfig.clockItemSpacing.toInt()} dp",
    color = Color(clockConfig.settingsTextColor)
)
Slider(
    value = clockConfig.clockItemSpacing,
    onValueChange = {
        clockConfig = clockConfig.copy(clockItemSpacing = it)
    },
    valueRange = 0f..24f
)

Text(
    "घड़ी बैकग्राउंड की पारदर्शिता: ${(clockConfig.clockBackgroundAlpha * 100).toInt()}%",
    color = Color(clockConfig.settingsTextColor)
)
Slider(
    value = clockConfig.clockBackgroundAlpha,
    onValueChange = {
        clockConfig = clockConfig.copy(clockBackgroundAlpha = it)
    },
    valueRange = 0f..1f
)

                
  Text(
    "तारीख का आकार: ${clockConfig.dateTextSize.toInt()}",
    color = Color(clockConfig.settingsTextColor)
)
Slider(
    value = clockConfig.dateTextSize,
    onValueChange = {
        clockConfig = clockConfig.copy(dateTextSize = it)
    },
    valueRange = 10f..30f
)

                    Text(
    "अपने नाम / टेक्स्ट का आकार: ${clockConfig.customTextSize.toInt()}",
    color = Color(clockConfig.settingsTextColor)
)
Slider(
    value = clockConfig.customTextSize,
    onValueChange = {
        clockConfig = clockConfig.copy(customTextSize = it)
    },
    valueRange = 8f..30f
)

                    Text(
    "दिन के नाम का आकार: ${clockConfig.dayTextSize.toInt()}",
    color = Color(clockConfig.settingsTextColor)
)
Slider(
    value = clockConfig.dayTextSize,
    onValueChange = {
        clockConfig = clockConfig.copy(dayTextSize = it)
    },
    valueRange = 8f..30f
)
                    Text("दिन का फ़ॉन्ट", color = Color(clockConfig.settingsTextColor))
Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
    listOf("sans" to "आधुनिक", "serif" to "क्लासिक",
        "mono" to "डिजिटल", "cursive" to "स्टाइलिश",
        "default" to "सामान्य").forEach { (font, label) ->
        TextButton(onClick = {
            clockConfig = clockConfig.copy(dayFontFamily = font)
        }) { Text(label, fontSize = 10.sp) }
    }
}

Text("तारीख़ का फ़ॉन्ट", color = Color(clockConfig.settingsTextColor))
Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
    listOf("sans" to "आधुनिक", "serif" to "क्लासिक",
        "mono" to "डिजिटल", "cursive" to "स्टाइलिश",
        "default" to "सामान्य").forEach { (font, label) ->
        TextButton(onClick = {
            clockConfig = clockConfig.copy(dateFontFamily = font)
        }) { Text(label, fontSize = 10.sp) }
    }
}

Text("साल का फ़ॉन्ट", color = Color(clockConfig.settingsTextColor))
Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
    listOf("sans" to "आधुनिक", "serif" to "क्लासिक",
        "mono" to "डिजिटल", "cursive" to "स्टाइलिश",
        "default" to "सामान्य").forEach { (font, label) ->
        TextButton(onClick = {
            clockConfig = clockConfig.copy(yearFontFamily = font)
        }) { Text(label, fontSize = 10.sp) }
    }
}
Text(
    "साल के आकार: ${clockConfig.yearTextSize.toInt()}",
    color = Color(clockConfig.settingsTextColor)
)
Slider(
    value = clockConfig.yearTextSize,
    onValueChange = {
        clockConfig = clockConfig.copy(yearTextSize = it)
    },
    valueRange = 8f..30f
)

Text("दिन की मोटाई", color = Color(clockConfig.settingsTextColor))
Row {
    listOf("thin", "normal", "bold").forEach { weight ->
        TextButton(
            onClick = {
                clockConfig = clockConfig.copy(dayFontWeight = weight)
            },
            colors = ButtonDefaults.textButtonColors(
                containerColor = if (clockConfig.dayFontWeight == weight)
                    Color(0xFF24516A) else Color.Transparent,
                contentColor = Color.White
            )
        ) {
            Text(
                when (weight) {
                    "thin" -> "पतला"
                    "normal" -> "सामान्य"
                    else -> "मोटा"
                }
            )
        }
    }
}

Text("तारीख की मोटाई", color = Color(clockConfig.settingsTextColor))
Row {
    listOf("thin", "normal", "bold").forEach { weight ->
        TextButton(
            onClick = {
                clockConfig = clockConfig.copy(dateFontWeight = weight)
            },
            colors = ButtonDefaults.textButtonColors(
                containerColor = if (clockConfig.dateFontWeight == weight)
                    Color(0xFF24516A) else Color.Transparent,
                contentColor = Color.White
            )
        ) {
            Text(
                when (weight) {
                    "thin" -> "पतला"
                    "normal" -> "सामान्य"
                    else -> "मोटा"
                }
            )
        }
    }
}

Text("साल की मोटाई", color = Color(clockConfig.settingsTextColor))
Row {
    listOf("thin", "normal", "bold").forEach { weight ->
        TextButton(
            onClick = {
                clockConfig = clockConfig.copy(yearFontWeight = weight)
            },
            colors = ButtonDefaults.textButtonColors(
                containerColor = if (clockConfig.yearFontWeight == weight)
                    Color(0xFF24516A) else Color.Transparent,
                contentColor = Color.White
            )
        ) {
            Text(
                when (weight) {
                    "thin" -> "पतला"
                    "normal" -> "सामान्य"
                    else -> "मोटा"
                }
            )
        }
    }
}


             Text("अपने नाम का फ़ॉन्ट चुनें", color = Color(clockConfig.settingsTextColor))

Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
    listOf(
        "sans" to "आधुनिक",
        "serif" to "क्लासिक",
        "mono" to "डिजिटल",
        "cursive" to "स्टाइलिश",
        "default" to "सामान्य"
    ).forEach { (font, label) ->
        TextButton(
            onClick = {
                clockConfig = clockConfig.copy(
                    customTextFontFamily = font
                )
            }
        ) {
            Text(
                label,
                fontSize = 10.sp,
                color = if (clockConfig.customTextFontFamily == font)
                    Color(0xFF65E6D2)
                else Color.White
            )
        }
    }
}  
            OutlinedTextField(
                    value = clockConfig.customText,
                    onValueChange = {
                        clockConfig =
                            clockConfig.copy(customText = it)
                    },
                    label = { Text("अपना नाम या टेक्स्ट लिखें") },
                    modifier = Modifier.fillMaxWidth()
                )
                Text("अपने नाम की मोटाई", color = Color(clockConfig.settingsTextColor))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf("thin", "normal", "bold").forEach { weight ->
                        TextButton(
                            onClick = {
                                clockConfig = clockConfig.copy(
                                    customTextFontWeight = weight
                                )
                            },
                            colors = ButtonDefaults.textButtonColors(
                                containerColor =
                                    if (clockConfig.customTextFontWeight == weight)
                                        Color(0xFF24516A)
                                    else Color.Transparent,
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                when (weight) {
                                    "thin" -> "पतला"
                                    "normal" -> "सामान्य"
                                    else -> "मोटा"
                                }
                            )
                        }
                    }
                }
                                Text("अपने नाम की जगह चुनें")

                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    listOf(
                        "top" to "ऊपर",
                        "middle" to "बीच",
                        "bottom" to "नीचे"
                    ).forEach { (position, label) ->
                        TextButton(
                            onClick = {
                                clockConfig = clockConfig.copy(
                                    customTextPosition = position
                                )
                            },
                            colors = ButtonDefaults.textButtonColors(
                                containerColor =
                                    if (clockConfig.customTextPosition == position)
                                        Color(0xFF24516A)
                                    else Color.Transparent,
                                contentColor = Color.White
                            )
                        ) {
                            Text(label)
                        }
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("अपना टेक्स्ट दिखाएँ")
                    Spacer(Modifier.weight(1f))
                    Switch(
                        checked = clockConfig.showCustomText,
                        onCheckedChange = {
                            clockConfig =
                                clockConfig.copy(showCustomText = it)
                        }
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("तारीख दिखाएँ")
                    Spacer(Modifier.weight(1f))
                    Switch(
                        checked = clockConfig.showDate,
                        onCheckedChange = {
                            clockConfig =
                                clockConfig.copy(showDate = it)
                        }
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("दिन का नाम दिखाएँ")
                    Spacer(Modifier.weight(1f))
                    Switch(
                        checked = clockConfig.showDay,
                        onCheckedChange = {
                            clockConfig =
                                clockConfig.copy(showDay = it)
                        }
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("सेकंड दिखाएँ")
                    Spacer(Modifier.weight(1f))
                    Switch(
                        checked = clockConfig.showSeconds,
                        onCheckedChange = {
                            clockConfig =
                                clockConfig.copy(showSeconds = it)
                        }
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("24 घंटे का समय")
                    Spacer(Modifier.weight(1f))
                    Switch(
                        checked = clockConfig.use24Hour,
                        onCheckedChange = {
                            clockConfig =
                                clockConfig.copy(use24Hour = it)
                        }
                    )
                }
                                            Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("AM / PM दिखाएँ")
                    Spacer(Modifier.weight(1f))
                    Switch(
                        checked = clockConfig.showAmPm,
                        onCheckedChange = {
                            clockConfig =
                                clockConfig.copy(showAmPm = it)
                        }
                    )
                }
                        }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(
                        onClick = {
                            showClockStudio = false
                        }
                    ) {
                        Text("बंद करें")
                    }

                    TextButton(
                        onClick = {
                            showClockStudio = false
                        }
                    ) {
                        Text("सेव")
                    }
                }
                                Box(
                    modifier = Modifier
                        .align(Alignment.End)
                        .size(34.dp)
                        .pointerInput(Unit) {
                            detectDragGestures { _, dragAmount ->
                                val metrics =
                                    android.content.res.Resources.getSystem().displayMetrics

                                clockStudioWidth = (
                                    clockStudioWidth +
                                        dragAmount.x / metrics.widthPixels.toFloat()
                                    ).coerceIn(0.40f, 0.95f)

                                clockStudioHeight = (
                                    clockStudioHeight +
                                        dragAmount.y / metrics.heightPixels.toFloat()
                                    ).coerceIn(0.40f, 0.95f)

                                prefs.edit()
                                    .putFloat("clock_studio_width", clockStudioWidth)
                                    .putFloat("clock_studio_height", clockStudioHeight)
                                    .apply()
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "⤢",
                        color = Color.White,
                        fontSize = 23.sp
                    )
                                }
            }
        }
    }
        }
if (showTextPresetDialog) {
    AlertDialog(
        onDismissRequest = {
            showTextPresetDialog = false
        },
        title = {
            Text("50 टेक्स्ट स्टाइल चुनें")
        },
        text = {
            LazyColumn(
                modifier = Modifier.height(400.dp)
            ) {
                items(clockTextPresets.size) { index ->
                    val preset = clockTextPresets[index]

                    TextButton(
                        onClick = {
                            val weight = preset.weight

                            clockConfig = clockConfig.copy(
                                textPreset = index,
                                textItalic = preset.italic,
                                digitalFontFamily = preset.family,
                                dayFontFamily = preset.family,
                                dateFontFamily = preset.family,
                                yearFontFamily = preset.family,
                                customTextFontFamily = preset.family,
                                textStyle = weight,
                                dayFontWeight = weight,
                                dateFontWeight = weight,
                                yearFontWeight = weight,
                                customTextFontWeight = weight
                            )

                            showTextPresetDialog = false
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "${index + 1}. ${preset.name}",
                            color = if (clockConfig.textPreset == index)
                                Color(0xFF65E6D2)
                            else Color.White
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { showTextPresetDialog = false }
            ) {
                Text("बंद करें")
            }
        }
    )
}

if (dialog == "entry") {
    AlertDialog(
        modifier = Modifier
            .designBackground(
                designs["entry_dialog"] ?: ScreenDesign()
            )
            .hisaabLongPress(
                longPressSeconds,
                "entry_dialog",
                { target ->
                    selectedDesignTarget = target
                    showSettingsPanel = true
                }
            ),
        onDismissRequest = {
            dialog = ""
        },
        title = {
            Text(
                if (isIncome) "कमाई जोड़ें" else "खर्च जोड़ें",
                color = Color.White
            )
        },
        
        text = {
            Column {
                if (isIncome) {
                    Column {
    OutlinedTextField(
        value = entryPieceName,
        onValueChange = { newName ->
            entryPieceName = newName
            entryRateText = rates
                .find { it.name == newName.trim() }
                ?.rate
                ?.toString() ?: ""
        },
        label = { Text("पीस का नाम चुनें या नया लिखें") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(Modifier.height(6.dp))

    Box {
        OutlinedButton(
            onClick = {
                entryRateMenuExpanded = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("सेव किए हुए पीस की सूची खोलें")
        }

        DropdownMenu(
            expanded = entryRateMenuExpanded,
            onDismissRequest = {
                entryRateMenuExpanded = false
            }
        ) {
            rates.forEach { rate ->
                DropdownMenuItem(
                    text = {
                        Text("${rate.name} — ₹${money(rate.rate)}")
                    },
                    onClick = {
                        entryPieceName = rate.name
                        entryRateText = rate.rate.toString()
                        entryRateMenuExpanded = false
                    }
                )
            }
        }
    }
                    }

                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = entryQuantity,
                        onValueChange = {
                            entryQuantity = it.filter { c -> c.isDigit() }
                        },
                        label = { Text("पीस की संख्या") },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
    value = entryRateText,
    onValueChange = {
        entryRateText = it.filter { c ->
            c.isDigit() || c == '.'
        }
    },
    label = { Text("रेट (वैकल्पिक)") },
    keyboardOptions = KeyboardOptions(
        keyboardType = KeyboardType.Decimal
    ),
    modifier = Modifier.fillMaxWidth()
)

                    if (entrySelectedRate > 0) {
    Text(
        "कुल कमाई: ₹${money(entryTotal)}",
        color = mint,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    )
} else {
    Text(
        "रेट खाली है — बाद में History में जोड़ सकते हैं।",
        color = Color(0xFFFFD180),
        fontSize = 13.sp
    )
                    }

                    Spacer(Modifier.height(10.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                galleryLauncher.launch("image/*")
                            }
                        ) {
                            Text("गैलरी")
                        }

                        Button(
                            onClick = {
                                
                         cameraLauncher.launch(null)

                            }
                        ) {
                            Text("कैमरा")
                        }
                    }

                    piecePhoto?.let { bitmap ->
                        Image(
                            bitmap = bitmap.asImageBitmap(),
                            contentDescription = "पीस फोटो",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(130.dp),
                            contentScale = ContentScale.Crop
                        )
                    }

                    if (piecePhotoUri != null) {
                        Text("गैलरी की फोटो चुनी गई है", color = mint)
                    }

                } else {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("किस चीज का खर्च है?") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = amount,
                        onValueChange = { amount = it },
                        label = { Text("रकम दर्ज करें (₹)") },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Decimal
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        },
        confirmButton = {
            Button(
                enabled = if (isIncome) {
    entryPieceName.isNotBlank() &&
    entryQty > 0
} else {
    title.isNotBlank() &&
    (amount.toDoubleOrNull() ?: 0.0) > 0
},
                onClick = {
                    if (isIncome) {
                        val savedPhoto = savePiecePhoto(
                            context,
                            piecePhoto,
                            piecePhotoUri
                        )

val hasRate = entrySelectedRate > 0

val newRecord = PieceRecord(
    name = entryPieceName.trim(),
    rate = if (hasRate) entrySelectedRate else 0.0,
    quantity = entryQty,
    total = if (hasRate) entryTotal else 0.0,
    time = now(),
    photoPath = savedPhoto,
    hasRate = hasRate
)

                        records = records + newRecord
                        savePieces(prefs, records)

                        entryPieceName = ""
                        entryQuantity = ""
                        piecePhoto = null
                        piecePhotoUri = null

                    } else {
                        val value = amount.toDoubleOrNull()

                        if (value != null && value > 0) {
                            entries = entries + Entry(
                                title = title.trim(),
                                amount = value,
                                income = false,
                                time = now()
                            )

                            saveEntries(prefs, entries)
                            title = ""
                            amount = ""
                        }
                    }

                    dialog = ""
                }
            ) {
                Text("सेव करें")
            }
        },
        
        dismissButton = {
            TextButton(
                onClick = {
                    dialog = ""
                }
            ) {
                Text("रद्द करें")
            }
        },
        containerColor = if (
    (designs["entry_dialog"] ?: ScreenDesign()).gradientEnabled
) {
    Color.Transparent
} else {
    glass
},
        titleContentColor = Color.White,
        textContentColor = Color.White
    )
}

}

}
}
}
}
}

@Composable
private fun DigitalClockFace(
    timeMillis: Long,
    clockColor: Color,
    textSize: Float,
    design: Int,
    textStyle: String,
    text3D: Boolean,
    showSeconds: Boolean,
    use24Hour: Boolean,
    showAmPm: Boolean,
    digitalFontFamily: String,
        textItalic: Boolean,
    sizeDp: Int = 140,
backgroundTransparency: Float = 0f,
masterDesign: ScreenDesign = ScreenDesign()
) {
    val format = when {
        use24Hour && showSeconds -> "HH:mm:ss"
        use24Hour -> "HH:mm"
        showSeconds && showAmPm -> "hh:mm:ss a"
        showSeconds -> "hh:mm:ss"
        showAmPm -> "hh:mm a"
        else -> "hh:mm"
    }

    val timeText = SimpleDateFormat(
        format,
        Locale.getDefault()
    ).format(Date(timeMillis))

    val accents = listOf(
        Color(0xFF65E6D2), Color(0xFFFFD166),
        Color(0xFFFF8299), Color(0xFF8EAAFF),
        Color(0xFFD6A5FF), Color.White,
        Color(0xFF80DEEA), Color(0xFFFFA86B),
        Color(0xFFA5D6A7), Color(0xFFFFB7D5),
        Color(0xFFB9C7FF), Color(0xFFE6C98B),
        Color(0xFF8CE0C1), Color(0xFFFF8A80),
        Color(0xFFB39DDB), Color(0xFF80CBC4),
        Color(0xFFFFCC80), Color(0xFF90CAF9),
        Color(0xFFCE93D8), Color(0xFFFFFFFF)
    )

    val surfaces = listOf(
        Color(0xFF102A35), Color(0xFF302817),
        Color(0xFF351C2B), Color(0xFF1C2545),
        Color(0xFF2B1D3A), Color(0xFF202020),
        Color(0xFF15333A), Color(0xFF39251A),
        Color(0xFF1B3325), Color(0xFF3A2030),
        Color(0xFF202B46), Color(0xFF332B1B),
        Color(0xFF15352D), Color(0xFF3B2020),
        Color(0xFF2B2140), Color(0xFF183538),
        Color(0xFF3A2A18), Color(0xFF1C3045),
        Color(0xFF35203A), Color(0xFF171F2D)
    )
       val index = (design - 1).coerceIn(0, 19)
       val masterColors = masterDesign.colors.map { Color(it) }
       val masterColor = if (
        masterDesign.titleTextColor != ScreenDesign().titleTextColor
      ) Color(masterDesign.titleTextColor) else clockColor
       val masterGradientBrush = Brush.linearGradient(
       colors = masterColors.ifEmpty { listOf(clockColor, clockColor) },
        start = Offset.Zero,
        end = Offset(
            kotlin.math.cos(Math.toRadians(masterDesign.gradientAngle.toDouble())).toFloat() * 1000f,
            kotlin.math.sin(Math.toRadians(masterDesign.gradientAngle.toDouble())).toFloat() * 1000f
        )
    )
    val accent = masterColor
    val backgroundOpacity = 1f - backgroundTransparency.coerceIn(0f, 1f)

    val surface = Color(
        red = surfaces[index].red * 0.55f + clockColor.red * 0.45f,
        green = surfaces[index].green * 0.55f + clockColor.green * 0.45f,
        blue = surfaces[index].blue * 0.55f + clockColor.blue * 0.45f,
        alpha = backgroundOpacity
    )

    val shape = when (index % 5) {
        0 -> RoundedCornerShape(4.dp)
        1 -> RoundedCornerShape(14.dp)
        2 -> RoundedCornerShape(28.dp)
        3 -> RoundedCornerShape(50.dp)
        else -> RoundedCornerShape(2.dp)
    }

    val weight = clockFontWeight(textStyle)
        val selectedFontFamily = when (digitalFontFamily) {
        "serif" -> FontFamily.Serif
        "mono" -> FontFamily.Monospace
        "cursive" -> FontFamily.Cursive
        "default" -> FontFamily.Default
        else -> FontFamily.SansSerif
        }

    val letterSpace = when (index % 4) {
        0 -> 2.sp
        1 -> 1.sp
        2 -> 0.sp
        else -> 3.sp
    }

    Box(
        modifier = Modifier
            .width(sizeDp.dp)
            .height((sizeDp * 0.55f).dp)
            .shadow(
                elevation = when (index % 4) {
                    0 -> 2.dp
                    1 -> 8.dp
                    2 -> 14.dp
                    else -> 5.dp
                },
                shape = shape
            )
                        .background(
                brush = if (masterDesign.gradientEnabled && masterColors.size >= 2) {
                    masterGradientBrush
                } else {
                    Brush.linearGradient(
                        colors = when (index % 4) {
                            0 -> listOf(surface, surface.copy(alpha = 0.75f * backgroundOpacity))
                            1 -> listOf(surface, accent.copy(alpha = 0.30f * backgroundOpacity))
                            2 -> listOf(accent.copy(alpha = 0.22f * backgroundOpacity), surface)
                            else -> listOf(surface, Color.Black.copy(alpha = backgroundOpacity))
                        }
                    )
                },
                shape = shape
            )
                        .border(
                width = when (index % 4) {
                    0 -> 1.dp
                    1 -> 2.dp
                    2 -> 1.5.dp
                    else -> 0.7.dp
                },
                brush = if (masterDesign.gradientEnabled && masterColors.size >= 2) {
                    masterGradientBrush
                } else {
    androidx.compose.ui.graphics.SolidColor(accent)
                },
                shape = shape
            )
                        .padding(
                horizontal = if (sizeDp < 100) 3.dp else 12.dp,
                vertical = if (sizeDp < 100) 2.dp else 6.dp
            ),
        contentAlignment = Alignment.Center
    ) {
                               Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    brush = Brush.linearGradient(
                                                colors = listOf(
                            Color.White.copy(alpha = 0.22f * backgroundOpacity),
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.10f * backgroundOpacity)
                        )
                    ),
                    shape = shape
                )
        )
                        Text(
            text = timeText,
            color = accent,
            fontSize = textSize.sp,
            fontWeight = weight,
            fontFamily = selectedFontFamily,
            letterSpacing = letterSpace,
            style = androidx.compose.ui.text.TextStyle(
                brush = if (masterDesign.gradientEnabled && masterColors.size >= 2) {
                    masterGradientBrush
                } else {
                    null
                },
                fontStyle = if (textItalic) FontStyle.Italic else FontStyle.Normal,
                shadow = if (text3D || index % 4 == 1) {
                    androidx.compose.ui.graphics.Shadow(
                        color = accent.copy(alpha = 0.65f),
                        offset = Offset(
                            if (index % 2 == 0) 2f else 0f,
                            3f
                        ),
                        blurRadius = if (index % 4 == 1) 12f else 4f
                    )
                } else {
                    null
                }
            )
        )
    }
}



@Composable
private fun AnalogClockFace(
    timeMillis: Long,
    clockColor: Color,
    showSeconds: Boolean,
    design: Int,
    hourHandColor: Color,
    minuteHandColor: Color,
    secondHandColor: Color,
    sizeDp: Int = 140,
backgroundTransparency: Float = 0f,
masterDesign: ScreenDesign = ScreenDesign()
) {
    val calendar = java.util.Calendar.getInstance().apply {
        timeInMillis = timeMillis
    }

    val second = calendar.get(java.util.Calendar.SECOND)
    val minute = calendar.get(java.util.Calendar.MINUTE)
    val hour = calendar.get(java.util.Calendar.HOUR)

    val faces = listOf(
        Color(0xFF101B2D), Color(0xFF202B40),
        Color(0xFF202020), Color(0xFF382344),
        Color(0xFF123B38), Color(0xFF111820),
        Color(0xFF3B202A), Color(0xFF263238),
        Color(0xFF382D1C), Color(0xFF202044),
        Color(0xFF172D3A), Color(0xFF30251D),
        Color(0xFF29213B), Color(0xFF18302A),
        Color(0xFF252525), Color(0xFF26334A),
        Color(0xFF3A2630), Color(0xFF183B48),
        Color(0xFF28213A), Color(0xFF172A25)
    )

    val accents = listOf(
        Color(0xFF65E6D2), Color(0xFFFFD166),
        Color(0xFFFFFFFF), Color(0xFFD69BFF),
        Color(0xFF8EF0C5), Color(0xFFFF929F),
        Color(0xFFFFC078), Color(0xFF90CAF9),
        Color(0xFFFFD166), Color(0xFFB7A4FF),
        Color(0xFF65E6D2), Color(0xFFFFB86B),
        Color(0xFFE6B8FF), Color(0xFF9BE7B1),
        Color(0xFFFFFFFF), Color(0xFF8EAAFF),
        Color(0xFFFFA6B5), Color(0xFF80DEEA),
        Color(0xFFC5A3FF), Color(0xFFA5D6A7)
    )

        val index = (design - 1).coerceIn(0, 19)
    val backgroundOpacity = 1f - backgroundTransparency.coerceIn(0f, 1f)

    val faceColor = Color(
        red = faces[index].red * 0.55f + clockColor.red * 0.45f,
        green = faces[index].green * 0.55f + clockColor.green * 0.45f,
        blue = faces[index].blue * 0.55f + clockColor.blue * 0.45f,
        alpha = backgroundOpacity
    )
            val masterColors = masterDesign.colors.map { Color(it) }
    val masterColor = if (
        masterDesign.titleTextColor != ScreenDesign().titleTextColor
    ) Color(masterDesign.titleTextColor) else clockColor
    val masterGradientBrush = Brush.linearGradient(
        colors = masterColors.ifEmpty { listOf(clockColor, clockColor) },
        start = Offset.Zero,
        end = Offset(
            kotlin.math.cos(Math.toRadians(masterDesign.gradientAngle.toDouble())).toFloat() * 1000f,
            kotlin.math.sin(Math.toRadians(masterDesign.gradientAngle.toDouble())).toFloat() * 1000f
        )
    )
    val accent = masterColor
    val roman = index in 4..7 || index in 16..19
    val noNumbers = index in listOf(2, 6, 10, 14, 18)
    val largeNumbers = index in listOf(1, 5, 9, 13, 17)
    val doubleRing = index % 2 == 0
    val boldMarkers = index % 4 == 0
    val squareStyle = index in listOf(3, 7, 11, 15, 19)

    Canvas(modifier = Modifier.size(sizeDp.dp)) {
        val radius = size.minDimension / 2f
        val center = Offset(size.width / 2f, size.height / 2f)

        // Outer shadow and dial
        drawCircle(
            color = Color.Black.copy(alpha = 0.45f),
            radius = radius * 0.97f,
            center = Offset(center.x, center.y + 3.dp.toPx())
        )

                if (masterDesign.gradientEnabled && masterColors.size >= 2) {
            drawCircle(
                brush = masterGradientBrush,
                radius = radius * 0.94f,
                center = center
            )
        } else {
            drawCircle(
                color = faceColor,
                radius = radius * 0.94f,
                center = center
            )
                }
        drawCircle(
            brush = androidx.compose.ui.graphics.Brush.linearGradient(
                                colors = listOf(
                    Color.White.copy(alpha = 0.28f * backgroundOpacity),
                    Color.Transparent,
                    Color.Black.copy(alpha = 0.12f * backgroundOpacity)
                ),
                start = Offset(0f, 0f),
                end = Offset(size.width, size.height)
            ),
            radius = radius * 0.94f,
            center = center
        )
        // Main border
                drawCircle(
            brush = if (masterDesign.gradientEnabled && masterColors.size >= 2) {
                masterGradientBrush
            } else {
                androidx.compose.ui.graphics.SolidColor(accent)
            },
            radius = radius * 0.94f,
            center = center,
            style = Stroke(
                width = if (boldMarkers) 5.dp.toPx() else 2.dp.toPx()
            )
        )
        // Inner decorative ring
        if (doubleRing) {
                        drawCircle(
                brush = if (masterDesign.gradientEnabled && masterColors.size >= 2) {
                    masterGradientBrush
                } else {
                 androidx.compose.ui.graphics.SolidColor(accent.copy(alpha = 0.55f))
                },
                radius = radius * 0.85f,
                center = center,
                style = Stroke(width = 1.5.dp.toPx())
            )
        }

        if (squareStyle) {
            drawCircle(
                color = Color.White.copy(alpha = 0.10f),
                radius = radius * 0.74f,
                center = center,
                style = Stroke(width = 2.dp.toPx())
            )
        }

        // 60 minute markers
        for (i in 0 until 60) {
            val angle = Math.PI * i / 30.0 - Math.PI / 2.0
            val isHour = i % 5 == 0

            val outer = radius * 0.82f
            val inner = when {
                isHour -> radius * 0.66f
                index % 3 == 1 -> radius * 0.77f
                else -> radius * 0.78f
            }

            val start = Offset(
                center.x + (outer * kotlin.math.cos(angle)).toFloat(),
                center.y + (outer * kotlin.math.sin(angle)).toFloat()
            )

            val end = Offset(
                center.x + (inner * kotlin.math.cos(angle)).toFloat(),
                center.y + (inner * kotlin.math.sin(angle)).toFloat()
            )

                        drawLine(
                brush = if (masterDesign.gradientEnabled && masterColors.size >= 2) {
                    masterGradientBrush
                } else {
                    androidx.compose.ui.graphics.SolidColor(accent.copy(alpha = if (isHour) 1f else 0.55f))
                },
                start = start,
                end = end,
                strokeWidth = when {
                    isHour && boldMarkers -> 3.5.dp.toPx()
                    isHour -> 2.5.dp.toPx()
                    else -> 1.dp.toPx()
                }
            )
        }

        // Clock numbers
        if (!noNumbers) {
            val numbers = if (roman) {
                listOf(
                    "XII", "I", "II", "III", "IV", "V",
                    "VI", "VII", "VIII", "IX", "X", "XI"
                )
            } else {
                listOf(
                    "12", "1", "2", "3", "4", "5",
                    "6", "7", "8", "9", "10", "11"
                )
            }

            val paint = android.graphics.Paint().apply {
                isAntiAlias = true
                textAlign = android.graphics.Paint.Align.CENTER
                textSize = radius * if (largeNumbers) 0.19f else 0.15f
                    color = android.graphics.Color.argb(
                    255,
                    (accent.red * 255).toInt(),
                    (accent.green * 255).toInt(),
                    (accent.blue * 255).toInt()
                )
                typeface = when {
                    roman -> android.graphics.Typeface.create(
                        "serif",
                        android.graphics.Typeface.BOLD
                    )
                    index % 3 == 0 -> android.graphics.Typeface.create(
                        "sans-serif-condensed",
                        android.graphics.Typeface.BOLD
                    )
                    else -> android.graphics.Typeface.DEFAULT_BOLD
                }
            }

            val nativeCanvas = drawContext.canvas.nativeCanvas

            for (i in 0 until 12) {
                val angle = Math.PI * i / 6.0 - Math.PI / 2.0
                val x = center.x +
                    (radius * 0.55f * kotlin.math.cos(angle)).toFloat()
                val y = center.y +
                    (radius * 0.55f * kotlin.math.sin(angle)).toFloat()

                nativeCanvas.drawText(
                    numbers[i],
                    x,
                    y + paint.textSize / 3f,
                    paint
                )
            }
        }

        // Decorative center rings
        if (index in listOf(8, 9, 10, 11, 12)) {
            drawCircle(
                color = accent.copy(alpha = 0.25f),
                radius = radius * 0.20f,
                center = center,
                style = Stroke(width = 2.dp.toPx())
            )
        }

        fun hand(
            angle: Double,
            length: Float,
            width: Float,
            color: Color
        ) {
            val end = Offset(
                center.x + (length * kotlin.math.cos(angle)).toFloat(),
                center.y + (length * kotlin.math.sin(angle)).toFloat()
            )

            drawLine(
                color = Color.Black.copy(alpha = 0.35f),
                start = Offset(center.x + 1.5f, center.y + 1.5f),
                end = Offset(end.x + 1.5f, end.y + 1.5f),
                strokeWidth = width + 1.dp.toPx(),
                cap = androidx.compose.ui.graphics.StrokeCap.Round
            )

                        drawLine(
                color = color.copy(alpha = 0.30f),
                start = Offset(center.x + 2f, center.y + 2f),
                end = Offset(end.x + 2f, end.y + 2f),
                strokeWidth = width + 3.dp.toPx(),
                cap = androidx.compose.ui.graphics.StrokeCap.Round
            )

                        if (masterDesign.gradientEnabled && masterColors.size >= 2) {
                drawLine(
                    brush = masterGradientBrush,
                    start = center,
                    end = end,
                    strokeWidth = width,
                    cap = androidx.compose.ui.graphics.StrokeCap.Round
                )
            } else {
                drawLine(
                    color = color,
                    start = center,
                    end = end,
                    strokeWidth = width,
                    cap = androidx.compose.ui.graphics.StrokeCap.Round
                )
           }
    }

        val hourAngle =
            Math.PI * (hour + minute / 60.0) / 6.0 - Math.PI / 2.0

        val minuteAngle =
            Math.PI * (minute + second / 60.0) / 30.0 - Math.PI / 2.0

        val secondAngle =
            Math.PI * second / 30.0 - Math.PI / 2.0

                hand(hourAngle, radius * 0.40f, 4.dp.toPx(), accent)
        hand(minuteAngle, radius * 0.61f, 2.5.dp.toPx(), accent)

        if (showSeconds) {
            hand(secondAngle, radius * 0.72f, 1.2.dp.toPx(), accent)
        }

        // Center cap
        drawCircle(
            color = Color.Black.copy(alpha = 0.4f),
            radius = 6.dp.toPx(),
            center = Offset(center.x + 1.dp.toPx(), center.y + 1.dp.toPx())
        )

                drawCircle(
            color = accent.copy(alpha = 0.35f),
            radius = 6.dp.toPx(),
            center = Offset(center.x - 1.dp.toPx(), center.y - 1.dp.toPx())
        )

        drawCircle(
            color = accent,
            radius = 4.dp.toPx(),
            center = center
        )

        drawCircle(
            color = Color.White.copy(alpha = 0.65f),
            radius = 1.5.dp.toPx(),
            center = Offset(center.x - 1.dp.toPx(), center.y - 1.dp.toPx())
        )
    }
}
private fun Modifier.hisaabLongPress(
    seconds: Float,
    target: String,
    onLongPress: (String) -> Unit
): Modifier = pointerInput(seconds, target, onLongPress) {
    awaitEachGesture {
        val down = awaitFirstDown(requireUnconsumed = false)

        val releasedBeforeTimeout = withTimeoutOrNull(
            (seconds.coerceIn(0.5f, 5f) * 1000).toLong()
        ) {
            var released = false

            while (!released) {
                val event = awaitPointerEvent()
                val change = event.changes.firstOrNull {
                    it.id == down.id
                }

                if (change == null || !change.pressed) {
                    released = true
                }
            }

            true
        } ?: false

        if (!releasedBeforeTimeout) {
            onLongPress(target)

            var pressed = true

            while (pressed) {
                val event = awaitPointerEvent()
                val change = event.changes.firstOrNull {
                    it.id == down.id
                }

                if (change == null) {
                    pressed = false
                } else {
                    change.consume()
                    pressed = change.pressed
                }
            }
        }
    }
}


private val studioTextureEffects = setOf(
     "gold",
    "metallic",
    "rose-gold",
    "silver",
    "steel",
    "chrome",
    "copper",
    "marble",
    "wood",
    "carbon-fiber",
    "leather",
    "denim",
    "concrete",
    "paper",
    "paper-texture"
)

private fun createStudioTexture(
    effect: String
): androidx.compose.ui.graphics.ImageBitmap {

    val side = 256

    val bitmap = Bitmap.createBitmap(
        side,
        side,
        Bitmap.Config.ARGB_8888
    )

    val canvas = android.graphics.Canvas(bitmap)

    val paint = android.graphics.Paint(
        android.graphics.Paint.ANTI_ALIAS_FLAG
    )

    val random = kotlin.random.Random(effect.hashCode())

    fun rgb(r: Int, g: Int, b: Int): Int {
        return android.graphics.Color.rgb(r, g, b)
    }

    fun argb(a: Int, r: Int, g: Int, b: Int): Int {
        return android.graphics.Color.argb(a, r, g, b)
    }

    when {
        effect in setOf(
            "gold", "rose-gold", "silver",
            "steel", "chrome", "copper"
        ) -> {

            val shades = when (effect) {
                "gold" -> intArrayOf(
                    rgb(255, 248, 210),
                    rgb(190, 140, 25),
                    rgb(255, 239, 155),
                    rgb(115, 75, 10),
                    rgb(255, 255, 255),
                    rgb(210, 165, 45)
                )

                "rose-gold" -> intArrayOf(
                    rgb(255, 235, 225),
                    rgb(190, 105, 95),
                    rgb(255, 245, 235),
                    rgb(135, 65, 65)
                )

                "silver", "chrome" -> intArrayOf(
                    rgb(255, 255, 255),
                    rgb(125, 145, 155),
                    rgb(245, 250, 255),
                    rgb(65, 80, 90),
                    rgb(255, 255, 255)
                )

                "copper" -> intArrayOf(
                    rgb(255, 210, 160),
                    rgb(165, 85, 40),
                    rgb(255, 225, 185),
                    rgb(95, 45, 25)
                )

                else -> intArrayOf(
                    rgb(225, 235, 240),
                    rgb(95, 115, 125),
                    rgb(255, 255, 255),
                    rgb(75, 90, 100)
                )
            }

            paint.shader = android.graphics.LinearGradient(
                0f,
                0f,
                side.toFloat(),
                0f,
                shades,
                null,
                android.graphics.Shader.TileMode.MIRROR
            )

            canvas.drawRect(
                0f, 0f,
                side.toFloat(), side.toFloat(),
                paint
            )

            paint.shader = null
            paint.style = android.graphics.Paint.Style.STROKE

            repeat(180) {
                val y = random.nextFloat() * side
                paint.color = argb(
                    random.nextInt(12, 65),
                    255, 255, 255
                )
                paint.strokeWidth = random.nextFloat() * 1.4f + 0.2f
                canvas.drawLine(
                    0f, y,
                    side.toFloat(), y,
                    paint
                )
            }

            if (effect == "gold") {
                paint.style = android.graphics.Paint.Style.FILL

                repeat(220) {
                    paint.color = argb(
                        random.nextInt(70, 220),
                        255, 235, 150
                    )

                    val x = random.nextFloat() * side
                    val y = random.nextFloat() * side
                    val radius = random.nextFloat() * 1.7f + 0.3f

                    canvas.drawCircle(x, y, radius, paint)
                }
            }
        }

        effect == "marble" -> {

            canvas.drawColor(rgb(242, 242, 237))

            paint.style = android.graphics.Paint.Style.STROKE

            repeat(11) { vein ->
                val path = android.graphics.Path()
                val phase = random.nextFloat() * 6.28f
                val amplitude = random.nextFloat() * 13f + 5f
                val center = random.nextFloat() * side

                for (y in 0..side step 3) {
                    val wave = kotlin.math.sin(
                        y / side.toFloat() *
                            Math.PI * 4.0 + phase
                    ).toFloat()

                    val x = center + wave * amplitude

                    if (y == 0) {
                        path.moveTo(x, y.toFloat())
                    } else {
                        path.lineTo(x, y.toFloat())
                    }
                }

                paint.color = if (vein % 3 == 0) {
                    argb(115, 95, 105, 115)
                } else {
                    argb(65, 155, 160, 165)
                }

                paint.strokeWidth = if (vein % 3 == 0) 2.2f else 1f

                canvas.drawPath(path, paint)
            }
        }

        effect == "wood" -> {

            paint.shader = android.graphics.LinearGradient(
                0f, 0f,
                0f, side.toFloat(),
                intArrayOf(
                    rgb(145, 88, 42),
                    rgb(100, 55, 25),
                    rgb(175, 110, 55),
                    rgb(85, 45, 22)
                ),
                null,
                android.graphics.Shader.TileMode.MIRROR
            )

            canvas.drawRect(
                0f, 0f,
                side.toFloat(), side.toFloat(),
                paint
            )

            paint.shader = null
            paint.style = android.graphics.Paint.Style.STROKE

            repeat(42) { line ->
                val path = android.graphics.Path()
                val baseY = line * 6f + 3f
                val phase = line * 0.65f

                for (x in 0..side step 4) {
                    val wave = kotlin.math.sin(
                        x / side.toFloat() *
                            Math.PI * 4.0 + phase
                    ).toFloat()

                    val y = baseY + wave * 3.5f

                    if (x == 0) {
                        path.moveTo(x.toFloat(), y)
                    } else {
                        path.lineTo(x.toFloat(), y)
                    }
                }

                paint.color = argb(
                    random.nextInt(35, 105),
                    45, 22, 10
                )
                paint.strokeWidth = random.nextFloat() * 1.5f + 0.5f

                canvas.drawPath(path, paint)
            }
        }

        effect == "carbon-fiber" -> {

            canvas.drawColor(rgb(22, 26, 32))

            paint.style = android.graphics.Paint.Style.FILL

            for (y in 0 until side step 16) {
                for (x in 0 until side step 16) {
                    val alternate = ((x / 16) + (y / 16)) % 2 == 0

                    paint.color = if (alternate) {
                        rgb(55, 62, 70)
                    } else {
                        rgb(20, 24, 30)
                    }

                    canvas.drawRect(
                        x.toFloat(),
                        y.toFloat(),
                        x + 16f,
                        y + 16f,
                        paint
                    )

                    paint.color = argb(100, 125, 135, 145)
                    canvas.drawLine(
                        x.toFloat(),
                        y.toFloat(),
                        x + 16f,
                        y + 16f,
                        paint
                    )
                }
            }
        }

        effect == "leather" -> {

            canvas.drawColor(rgb(75, 38, 25))

            paint.style = android.graphics.Paint.Style.FILL

            repeat(1800) {
                paint.color = if (random.nextBoolean()) {
                    argb(55, 20, 10, 5)
                } else {
                    argb(55, 220, 155, 100)
                }

                val x = random.nextFloat() * side
                val y = random.nextFloat() * side
                val radius = random.nextFloat() * 1.3f + 0.3f

                canvas.drawCircle(x, y, radius, paint)
            }
        }

        effect == "denim" -> {

            canvas.drawColor(rgb(35, 75, 125))

            paint.style = android.graphics.Paint.Style.STROKE
            paint.strokeWidth = 1f

            for (i in 0..side step 5) {
                paint.color = argb(90, 165, 195, 225)
                canvas.drawLine(
                    i.toFloat(), 0f,
                    i.toFloat(), side.toFloat(),
                    paint
                )

                paint.color = argb(75, 10, 35, 75)
                canvas.drawLine(
                    0f, i.toFloat(),
                    side.toFloat(), i.toFloat(),
                    paint
                )
            }
        }

        effect == "concrete" -> {

            canvas.drawColor(rgb(125, 130, 132))

            paint.style = android.graphics.Paint.Style.FILL

            repeat(2600) {
                val shade = random.nextInt(75, 190)

                paint.color = argb(
                    random.nextInt(35, 130),
                    shade, shade, shade
                )

                val x = random.nextFloat() * side
                val y = random.nextFloat() * side
                val radius = random.nextFloat() * 1.8f + 0.3f

                canvas.drawCircle(x, y, radius, paint)
            }
        }

        else -> {

            canvas.drawColor(rgb(239, 225, 190))

            paint.style = android.graphics.Paint.Style.STROKE

            repeat(700) {
                val x = random.nextFloat() * side
                val y = random.nextFloat() * side

                paint.color = argb(
                    random.nextInt(30, 100),
                    120, 95, 65
                )

                paint.strokeWidth = random.nextFloat() * 1.2f + 0.2f

                canvas.drawLine(
                    x,
                    y,
                    x + random.nextFloat() * 8f + 2f,
                    y + random.nextFloat() * 1.5f,
                    paint
                )
            }
        }
    }

    return bitmap.asImageBitmap()
}


@Composable
private fun AppTextScope(
    design: TextDesign?,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalAppTextDesign provides design,
        content = content
    )
}

private val LocalAppTextDesign =
    staticCompositionLocalOf<TextDesign?> { null }

@Composable
private fun Text(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    fontSize: androidx.compose.ui.unit.TextUnit =
        androidx.compose.ui.unit.TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: androidx.compose.ui.unit.TextUnit =
        androidx.compose.ui.unit.TextUnit.Unspecified,
    textDecoration: androidx.compose.ui.text.style.TextDecoration? = null,
    textAlign: androidx.compose.ui.text.style.TextAlign? = null,
    lineHeight: androidx.compose.ui.unit.TextUnit =
        androidx.compose.ui.unit.TextUnit.Unspecified,
    overflow: androidx.compose.ui.text.style.TextOverflow =
        androidx.compose.ui.text.style.TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: (androidx.compose.ui.text.TextLayoutResult) -> Unit = {},
    style: androidx.compose.ui.text.TextStyle = LocalTextStyle.current
) {
    val design = LocalAppTextDesign.current

    if (design == null) {
        MaterialText(
            text = text,
            modifier = modifier,
            color = color,
            fontSize = fontSize,
            fontStyle = fontStyle,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            letterSpacing = letterSpacing,
            textDecoration = textDecoration,
            textAlign = textAlign,
            lineHeight = lineHeight,
            overflow = overflow,
            softWrap = softWrap,
            maxLines = maxLines,
            minLines = minLines,
            onTextLayout = onTextLayout,
            style = style
        )
    } else {
        StudioText(
            text = text,
            design = design,
            defaultColor = if (color != Color.Unspecified) {
                color
            } else if (style.color != Color.Unspecified) {
                style.color
            } else {
                Color.White
            },
            defaultSize = when {
                fontSize != androidx.compose.ui.unit.TextUnit.Unspecified ->
                    fontSize.value
                style.fontSize != androidx.compose.ui.unit.TextUnit.Unspecified ->
                    style.fontSize.value
                else -> 16f
            },
            defaultWeight = fontWeight
                ?: style.fontWeight
                ?: FontWeight.Normal,
            modifier = modifier,
            textAlign = textAlign,
            textDecoration = textDecoration,
            maxLines = maxLines,
            minLines = minLines,
            softWrap = softWrap,
            overflow = overflow,
            onTextLayout = onTextLayout,
            baseStyle = style
        )
    }
}


@Composable
private fun StudioText(
    text: String,
    design: TextDesign?,
    defaultColor: Color,
    defaultSize: Float = 16f,
    defaultWeight: FontWeight = FontWeight.Normal,
    modifier: Modifier = Modifier,
    textAlign: androidx.compose.ui.text.style.TextAlign? = null,
    textDecoration: androidx.compose.ui.text.style.TextDecoration? = null,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    softWrap: Boolean = true,
    overflow: androidx.compose.ui.text.style.TextOverflow =
        androidx.compose.ui.text.style.TextOverflow.Clip,
    onTextLayout: (androidx.compose.ui.text.TextLayoutResult) -> Unit = {},
    baseStyle: androidx.compose.ui.text.TextStyle = LocalTextStyle.current
) {

    val effect = design?.textEffect ?: "none"
        val textureBrush = if (effect in studioTextureEffects) {
        remember(effect) {
            val textureImage = createStudioTexture(effect)

            object : androidx.compose.ui.graphics.ShaderBrush() {
                override fun createShader(
                    size: androidx.compose.ui.geometry.Size
                ): androidx.compose.ui.graphics.Shader {
                    return androidx.compose.ui.graphics.ImageShader(
                        textureImage,
                        androidx.compose.ui.graphics.TileMode.Repeated,
                        androidx.compose.ui.graphics.TileMode.Repeated
                    )
                }
            }
        }
    } else {
        null
        }

    val effectPalette = when (effect) {
        "bubble" -> listOf(
            Color(0xFFFFB3D1), Color(0xFFFF5FA2),
            Color(0xFFFFFFFF), Color(0xFFCE72D8),
            Color(0xFF8E3B9C)
        )
        "extrude" -> listOf(
            Color(0xFFFFF3B0), Color(0xFFFFC857),
            Color(0xFFB87333), Color(0xFF713F12)
        )
        "metallic", "gold" -> listOf(
            Color(0xFFFFF9C4), Color(0xFFFFD54F),
            Color(0xFFFFFFFF), Color(0xFFB8860B),
            Color(0xFFFFE082)
        )
        "rose-gold" -> listOf(
            Color(0xFFFFE0D6), Color(0xFFE8A08B),
            Color(0xFFFFFFFF), Color(0xFFAD6559)
        )
        "silver", "steel", "chrome" -> listOf(
            Color(0xFFFFFFFF), Color(0xFFCFD8DC),
            Color(0xFF607D8B), Color(0xFFFFFFFF),
            Color(0xFF90A4AE)
        )
        "copper" -> listOf(
            Color(0xFFFFCC80), Color(0xFFBF7040),
            Color(0xFFFFE0B2), Color(0xFF713F25)
        )
        "glass" -> listOf(
            Color(0xFFE0F7FA), Color(0xFF80DEEA),
            Color(0xFFFFFFFF), Color(0xFF4DD0E1),
            Color(0xFFB2EBF2)
        )
        "liquid" -> listOf(
            Color(0xFFB2EBF2), Color(0xFF00BCD4),
            Color(0xFFFFFFFF), Color(0xFF00838F)
        )
        "ice" -> listOf(
            Color(0xFFFFFFFF), Color(0xFFB3E5FC),
            Color(0xFF4FC3F7), Color(0xFFE1F5FE)
        )
        "neon" -> listOf(
            Color(0xFFFF00E5), Color(0xFF00E5FF),
            Color(0xFFFFFFFF), Color(0xFFB2FF59)
        )
        "laser" -> listOf(
            Color(0xFF80D8FF), Color(0xFF2979FF),
            Color(0xFFFFFFFF), Color(0xFF00E5FF)
        )
        "plasma" -> listOf(
            Color(0xFFE040FB), Color(0xFF7C4DFF),
            Color(0xFF00E5FF), Color(0xFFFFFFFF)
        )
        "fire" -> listOf(
            Color(0xFFFFFF8D), Color(0xFFFF9800),
            Color(0xFFFF3D00), Color(0xFFB71C1C)
        )
        "rainbow" -> listOf(
            Color(0xFFFF1744), Color(0xFFFF9100),
            Color(0xFFFFFF00), Color(0xFF00E676),
            Color(0xFF2979FF), Color(0xFFD500F9)
        )
        "holographic" -> listOf(
            Color(0xFFF8BBD0), Color(0xFFB39DDB),
            Color(0xFF80DEEA), Color(0xFFFFF59D),
            Color(0xFFFFFFFF)
        )
        "digital", "pixel", "matrix" -> listOf(
            Color(0xFFB9F6CA), Color(0xFF00E676),
            Color(0xFF00BFA5), Color(0xFF004D40)
        )
        "graffiti" -> listOf(
            Color(0xFFFF4081), Color(0xFFFFD740),
            Color(0xFF40C4FF), Color(0xFFB388FF)
        )
        "ink", "chalk" -> listOf(
            Color(0xFFFFFFFF), Color(0xFFE0E0E0),
            Color(0xFFB0BEC5), Color(0xFF78909C)
        )
        "paper" -> listOf(
            Color(0xFFFFF3E0), Color(0xFFFFCC80),
            Color(0xFFBCAAA4), Color(0xFF8D6E63)
        )
        "wood" -> listOf(
            Color(0xFFFFD180), Color(0xFFB7793E),
            Color(0xFF8D5524), Color(0xFF4E342E)
        )
        "marble" -> listOf(
            Color(0xFFFFFFFF), Color(0xFFECEFF1),
            Color(0xFF90A4AE), Color(0xFFFFFFFF)
        )
        "royal" -> listOf(
            Color(0xFFFFF1B8), Color(0xFFD4AF37),
            Color(0xFFFFE082), Color(0xFF8E6B16)
        )
        "retro" -> listOf(
            Color(0xFFFFD54F), Color(0xFFFF7043),
            Color(0xFFAB47BC), Color(0xFF4527A0)
        )
        "comic" -> listOf(
            Color(0xFFFFFF00), Color(0xFFFF4081),
            Color(0xFF40C4FF), Color(0xFFFFFFFF)
        )
        "tropical" -> listOf(
            Color(0xFF00C853), Color(0xFFFFFF00),
            Color(0xFF00B0FF), Color(0xFFFF7043)
        )
        "hologram" -> listOf(
            Color(0xFFFFFFFF), Color(0xFFB388FF),
            Color(0xFF40C4FF), Color(0xFFFF80AB)
        )
        else -> listOf(
            design?.let { Color(it.gradientStartColor) } ?: defaultColor,
            design?.let { Color(it.gradientEndColor) } ?: defaultColor
        )
    }
val visibleFallback = defaultColor.takeIf {
    it.alpha > 0.05f
} ?: Color.White

val visibleTextColor = design?.let {
    Color(it.textColor)
}?.takeIf {
    it.alpha > 0.05f
} ?: visibleFallback

val visibleGradientStart = design?.let {
    Color(it.gradientStartColor)
}?.takeIf {
    it.alpha > 0.05f
} ?: visibleTextColor

val visibleGradientEnd = design?.let {
    Color(it.gradientEndColor)
}?.takeIf {
    it.alpha > 0.05f
} ?: visibleTextColor
val gradientBrush = if (design?.gradientEnabled == true) {
    val angle = Math.toRadians(
        design.gradientAngle.toDouble()
    )
    val dx = cos(angle).toFloat() * 500f
    val dy = sin(angle).toFloat() * 500f

    Brush.linearGradient(
        colors = listOf(
            visibleGradientStart
        ) + effectPalette.drop(1).dropLast(1) + listOf(
            visibleGradientEnd
        ),
        start = Offset(-dx, -dy),
        end = Offset(dx, dy)
    )
} else {
    null
}

    val textShadow = design?.let { current ->
        when (effect) {
            "neon", "laser", "plasma", "special-glow" ->
                androidx.compose.ui.graphics.Shadow(
                    color = effectPalette.first(),
                    offset = Offset.Zero,
                    blurRadius = 18f + current.glow * 8f
                )

            "bubble" ->
                androidx.compose.ui.graphics.Shadow(
                    color = Color(0xFF8E3B9C),
                    offset = Offset(
                        current.depth.coerceAtLeast(4f),
                        current.depth.coerceAtLeast(4f)
                    ),
                    blurRadius = 2f
                )

            "extrude" ->
                androidx.compose.ui.graphics.Shadow(
                    color = Color(0xFF3E2723),
                    offset = Offset(
                        current.depth.coerceAtLeast(5f),
                        current.depth.coerceAtLeast(5f)
                    ),
                    blurRadius = 1f
                )

            "metallic", "gold", "silver", "steel",
            "chrome", "rose-gold", "copper" ->
                androidx.compose.ui.graphics.Shadow(
                    color = Color(0xFF263238),
                    offset = Offset(2f, 3f),
                    blurRadius = 2f
                )

            "glass", "liquid", "ice", "holographic" ->
                androidx.compose.ui.graphics.Shadow(
                    color = effectPalette.last(),
                    offset = Offset(0f, 2f),
                    blurRadius = 9f
                )

            "fire" ->
                androidx.compose.ui.graphics.Shadow(
                    color = Color(0xFFFF3D00),
                    offset = Offset(0f, 3f),
                    blurRadius = 14f
                )

            "rainbow", "tropical", "retro", "comic",
            "graffiti" ->
                androidx.compose.ui.graphics.Shadow(
                    color = effectPalette.last(),
                    offset = Offset(3f, 4f),
                    blurRadius = 6f
                )

            "emboss" ->
                androidx.compose.ui.graphics.Shadow(
                    color = Color.Black,
                    offset = Offset(2f, 2f),
                    blurRadius = 1f
                )

            "hard-shadow" ->
                androidx.compose.ui.graphics.Shadow(
                    color = Color.Black,
                    offset = Offset(4f, 4f),
                    blurRadius = 0f
                )

            "soft-glow" ->
                androidx.compose.ui.graphics.Shadow(
                    color = Color(current.textColor),
                    offset = Offset.Zero,
                    blurRadius = 14f
                )

            else -> {
                if (current.glow > 0f || current.depth > 0f) {
                    androidx.compose.ui.graphics.Shadow(
                        color = if (current.glow > 0f) {
                            Color(current.textColor)
                        } else {
                            Color.Black
                        },
                        offset = Offset(
                            current.depth,
                            current.depth
                        ),
                        blurRadius = (
                            current.glow * 12f +
                                current.depth * 0.5f
                        )
                    )
                } else {
                    null
                }
            }
        }
    }

    
MaterialText(
    text = transformFancyUnicodeText(
        text,
        design?.unicodeStyleId ?: 0
    ),
    modifier = modifier,
    color = if (
        gradientBrush != null || textureBrush != null
    ) {
        Color.Unspecified
    } else {
        visibleTextColor
    },
    fontSize = (design?.fontSize ?: defaultSize)
        .coerceIn(8f, 120f).sp,
    fontWeight = design?.let {
        FontWeight(it.fontWeight.coerceIn(100, 900))
    } ?: defaultWeight,
    fontFamily = studioFontFamily(
        design?.fontFamily ?: "sans"
    ),
    fontStyle = if (design?.italic == true) {
        FontStyle.Italic
    } else {
        FontStyle.Normal
    },
    letterSpacing = design?.letterSpacing?.sp ?: 0.sp,
    textAlign = textAlign,
    textDecoration = textDecoration,
    maxLines = maxLines,
    minLines = minLines,
    softWrap = softWrap,
    overflow = overflow,
    onTextLayout = onTextLayout,
    style = baseStyle.merge(
        androidx.compose.ui.text.TextStyle(
            brush = textureBrush ?: gradientBrush,
            lineHeight = design?.lineHeight?.let {
                (design.fontSize * it).sp
            } ?: androidx.compose.ui.unit.TextUnit.Unspecified,
            shadow = textShadow
        )
    )
)
}
@Composable
private fun HomePage(
    design: ScreenDesign,
    balanceDesign: ScreenDesign,
    incomeDesign: ScreenDesign,
    expenseDesign: ScreenDesign,
    homeTitleDesign: ScreenDesign,
    mainButtonsDesign: ScreenDesign,
    incomeActionButtonDesign: ScreenDesign,
    expenseActionButtonDesign: ScreenDesign,
    recentCardDesign: ScreenDesign,
    income: Double,
    expense: Double,
    balance: Double,
    records: List<PieceRecord>,
    textDesign: TextDesign?,
    onIncome: () -> Unit,
onExpense: () -> Unit,
onDesignTargetLongPress: (String) -> Unit,
longPressSeconds: Float
) {

AppTextScope(textDesign) {
    LazyColumn(
    modifier = Modifier
        .fillMaxSize()
        .hisaabLongPress(
            longPressSeconds,
            "home",
            onDesignTargetLongPress
        ),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(13.dp)
) {
        item {
            GlassCard(
modifier = Modifier.hisaabLongPress(
    longPressSeconds,
    "balance_card",
    onDesignTargetLongPress
),
                design = balanceDesign
            ) {
                StudioText(
    text = "कुल बैलेंस",
    design = textDesign,
    defaultColor = Color(balanceDesign.bodyTextColor)
)
                StudioText(
    text = "₹ ${money(balance)}",
    design = textDesign,
    defaultColor = Color(balanceDesign.titleTextColor),
    defaultSize = 32f,
    defaultWeight = FontWeight.Bold
)
                Text(
                    if (balance >= 0) "आपका बचा हुआ पैसा"
                    else "खर्च कमाई से अधिक है",
                    color = Color(balanceDesign.subtitleTextColor)
                )
            }
        }

                item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                GlassCard(
                    modifier = Modifier
    .weight(1f)
    .hisaabLongPress(
        longPressSeconds,
        "income_card",
        onDesignTargetLongPress
    ),
                    design = incomeDesign
                ) {
                    StudioText(
    text = "कुल कमाई",
    design = textDesign,
    defaultColor = Color(incomeDesign.bodyTextColor)
)
StudioText(
    text = "₹${money(income)}",
    design = textDesign,
    defaultColor = Color(incomeDesign.titleTextColor),
    defaultWeight = FontWeight.Bold
 )
 }

                GlassCard(
                    modifier = Modifier
                        .weight(1f)
                        .hisaabLongPress(
    longPressSeconds,
    "expense_card",
    onDesignTargetLongPress
),
                    design = expenseDesign
                ) {
                    StudioText(
    text = "कुल खर्च",
    design = textDesign,
    defaultColor = Color(expenseDesign.bodyTextColor)
)
                    StudioText(
    text = "₹${money(expense)}",
    design = textDesign,
    defaultColor = Color(expenseDesign.titleTextColor),
    defaultWeight = FontWeight.Bold
)
                }
            }
        }
                        item {
    GlassCard(
        modifier = Modifier.hisaabLongPress(
            longPressSeconds,
            "main_buttons",
            onDesignTargetLongPress
        ),
        design = mainButtonsDesign
    ) {
                Button(
            onClick = onIncome,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = if (mainButtonsDesign.gradientEnabled)
                    Color.Unspecified
                else Color(mainButtonsDesign.bodyTextColor)
            )
        ) {
            Icon(Icons.Default.Add, null)
            Text("कमाई जोड़ें")
        }

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = onExpense,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = if (mainButtonsDesign.gradientEnabled)
                    Color.Unspecified
                else Color(mainButtonsDesign.bodyTextColor)
            )
        ) {
            Text("खर्च जोड़ें")
        }
    }
}

item {
    GlassCard(design = homeTitleDesign) {
        StudioText(
            text = "हाल की पीस एंट्री",
            design = textDesign,
            defaultColor = Color(homeTitleDesign.titleTextColor),
            defaultSize = 18f,
            defaultWeight = FontWeight.Bold
        )
    }
}

                items(records.takeLast(5).reversed()) { record ->
            GlassCard(design = recentCardDesign) {
                Text(
                    record.name,
                    color = if (recentCardDesign.gradientEnabled) Color.Unspecified else Color(recentCardDesign.titleTextColor),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "${record.quantity} पीस × ₹${money(record.rate)}",
                    color = if (recentCardDesign.gradientEnabled) Color.Unspecified else Color(recentCardDesign.bodyTextColor)
                )
                Text(
                    "₹${money(record.total)}",
                    color = if (recentCardDesign.gradientEnabled) Color.Unspecified else Color(recentCardDesign.subtitleTextColor)
                )
                Text(
                    record.time,
                    color = if (recentCardDesign.gradientEnabled) Color.Unspecified else Color(recentCardDesign.bodyTextColor),
                    fontSize = 11.sp
                )
            }
        }
    }
}
}

@Composable
private fun PieceBoxFrame(
    key: String,
    layout: PieceBoxLayout,
    onLayoutChange: (String, PieceBoxLayout) -> Unit,
    content: @Composable (Modifier) -> Unit
) {
    val localDensity = androidx.compose.ui.platform.LocalDensity.current
    val density = localDensity.density
    val latestLayout by rememberUpdatedState(layout)
    val latestChange by rememberUpdatedState(onLayoutChange)

    BoxWithConstraints(
        modifier = Modifier.fillMaxWidth()
    ) {
        val availableWidth = maxWidth.value

        val defaultWidth = (availableWidth * 0.92f)
            .coerceAtLeast(28f)

        val currentWidth = (
            if (layout.width > 0f) layout.width
            else defaultWidth
        ).coerceIn(
            28f,
            availableWidth.coerceAtLeast(28f)
        )

        val currentHeight = if (layout.height > 0f) {
            layout.height.coerceAtLeast(28f)
        } else {
            180f
        }

        val widthScale = currentWidth / defaultWidth
        val heightScale = currentHeight / 180f

        // पहले बॉक्स छोटा होगा, सामग्री 72% तक सामान्य रहेगी।
        // इसके बाद बॉक्स और सामग्री साथ-साथ छोटी होंगी।
                val layoutScale = minOf(
            widthScale,
            heightScale
        ).coerceIn(0.12f, 1.5f)

                val contentScale = minOf(
            1f,
            layoutScale / 0.45f
        ).coerceIn(0.12f, 1f)
                
        val frameModifier = Modifier
            .offset {
                IntOffset(
                    (layout.x * density).roundToInt(),
                    (layout.y * density).roundToInt()
                )
            }
            .width(currentWidth.dp)
            .then(
                if (layout.height > 0f) {
                    Modifier.height(currentHeight.dp)
                } else {
                    Modifier.wrapContentHeight()
                }
            )

        Box(frameModifier) {

            val cardModifier = if (layout.height > 0f) {
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            } else {
                Modifier.fillMaxWidth()
            }

            CompositionLocalProvider(
                androidx.compose.ui.platform.LocalDensity provides
                    androidx.compose.ui.unit.Density(
                       density = density * layoutScale,
                        fontScale = localDensity.fontScale * (contentScale / layoutScale)
                    )
            ) {
                content(cardModifier)
            }

            // MOVE CONTROL
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(22.dp)
                    .pointerInput(key) {
                        detectDragGestures { change, amount ->
                            change.consume()

                            val old = latestLayout

                            val width = if (old.width > 0f) {
                                old.width
                            } else {
                                defaultWidth
                            }

                            val newX = (
                                old.x + amount.x / density
                            ).coerceIn(
                                0f,
                                (availableWidth - width).coerceAtLeast(0f)
                            )

                            val newY = (
                                old.y + amount.y / density
                            ).coerceAtLeast(0f)

                            latestChange(
                                key,
                                old.copy(
                                    x = newX,
                                    y = newY
                                )
                            )
                        }
                    }
            )

            // RESIZE CONTROL
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(22.dp)
                    .pointerInput(key) {
                        detectDragGestures { change, amount ->
                            change.consume()

                            val old = latestLayout

                            val oldWidth = if (old.width > 0f) {
                                old.width
                            } else {
                                defaultWidth
                            }

                            val oldHeight = if (old.height > 0f) {
                                old.height
                            } else {
                                180f
                            }

                            val newWidth = (
                                oldWidth + amount.x / density
                            ).coerceIn(
                                28f,
                                availableWidth.coerceAtLeast(28f)
                            )

                            val newHeight = (
                                oldHeight + amount.y / density
                            ).coerceAtLeast(28f)

                            val newX = old.x.coerceIn(
                                0f,
                                (availableWidth - newWidth).coerceAtLeast(0f)
                            )

                            latestChange(
                                key,
                                old.copy(
                                    x = newX,
                                    width = newWidth,
                                    height = newHeight
                                )
                            )
                        }
                    }
            )
        }
    }
}


@Composable
private fun PiecePage(
    design: ScreenDesign,
    entryCardDesign: ScreenDesign,
    rateCardDesign: ScreenDesign,
    titleDesign: ScreenDesign,
    rates: List<PieceRate>,
    savedPiecesTitleDesign: ScreenDesign,
    records: List<PieceRecord>,
    selectedPiece: String,
    onSelect: (String) -> Unit,
    quantity: String,
    onQuantity: (String) -> Unit,
    selectedRate: Double,
    pieceTotal: Double,
        onSave: () -> Unit,
    onDeleteRate: (String) -> Unit,
        longPressSeconds: Float,
    onDesignTargetLongPress: (String) -> Unit,
    boxLayouts: Map<String, PieceBoxLayout>,
    onBoxLayoutChange: (String, PieceBoxLayout) -> Unit,
    textDesign: TextDesign?
) {
    
AppTextScope(textDesign) {
    LazyColumn(
                Modifier
            .fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
                                    PieceBoxFrame(
    key = "pieces_title",
    layout = boxLayouts["pieces_title"] ?: PieceBoxLayout(),
    onLayoutChange = onBoxLayoutChange
) { boxModifier ->
    GlassCard(
        modifier = boxModifier.hisaabLongPress(
            longPressSeconds,
            "pieces_title",
            onDesignTargetLongPress
        ),
        design = titleDesign
    ) {
                Text(
    "पीस का हिसाब",
    color = if (titleDesign.gradientEnabled) Color.Unspecified else Color(titleDesign.titleTextColor),
    fontSize = 21.sp,
    fontWeight = FontWeight.Bold
)
            }
            } // PIECE_TITLE_FRAME_END

                        PieceBoxFrame(
    key = "pieces_entry_card",
    layout = boxLayouts["pieces_entry_card"] ?: PieceBoxLayout(),
    onLayoutChange = onBoxLayoutChange
) { boxModifier ->
    GlassCard(
        modifier = boxModifier.hisaabLongPress(
            longPressSeconds,
            "pieces_entry_card",
            onDesignTargetLongPress
        ),
        design = entryCardDesign
    ) {

                Text(
    "सेव किए हुए पीस का नाम चुनें",
    color = if (entryCardDesign.gradientEnabled) Color.Unspecified else Color(entryCardDesign.subtitleTextColor)
)

                Spacer(Modifier.height(12.dp))

                if (rates.isEmpty()) {
                    Text(
                        "पहले सेटिंग में पीस का नाम और रेट सेव करें।",
                        color = red
                    )
                } else {
                    rates.forEach { rate ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = selectedPiece == rate.name,
                                onClick = {
                                    onSelect(rate.name)
                                }
                            )

                            Column(Modifier.weight(1f)) {
                                Text(
    rate.name,
    color = if (entryCardDesign.gradientEnabled) Color.Unspecified else Color(entryCardDesign.titleTextColor)
)
Text(
    "रेट ₹${money(rate.rate)}",
    color = if (entryCardDesign.gradientEnabled) Color.Unspecified else Color(entryCardDesign.bodyTextColor),
    fontSize = 12.sp
)
                            }
                        }
                    }
                }

                OutlinedTextField(
                    value = quantity,
                    onValueChange = onQuantity,
                    label = {
    Text(
        "कितने पीस बनाए?",
        color = if (entryCardDesign.gradientEnabled) Color.Unspecified else Color(entryCardDesign.subtitleTextColor)
    )
},
textStyle = LocalTextStyle.current.copy(
    color = if (entryCardDesign.gradientEnabled) Color.Unspecified else Color(entryCardDesign.bodyTextColor)
),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(12.dp))

                Text(
    "रेट: ₹${money(selectedRate)}",
    color = if (entryCardDesign.gradientEnabled) Color.Unspecified else Color(entryCardDesign.bodyTextColor)
)

                Text(
    "कुल कमाई: ₹${money(pieceTotal)}",
    color = if (entryCardDesign.gradientEnabled) Color.Unspecified else Color(entryCardDesign.titleTextColor),
    fontSize = 25.sp,
    fontWeight = FontWeight.Bold
)
                Spacer(Modifier.height(10.dp))

                Button(
    onClick = onSave,
    modifier = Modifier.fillMaxWidth(),
    colors = ButtonDefaults.buttonColors(
        containerColor = Color(entryCardDesign.optionCardColor),
        contentColor = if (entryCardDesign.gradientEnabled) Color.Unspecified else Color(entryCardDesign.optionTextColor)
    ),
    enabled = selectedPiece.isNotBlank() &&
        quantity.toIntOrNull()?.let { it > 0 } == true &&
        selectedRate > 0
) {
                    Text(
    "पीस का हिसाब सेव करें",
    color = if (entryCardDesign.gradientEnabled) Color.Unspecified else Color(entryCardDesign.optionTextColor)
)
                }
            }
          } // PIECE_ENTRY_FRAME_END
        }

item {
    PieceBoxFrame(
        key = "pieces_saved_title",
        layout = boxLayouts["pieces_saved_title"] ?: PieceBoxLayout(),
        onLayoutChange = onBoxLayoutChange
    ) { boxModifier ->
        GlassCard(
            modifier = boxModifier.hisaabLongPress(
                longPressSeconds,
                "pieces_saved_title",
                onDesignTargetLongPress
            ),
            design = savedPiecesTitleDesign
        ) {
            Text(
                "सेव किए हुए पीस",
                color = if (savedPiecesTitleDesign.gradientEnabled) Color.Unspecified else Color(savedPiecesTitleDesign.titleTextColor),
                fontWeight = FontWeight.Bold
            )
        }
    }
}
        items(rates) { rate ->
                        GlassCard(
                modifier = Modifier.hisaabLongPress(
                    longPressSeconds,
                    "pieces_rate_card",
                    onDesignTargetLongPress
                ),
                design = rateCardDesign
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
        
   Text(
    rate.name,
    color = if (rateCardDesign.gradientEnabled) Color.Unspecified else Color(rateCardDesign.titleTextColor)
)
Text(
    "₹${money(rate.rate)} प्रति पीस",
   color = if (rateCardDesign.gradientEnabled) Color.Unspecified else Color(rateCardDesign.bodyTextColor)
)
                    }

                    TextButton(
                        onClick = {
                            onDeleteRate(rate.name)
                        }
                    ) {
                        Text("हटाएँ", color = red)
                    }
                }
            }
        }
    }
}
}


@Composable
private fun HistoryPage(
    design: ScreenDesign,
    historyTitleDesign: ScreenDesign,
    pieceCardStyle: HistoryCardStyle,
    entryCardStyle: HistoryCardStyle,
        pieceDesign: ScreenDesign,
    entryDesign: ScreenDesign,
            records: List<PieceRecord>,
    entries: List<Entry>,
    onPieceStyleChange: (HistoryCardStyle) -> Unit,
    onEntryStyleChange: (HistoryCardStyle) -> Unit,
    onDeleteRecord: (Int) -> Unit,
onUpdateRecord: (Int, PieceRecord) -> Unit,
onDeleteEntry: (Int) -> Unit,
    onClearAll: () -> Unit,
    textDesign: TextDesign?
) {
    var deleteRecordIndex by remember { mutableStateOf<Int?>(null) }
    var deleteEntryIndex by remember { mutableStateOf<Int?>(null) }
    var showClearConfirm by remember { mutableStateOf(false) }
    var zoomPhotoPath by remember { mutableStateOf<String?>(null) }
    var editingHistoryStyle by remember { mutableStateOf<String?>(null) }
    var editingRateIndex by remember { mutableStateOf<Int?>(null) }
var editingRateText by remember { mutableStateOf("") }
    val defaultHistoryDesign = ScreenDesign()
val piecePrimaryText =
    if (pieceDesign.gradientEnabled) Color.Unspecified
    else if (pieceDesign.titleTextColor != defaultHistoryDesign.titleTextColor)
        Color(pieceDesign.titleTextColor)
    else Color(pieceCardStyle.textColor)

    val pieceSecondaryText =
    if (pieceDesign.gradientEnabled) Color.Unspecified
    else if (pieceDesign.subtitleTextColor != defaultHistoryDesign.subtitleTextColor)
        Color(pieceDesign.subtitleTextColor)
    else Color(pieceCardStyle.secondaryTextColor)

    val entryPrimaryText =
    if (entryDesign.gradientEnabled) Color.Unspecified
    else if (entryDesign.titleTextColor != defaultHistoryDesign.titleTextColor)
        Color(entryDesign.titleTextColor)
    else Color(entryCardStyle.textColor)

    val entrySecondaryText =
    if (entryDesign.gradientEnabled) Color.Unspecified
    else if (entryDesign.subtitleTextColor != defaultHistoryDesign.subtitleTextColor)
        Color(entryDesign.subtitleTextColor)
    else Color(entryCardStyle.secondaryTextColor)

    val pieceAccentText =
    if (pieceDesign.gradientEnabled) Color.Unspecified
    else if (pieceDesign.bodyTextColor != defaultHistoryDesign.bodyTextColor)
        Color(pieceDesign.bodyTextColor)
    else Color(pieceCardStyle.accentColor)

    val entryAccentText =
    if (entryDesign.gradientEnabled) Color.Unspecified
    else if (entryDesign.bodyTextColor != defaultHistoryDesign.bodyTextColor)
        Color(entryDesign.bodyTextColor)
    else Color(entryCardStyle.accentColor)
        
    BackHandler(enabled = zoomPhotoPath != null) {
        zoomPhotoPath = null
    }
val historyListState = rememberLazyListState()
AppTextScope(textDesign) {
    LazyColumn(
       state = historyListState,
        
modifier = Modifier
    .fillMaxSize()
    .navigationBarsPadding(),
        contentPadding = PaddingValues(
            start = 16.dp,
            top = 16.dp,
            end = 16.dp,
            bottom = 110.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
                        item {
            GlassCard(design = historyTitleDesign) {
                Text(
                    "पूरी हिस्ट्री",
                    color = if (historyTitleDesign.gradientEnabled) Color.Unspecified else Color(historyTitleDesign.titleTextColor),
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = { showClearConfirm = true },
                enabled = records.isNotEmpty() || entries.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF9A4355)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("पूरी हिस्ट्री साफ करें")
            }
                        }

        itemsIndexed(
            records.indices.reversed().toList(),
            key = { _, index ->
                "piece_${records[index].time}_${records[index].name}_$index"
            }
        ) { _, index ->
            val record = records[index]

val historyPhoto by produceState<androidx.compose.ui.graphics.ImageBitmap?>(
    initialValue = null,
    key1 = record.photoPath
) {
    value = if (record.photoPath.isNotBlank()) {
        withContext(Dispatchers.IO) {
            BitmapFactory.decodeFile(
                record.photoPath
            )?.asImageBitmap()
        }
    } else {
        null
    }
}

            HistoryStyledCard(
    style = pieceCardStyle,
    screenDesign = pieceDesign
) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            Modifier.weight(1f)
                        ) {
                            Text(
                                record.name,
                                color = piecePrimaryText,

                                fontWeight = FontWeight.Bold,
                                fontSize = pieceCardStyle.fontSize.sp
                            )

if (record.hasRate) {
    Text(
        "${record.quantity} पीस × ₹${money(record.rate)}",
        color = pieceSecondaryText
    )

    Text(
        "कुल ₹${money(record.total)}",
        color = pieceAccentText,
        fontSize = 19.sp
    )
} else {
    Text(
        "${record.quantity} पीस • रेट बाकी",
        color = pieceSecondaryText
    )
}
                            Text(
                                record.time,
                           color = pieceSecondaryText,
                            fontSize = 11.sp
                            )
                        }

                                               TextButton(
                            onClick = {
                                editingHistoryStyle = "piece"
                            }
                        ) {
                            Text("⚙ डिजाइन", color = Color.Cyan)
                                               }
 TextButton(
    onClick = {
        editingRateIndex = index
        editingRateText =
            if (record.hasRate) record.rate.toString() else ""
    }
) {
    Text(
        if (record.hasRate) "रेट बदलें" else "रेट जोड़ें",
        color = Color(0xFF65E6D2)
    )
                                               }
                        TextButton(
                            onClick = {
                                deleteRecordIndex = index
                            }
                        ) {
                            Text("🗑 हटाएँ", color = red)
                        }
                    }

                    historyPhoto?.let { photo ->
                        Spacer(Modifier.height(10.dp))

                        Image(
                            bitmap = photo,
                            contentDescription = "फोटो बड़ी करके देखें",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .clickable {
                                    zoomPhotoPath = record.photoPath
                                },
                            contentScale = ContentScale.Crop
                        )

                        Text(
                            "फोटो बड़ी देखने के लिए टच करें",
                            color = pieceSecondaryText,
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }

        itemsIndexed(
            entries.indices.reversed().toList(),
            key = { _, index ->
                "entry_${entries[index].time}_${entries[index].title}_$index"
            }
        ) { _, index ->
            val entry = entries[index]

            HistoryStyledCard(
    style = entryCardStyle,
    screenDesign = entryDesign
) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        Modifier.weight(1f)
                    ) {
                        Text(
                            entry.title,
                            color = entryPrimaryText,
                            fontSize = entryCardStyle.fontSize.sp
                        )

                        Text(
                            (if (entry.income) "+ " else "- ") +
                                "₹${money(entry.amount)}",
                            color = entryAccentText
                        )

                        Text(
                            entry.time,
                          color = entrySecondaryText,
                           fontSize = 11.sp
                        )
                    }

                                       TextButton(
                        onClick = {
                            editingHistoryStyle = "entry"
                        }
                    ) {
                        Text("⚙ डिजाइन", color = Color.Cyan)
                                       }
                    TextButton(
                        onClick = {
                            deleteEntryIndex = index
                        }
                    ) {
                        Text("🗑 हटाएँ", color = red)
                    }
                }
            }
        }

        item {
            Spacer(Modifier.height(24.dp))
            Text(
                "— हिस्ट्री समाप्त —",
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth(),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

    if (zoomPhotoPath != null) {
        val zoomBitmap = remember(zoomPhotoPath) {
            zoomPhotoPath?.let {
                BitmapFactory.decodeFile(it)?.asImageBitmap()
            }
        }

        if (zoomBitmap != null) {
            Dialog(
                onDismissRequest = {
                    zoomPhotoPath = null
                },
                properties = DialogProperties(
                    usePlatformDefaultWidth = false
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.97f)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        bitmap = zoomBitmap,
                        contentDescription = "बड़ी फोटो",
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.85f)
                            .padding(8.dp),
                        contentScale = ContentScale.Fit
                    )

                    TextButton(
                        onClick = {
                            zoomPhotoPath = null
                        },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp)
                    ) {
                        Text(
                            "✕",
                            color = Color.White,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Text(
                        "बंद करने के लिए ✕ या मोबाइल का Back दबाएँ",
                        color = Color.White,
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 24.dp),
                        fontSize = 12.sp
                    )
                }
            }
        }
    }

        if (editingHistoryStyle != null) {
        val isPiece = editingHistoryStyle == "piece"
        val currentStyle = if (isPiece) pieceCardStyle else entryCardStyle

        var bgHex by remember(editingHistoryStyle) {
            mutableStateOf("#%08X".format(currentStyle.backgroundColor))
        }
        var textHex by remember(editingHistoryStyle) {
            mutableStateOf("#%08X".format(currentStyle.textColor))
        }
        var secondaryHex by remember(editingHistoryStyle) {
            mutableStateOf("#%08X".format(currentStyle.secondaryTextColor))
        }
        var accentHex by remember(editingHistoryStyle) {
            mutableStateOf("#%08X".format(currentStyle.accentColor))
        }
        var gradientHex1 by remember(editingHistoryStyle) {
    mutableStateOf("#%08X".format(currentStyle.gradientColors.getOrElse(0) { 0xFF263B59L }))
}
var gradientHex2 by remember(editingHistoryStyle) {
    mutableStateOf("#%08X".format(currentStyle.gradientColors.getOrElse(1) { 0xFF315A80L }))
}
var gradientHex3 by remember(editingHistoryStyle) {
    mutableStateOf("#%08X".format(currentStyle.gradientColors.getOrElse(2) { 0xFF4169A1L }))
}
var gradientHex4 by remember(editingHistoryStyle) {
    mutableStateOf("#%08X".format(currentStyle.gradientColors.getOrElse(3) { 0xFF6756A5L }))
}
var gradientHex5 by remember(editingHistoryStyle) {
    mutableStateOf("#%08X".format(currentStyle.gradientColors.getOrElse(4) { 0xFF65E6D2L }))
}
var gradientAngle by remember(editingHistoryStyle) {
    mutableFloatStateOf(currentStyle.gradientAngle)
}
var activeGradientPicker by remember(editingHistoryStyle) {
    mutableStateOf(-1)
}

var pickerHue by remember {
    mutableFloatStateOf(210f)
}

var pickerSaturation by remember {
    mutableFloatStateOf(0.8f)
}

var pickerBrightness by remember {
    mutableFloatStateOf(0.9f)
}
        var cardWidth by remember(editingHistoryStyle) {
    mutableFloatStateOf(currentStyle.widthPercent)
}

var cardHeight by remember(editingHistoryStyle) {
    mutableFloatStateOf(
        currentStyle.heightDp.coerceIn(20f, 300f)
    )
}
var cardVerticalPadding by remember(editingHistoryStyle) {
    mutableFloatStateOf(currentStyle.verticalPadding.coerceIn(0f, 20f))
}
var colorError by remember(editingHistoryStyle) {
    mutableStateOf("")
}

        AlertDialog(
            onDismissRequest = { editingHistoryStyle = null },
            title = { Text("हिस्ट्री कार्ड डिजाइन") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("बैकग्राउंड रंग")
                    OutlinedTextField(
                        value = bgHex,
                        onValueChange = { bgHex = it },
                        label = { Text("HEX रंग") },
                        singleLine = true
                    )
                    Text("मुख्य टेक्स्ट रंग")
                    OutlinedTextField(
                        value = textHex,
                        onValueChange = { textHex = it },
                        label = { Text("HEX रंग") },
                        singleLine = true
                    )
                    Text("छोटे टेक्स्ट का रंग")
OutlinedTextField(
    value = secondaryHex,
    onValueChange = { secondaryHex = it },
    label = { Text("HEX रंग") },
    singleLine = true
)

Text("एक्सेंट रंग")
OutlinedTextField(
    value = accentHex,
    onValueChange = { accentHex = it },
    label = { Text("HEX रंग") },
    singleLine = true
)

Text("उदाहरण: #FF3366CC")

Text("पाँच रंगों का मिक्स ग्रेडिएंट")

Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(6.dp)
) {
    repeat(5) { index ->
        val color = when (index) {
            0 -> gradientHex1
            1 -> gradientHex2
            2 -> gradientHex3
            3 -> gradientHex4
            else -> gradientHex5
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .height(56.dp)
                .background(
                    runCatching {
                        Color(color.removePrefix("#").toLong(16) or
                            if (color.removePrefix("#").length == 6)
                                0xFF000000L else 0L)
                    }.getOrDefault(Color.DarkGray),
                    RoundedCornerShape(16.dp)
                )
                .border(
                    2.dp,
                    if (activeGradientPicker == index)
                        Color.White else Color.Gray,
                    RoundedCornerShape(16.dp)
                )
                .clickable {
    val selectedHex = when (index) {
        0 -> gradientHex1
        1 -> gradientHex2
        2 -> gradientHex3
        3 -> gradientHex4
        else -> gradientHex5
    }

    val parsedColor = runCatching {
        android.graphics.Color.parseColor(selectedHex)
    }.getOrDefault(android.graphics.Color.DKGRAY)

    val hsv = FloatArray(3)
    android.graphics.Color.colorToHSV(parsedColor, hsv)

    pickerHue = hsv[0]
    pickerSaturation = hsv[1]
    pickerBrightness = hsv[2]

    activeGradientPicker = index
},
            contentAlignment = Alignment.Center
        ) {
            Text(
    text = if (activeGradientPicker == index) "✓" else "${index + 1}",
    color = Color.White,
    fontSize = 20.sp,
    fontWeight = FontWeight.Bold
)
        }
    }
}

OutlinedTextField(
    value = gradientHex1,
    onValueChange = { gradientHex1 = it },
    label = { Text("रंग 1 HEX") },
    singleLine = true
)
OutlinedTextField(
    value = gradientHex2,
    onValueChange = { gradientHex2 = it },
    label = { Text("रंग 2 HEX") },
    singleLine = true
)
OutlinedTextField(
    value = gradientHex3,
    onValueChange = { gradientHex3 = it },
    label = { Text("रंग 3 HEX") },
    singleLine = true
)
OutlinedTextField(
    value = gradientHex4,
    onValueChange = { gradientHex4 = it },
    label = { Text("रंग 4 HEX") },
    singleLine = true
)
OutlinedTextField(
    value = gradientHex5,
    onValueChange = { gradientHex5 = it },
    label = { Text("रंग 5 HEX") },
    singleLine = true
)

Text("ग्रेडिएंट का कोण: ${gradientAngle.toInt()}°")
Slider(
    value = gradientAngle,
    onValueChange = { gradientAngle = it },
    valueRange = 0f..360f
)
Text(
    "LIVE CARD PREVIEW",
    color = Color(0xFF65E6D2),
    fontWeight = FontWeight.Bold
)

val previewTextColor = runCatching {
    Color(android.graphics.Color.parseColor(textHex))
}.getOrDefault(Color.White)

val previewSecondaryColor = runCatching {
    Color(android.graphics.Color.parseColor(secondaryHex))
}.getOrDefault(Color.LightGray)

val previewAccentColor = runCatching {
    Color(android.graphics.Color.parseColor(accentHex))
}.getOrDefault(Color.Yellow)

Box(
    modifier = Modifier
        .fillMaxWidth(cardWidth.coerceIn(20f, 100f) / 100f)
        .height(cardHeight.coerceIn(90f, 220f).dp)
        .drawWithCache {
            val colors = listOf(
                gradientHex1,
                gradientHex2,
                gradientHex3,
                gradientHex4,
                gradientHex5
            ).map {
                val hex = it.trim().removePrefix("#")
                val value = runCatching {
                    if (hex.length == 6) {
                        0xFF000000L or hex.toLong(16)
                    } else {
                        hex.toLong(16)
                    }
                }.getOrDefault(0xFF263B59L)

                Color(value)
            }

            val angle = Math.toRadians(gradientAngle.toDouble())
            val cx = size.width / 2f
            val cy = size.height / 2f
            val dx = kotlin.math.cos(angle).toFloat() * size.width / 2f
            val dy = kotlin.math.sin(angle).toFloat() * size.height / 2f

            val brush = Brush.linearGradient(
                colors = colors,
                start = Offset(cx - dx, cy - dy),
                end = Offset(cx + dx, cy + dy)
            )

            onDrawBehind {
                drawRoundRect(
                    brush = brush,
                    cornerRadius = CornerRadius(18.dp.toPx())
                )
            }
        }
        .padding(12.dp)
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Text(
            "नमूना हिस्ट्री कार्ड",
            color = previewTextColor,
            fontWeight = FontWeight.Bold,
            fontSize = 17.sp
        )

        Text(
            "12 पीस × ₹50",
            color = previewSecondaryColor
        )

        Text(
            "कुल रकम ₹600",
            color = previewAccentColor,
            fontWeight = FontWeight.Bold,
            fontSize = 19.sp
        )

        Text(
            "23-11-2026  •  नमूना रिकॉर्ड",
            color = previewSecondaryColor,
            fontSize = 11.sp
        )
    }
}        

Spacer(
    modifier = Modifier
        .fillMaxWidth()
        .height(1.dp)
        .background(Color.Gray)
)

Text("कार्ड की चौड़ाई: ${cardWidth.toInt()}%")
Slider(
    value = cardWidth,
    onValueChange = { cardWidth = it },
    valueRange = 10f..100f
)

Text("कार्ड की ऊँचाई: ${cardHeight.toInt()} px")
Slider(
    value = cardHeight,
    onValueChange = { cardHeight = it },
    valueRange = 20f..300f
)
Text("ऊपर-नीचे खाली जगह: ${cardVerticalPadding.toInt()} px")
Slider(
    value = cardVerticalPadding,
    onValueChange = { cardVerticalPadding = it },
    valueRange = 0f..20f
)
if (colorError.isNotEmpty()) {
    Text(
        text = colorError,
        color = Color(0xFFFF6B6B)
    )
}
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    try {
                        fun readColor(value: String): Long {
    var hex = value.trim().removePrefix("#")

    if (hex.length == 6) {
        hex = "FF$hex"
    }

    require(hex.length == 8 && hex.all {
        it in "0123456789ABCDEFabcdef"
    })

    return hex.toLong(16)
}

val updated = currentStyle.copy(
    backgroundColor = readColor(bgHex),
    textColor = readColor(textHex),
    accentColor = readColor(accentHex),
    secondaryTextColor = readColor(secondaryHex),
    widthPercent = cardWidth,
    heightDp = cardHeight,
    verticalPadding = cardVerticalPadding,
    gradientColors = listOf(
        readColor(gradientHex1),
        readColor(gradientHex2),
        readColor(gradientHex3),
        readColor(gradientHex4),
        readColor(gradientHex5)
    ),
    gradientAngle = gradientAngle
)

                        if (isPiece) {
                            onPieceStyleChange(updated)
                        } else {
                            onEntryStyleChange(updated)
                        }
                        editingHistoryStyle = null
                    } catch (_: Exception) {
    colorError = "HEX रंग सही नहीं है। उदाहरण: #FF3366CC"
}
                }) {
                    Text("सेव करें")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    editingHistoryStyle = null
                }) {
                    Text("रद्द करें")
                }
            }
        )
        if (activeGradientPicker >= 0) {
    AlertDialog(
        onDismissRequest = {
            activeGradientPicker = -1
        },
        title = {
            Text("रंग ${activeGradientPicker + 1} चुनें")
        },
        text = {
            Column {
                val selectedColor = Color(
                    android.graphics.Color.HSVToColor(
                        floatArrayOf(
                            pickerHue,
                            pickerSaturation,
                            pickerBrightness
                        )
                    )
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(65.dp)
                        .background(
                            selectedColor,
                            RoundedCornerShape(12.dp)
                        )
                )
                val presetColors = listOf(
    "#FFFF0000", "#FFFF8000", "#FFFFFF00",
    "#FF00FF00", "#FF00FFFF", "#FF0080FF",
    "#FF0000FF", "#FF8000FF", "#FFFF00FF",
    "#FFFF69B4", "#FFFFFFFF", "#FF202020"
)

Text("तैयार रंग चुनें")

presetColors.chunked(6).forEach { colorRow ->
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        colorRow.forEach { hex ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(34.dp)
                    .background(
                        Color(android.graphics.Color.parseColor(hex)),
                        RoundedCornerShape(8.dp)
                    )
                    .clickable {
                        val hsv = FloatArray(3)
                        android.graphics.Color.colorToHSV(
                            android.graphics.Color.parseColor(hex),
                            hsv
                        )
                        pickerHue = hsv[0]
                        pickerSaturation = hsv[1]
                        pickerBrightness = hsv[2]
                    }
            )
        }
    }
}

Canvas(
    modifier = Modifier
        .fillMaxWidth()
        .height(150.dp)
        .pointerInput(Unit) {
            fun updateColor(point: Offset) {
                val dx = point.x - size.width / 2f
                val dy = point.y - size.height / 2f
                val radius = minOf(size.width, size.height) / 2f

                pickerHue = (
                    kotlin.math.atan2(dy, dx) *
                        180f / kotlin.math.PI.toFloat() + 360f
                ) % 360f

                pickerSaturation = (
                    kotlin.math.sqrt(dx * dx + dy * dy) / radius
                ).coerceIn(0f, 1f)
            }

            detectTapGestures { updateColor(it) }
        }
        .pointerInput(Unit) {
            detectDragGestures { change, _ ->
                change.consume()
                val dx = change.position.x - size.width / 2f
                val dy = change.position.y - size.height / 2f
                val radius = minOf(size.width, size.height) / 2f

                pickerHue = (
                    kotlin.math.atan2(dy, dx) *
                        180f / kotlin.math.PI.toFloat() + 360f
                ) % 360f

                pickerSaturation = (
                    kotlin.math.sqrt(dx * dx + dy * dy) / radius
                ).coerceIn(0f, 1f)
            }
        }
) {
    val center = Offset(size.width / 2f, size.height / 2f)
    val radius = size.minDimension / 2f

    drawCircle(
        brush = Brush.sweepGradient(
            listOf(
                Color.Red, Color.Yellow, Color.Green,
                Color.Cyan, Color.Blue, Color.Magenta, Color.Red
            ),
            center = center
        ),
        radius = radius,
        center = center
    )

    drawCircle(
        brush = Brush.radialGradient(
            listOf(Color.White, Color.Transparent),
            center = center,
            radius = radius
        ),
        radius = radius,
        center = center
    )

    drawCircle(
        Color.Black,
        radius = 5.dp.toPx(),
        center = Offset(
            center.x + kotlin.math.cos(
                pickerHue * kotlin.math.PI.toFloat() / 180f
            ) * pickerSaturation * radius,
            center.y + kotlin.math.sin(
                pickerHue * kotlin.math.PI.toFloat() / 180f
            ) * pickerSaturation * radius
        ),
        style = Stroke(2.dp.toPx())
    )
}

                Text("चमक")
                Slider(
                    value = pickerBrightness,
                    onValueChange = { pickerBrightness = it },
                    valueRange = 0f..1f
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val picked = android.graphics.Color
                        .HSVToColor(
                            floatArrayOf(
                                pickerHue,
                                pickerSaturation,
                                pickerBrightness
                            )
                        ).toLong() and 0xFFFFFFFFL

                    val hex = "#%08X".format(picked)

                    when (activeGradientPicker) {
                        0 -> gradientHex1 = hex
                        1 -> gradientHex2 = hex
                        2 -> gradientHex3 = hex
                        3 -> gradientHex4 = hex
                        4 -> gradientHex5 = hex
                    }

                    activeGradientPicker = -1
                }
            ) {
                Text("रंग लगाएँ")
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    activeGradientPicker = -1
                }
            ) {
                Text("रद्द करें")
            }
        }
    )
        }
        }
if (editingRateIndex != null) {
    val currentIndex = editingRateIndex!!
    val currentRecord = records.getOrNull(currentIndex)

    AlertDialog(
        onDismissRequest = {
            editingRateIndex = null
        },
        title = {
            Text("पीस का रेट जोड़ें / बदलें")
        },
        text = {
            Column {
                Text(
                    currentRecord?.name ?: "",
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "पीस की संख्या: ${currentRecord?.quantity ?: 0}"
                )

                OutlinedTextField(
                    value = editingRateText,
                    onValueChange = {
                        editingRateText = it.filter { c ->
                            c.isDigit() || c == '.'
                        }
                    },
                    label = {
                        Text("प्रति पीस रेट ₹")
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    ),
                    singleLine = true
                )

                val rate = editingRateText.toDoubleOrNull()
                if (rate != null && rate > 0 && currentRecord != null) {
                    Text(
                        "कुल रकम: ₹${money(rate * currentRecord.quantity)}",
                        color = Color(0xFF65E6D2),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = (editingRateText.toDoubleOrNull() ?: 0.0) > 0,
                onClick = {
                    val rate = editingRateText.toDoubleOrNull()

                    if (rate != null && rate > 0 && currentRecord != null) {
                        onUpdateRecord(
                            currentIndex,
                            currentRecord.copy(
                                rate = rate,
                                total = rate * currentRecord.quantity,
                                hasRate = true
                            )
                        )
                    }

                    editingRateIndex = null
                }
            ) {
                Text("सेव करें")
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    editingRateIndex = null
                }
            ) {
                Text("रद्द करें")
            }
        }
    )
}
        
    if (deleteRecordIndex != null) {
        AlertDialog(
            onDismissRequest = {
                deleteRecordIndex = null
            },
            title = { Text("पीस हिस्ट्री हटाएँ?") },
            text = {
                Text("क्या आप यह पीस एंट्री डिलीट करना चाहते हैं?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        deleteRecordIndex?.let(onDeleteRecord)
                        deleteRecordIndex = null
                    }
                ) {
                    Text("हाँ, हटाएँ")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        deleteRecordIndex = null
                    }
                ) {
                    Text("नहीं")
                }
            }
        )
    }

    if (deleteEntryIndex != null) {
        AlertDialog(
            onDismissRequest = {
                deleteEntryIndex = null
            },
            title = { Text("हिस्ट्री हटाएँ?") },
            text = {
                Text("क्या आप यह कमाई/खर्च की एंट्री डिलीट करना चाहते हैं?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        deleteEntryIndex?.let(onDeleteEntry)
                        deleteEntryIndex = null
                    }
                ) {
                    Text("हाँ, हटाएँ")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        deleteEntryIndex = null
                    }
                ) {
                    Text("नहीं")
                }
            }
        )
    }

    if (showClearConfirm) {
        AlertDialog(
            onDismissRequest = {
                showClearConfirm = false
            },
            title = { Text("पूरी हिस्ट्री साफ करें?") },
            text = {
                Text(
                    "सभी पीस एंट्री, कमाई और खर्च की हिस्ट्री डिलीट हो जाएगी। क्या आप पक्का चाहते हैं?"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onClearAll()
                        showClearConfirm = false
                    }
                ) {
                    Text("हाँ, सब साफ करें")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showClearConfirm = false
                    }
                ) {
                    Text("रद्द करें")
                }
            }
        )
    }
}


@Composable
private fun SettingsPage(
    designs: Map<String, ScreenDesign>,
    onDesignChange: (String, ScreenDesign) -> Unit,
    headerDesign: ScreenDesign,
    rateCardDesign: ScreenDesign,
    pieceName: String,
    onPieceName: (String) -> Unit,
    pieceRate: String,
    onPieceRate: (String) -> Unit,
    onSaveRate: () -> Unit,
    initialDesignTarget: String = "",
    selectedBoxTargets: Set<String> = emptySet(),
    onBoxTargetsChange: (Set<String>) -> Unit = {},
    longPressSeconds: Float = 2f,
    onSaveLongPressSeconds: (Float) -> Unit = {},
    onOpenTextStudio: () -> Unit = {},
onOpenAnimationStudio: () -> Unit = {},
textDesign: TextDesign? = null,
onResetAppColors: () -> Unit = {}
) {
        var selectedDesignTarget by remember(initialDesignTarget) {
        mutableStateOf(initialDesignTarget.ifBlank { "home" })
        }
    var openSection by remember(initialDesignTarget) {
        mutableStateOf(
            if (initialDesignTarget.isBlank()) "rates"
            else "design"
        )
    }
    
var expandedBoxGroup by remember {
    mutableStateOf("")
}

BackHandler(
    enabled = expandedBoxGroup.isNotEmpty() ||
        openSection.isNotEmpty()
) {
    if (expandedBoxGroup.isNotEmpty()) {
        expandedBoxGroup = ""
    } else {
        openSection = ""
    }
}

var showLongPressPanel by remember {
    mutableStateOf(false)
}
var showColorResetConfirm by remember {
    mutableStateOf(false)
}
var draftLongPressSeconds by remember(longPressSeconds) {
    mutableFloatStateOf(longPressSeconds)
}
    var showGradientWindow by remember {
        mutableStateOf(false)
    }

        var gradientPanel by remember {
        mutableStateOf("")
    }
    
    var showGradientColorPicker by remember {
        mutableStateOf(false)
    }

    var selectedGradientColorIndex by remember {
        mutableIntStateOf(0)
    }

    var gradientColorHue by remember {
        mutableFloatStateOf(210f)
    }

    var gradientColorSaturation by remember {
        mutableFloatStateOf(0.75f)
    }

    var gradientColorBrightness by remember {
        mutableFloatStateOf(0.85f)
    }

    var gradientColorAlpha by remember {
        mutableFloatStateOf(1f)
    }
    
    val gradientWindowDesign =
        designs["gradient_window"] ?: ScreenDesign()
        
    val gradientWindowColors =
    gradientWindowDesign.colors
        .take(20)
        .ifEmpty { listOf(0xFF4D8CA6L) }
        .map { Color(it) }

    val gradientWindowPositions =
        gradientWindowColors.indices.map { index ->
            gradientWindowDesign.colorPositions.getOrElse(index) {
                index.toFloat() /
                    (gradientWindowColors.size - 1).coerceAtLeast(1)
            }
        }
        val settingsMenuColor = Color((designs["settings_menu"] ?: ScreenDesign()).colors.firstOrNull() ?: 0xFFE5F5F1L)
      val settingsRatesMenuColor = Color((designs["settings_rates_menu"] ?: ScreenDesign()).colors.firstOrNull() ?: 0xFFE5F5F1L)
    val settingsDesignMenuColor = Color((designs["settings_design_menu"] ?: ScreenDesign()).colors.firstOrNull() ?: 0xFFF0EAFEL)
    val settingsGradientMenuColor = Color((designs["settings_gradient_menu"] ?: ScreenDesign()).colors.firstOrNull() ?: 0xFFE8EEFFL)
  
AppTextScope(textDesign) {
    LazyColumn(
        Modifier
    .fillMaxSize()
    .designBackground(
        designs["settings"] ?: ScreenDesign()
    ),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            GlassCard(design = headerDesign) {
                Text(
                    "सेटिंग",
                    color = if (headerDesign.gradientEnabled) Color.Unspecified else Color(headerDesign.titleTextColor),
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "हर सुविधा अलग पैनल में खोलें।",
                    color = if (headerDesign.gradientEnabled) Color.Unspecified else Color(headerDesign.subtitleTextColor)
                )
            }
        }
        item {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        design = designs["settings_gradient_menu"] ?: ScreenDesign()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                "🎨 पूरे ऐप के रंग Reset",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Text(
                "सभी पेज, बॉक्स, टेक्स्ट, घड़ी और History के रंग डिफ़ॉल्ट करें।",
                color = Color.White
            )

            Button(
                onClick = {
                    showColorResetConfirm = true
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("पूरे ऐप के रंग Reset करें")
            }
        }
    }

    if (showColorResetConfirm) {
        AlertDialog(
            onDismissRequest = {
                showColorResetConfirm = false
            },
            title = {
                Text("सभी रंग Reset करें?")
            },
            text = {
                Text(
                    "सभी custom रंग और gradients डिफ़ॉल्ट होंगे। " +
                        "आपका हिसाब, रेट, History, फोटो, फ़ॉन्ट और आकार सुरक्षित रहेंगे।"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetAppColors()
                        showColorResetConfirm = false
                    }
                ) {
                    Text("हाँ, Reset करें")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showColorResetConfirm = false
                    }
                ) {
                    Text("रद्द करें")
                }
            }
        )
    }
        }
    item {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        design = designs["settings_rates_menu"] ?: ScreenDesign()
    ) {
        Column(Modifier.padding(14.dp)) {

            Text(
                "LONG PRESS SETTING",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Text(
                "समय: ${"%.1f".format(draftLongPressSeconds)} सेकंड",
                color = Color.White
            )

            Button(
                onClick = {
                    showLongPressPanel = !showLongPressPanel
                }
            ) {
                Text(
                    if (showLongPressPanel) "बंद करें"
                    else "समय बदलें"
                )
            }

            if (showLongPressPanel) {
                Slider(
                    value = draftLongPressSeconds,
                    onValueChange = {
                        draftLongPressSeconds = it
                    },
                    valueRange = 0.5f..5f,
                    steps = 8
                )

                Button(
                    onClick = {
                        onSaveLongPressSeconds(
                            draftLongPressSeconds
                        )
                        showLongPressPanel = false
                    }
                ) {
                    Text("Save")
                }
            }
        }
    }
    }
        item {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 6.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            "सभी पेजों का 3D",
            modifier = Modifier.weight(1f),
            color = Color.White,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )

        Switch(
            checked = designScreens.all {
                (designs[it] ?: ScreenDesign()).enabled
            },
            onCheckedChange = { turnOn ->
                designScreens.forEach { screen ->
                    val current =
                        designs[screen] ?: ScreenDesign()
                    onDesignChange(
                        screen,
                        current.copy(
                            enabled = turnOn,
                            depth = if (turnOn) {
                                current.depth.coerceAtLeast(12f)
                            } else {
                                current.depth
                            }
                        )
                    )
                }
            }
        )
    }
}
        item {
            GlassCard(
    modifier = Modifier.fillMaxWidth().clickable {
        openSection =
            if (openSection == "rates") "" else "rates"
    },
    design = designs["settings_rates_menu"] ?: ScreenDesign()
) {
                                Column(Modifier.padding(14.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(Color(0xFF176B61), RoundedCornerShape(14.dp)),
                            contentAlignment = Alignment.Center
                        ) {Text("₹", color = if ((designs["settings_rates_menu"] ?: ScreenDesign()).gradientEnabled) Color.Unspecified else Color((designs["settings_rates_menu"] ?: ScreenDesign()).iconColor), fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        }
                        Column(Modifier.weight(1f)) {
                            Text("पीस रेट सेटिंग", color = if ((designs["settings_rates_menu"] ?: ScreenDesign()).gradientEnabled) Color.Unspecified else Color((designs["settings_rates_menu"] ?: ScreenDesign()).titleTextColor), fontWeight = FontWeight.Bold)
                            Text("पीस का नाम और रेट सेव करें", color = if ((designs["settings_rates_menu"] ?: ScreenDesign()).gradientEnabled) Color.Unspecified else Color((designs["settings_rates_menu"] ?: ScreenDesign()).subtitleTextColor), fontSize = 12.sp)
                        }
                        Text(if (openSection == "rates") "−" else "›", fontSize = 25.sp, color = if ((designs["settings_rates_menu"] ?: ScreenDesign()).gradientEnabled) Color.Unspecified else Color((designs["settings_rates_menu"] ?: ScreenDesign()).iconColor))
                    }

                    if (openSection == "rates") {
                        Spacer(Modifier.height(12.dp))

                        GlassCard(design = rateCardDesign) {
                            OutlinedTextField(
                                value = pieceName,
                                onValueChange = onPieceName,
                                label = { Text("पीस का नाम") },
                                modifier = Modifier.fillMaxWidth()
                            )

                            OutlinedTextField(
                                value = pieceRate,
                                onValueChange = onPieceRate,
                                label = { Text("एक पीस का रेट ₹") },
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Decimal
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )

                            Button(
                                onClick = onSaveRate,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("रेट सेव करें")
                            }
                        }
                    }
                }
            }
        }

        item {
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
    if (openSection == "boxes") {
        openSection = ""
        expandedBoxGroup = ""
    } else {
        openSection = "boxes"
    }
},
                design = designs["settings_design_menu"] ?: ScreenDesign()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("▦", fontSize = 25.sp)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                "BOX SETTING",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "जिन बॉक्स पर काम करना है, उन्हें चुनें",
                                color = Color(0xFFD6E9FF),
                                fontSize = 12.sp
                            )
                        }
                        Text(
                            if (openSection == "boxes") "−" else "›",
                            color = Color.White,
                            fontSize = 25.sp
                        )
                    }


if (openSection == "boxes") {
    Spacer(Modifier.height(10.dp))

    Text(
        "चुने गए बॉक्स: ${selectedBoxTargets.size}",
        color = Color(0xFFFFE08A),
        fontWeight = FontWeight.Bold
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(
            onClick = {
                onBoxTargetsChange(boxDesignTargets.toSet())
            },
            modifier = Modifier.weight(1f)
        ) {
            Text("सभी चुनें")
        }

        OutlinedButton(
            onClick = {
                onBoxTargetsChange(emptySet())
            },
            modifier = Modifier.weight(1f)
        ) {
            Text("सब हटाएँ")
        }
    }

    Spacer(Modifier.height(8.dp))
if (expandedBoxGroup.isEmpty()) {
    boxDesignTargetGroups.chunked(2).forEach { rowGroups ->
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            rowGroups.forEach { group ->
                val selectedCount =
                    group.second.count { it in selectedBoxTargets }

                val allSelected =
                    selectedCount == group.second.size

                val groupIndex =
                    boxDesignTargetGroups.indexOf(group)

                val cardColors = listOf(
                    Color(0xFF244D70),
                    Color(0xFF285D4E),
                    Color(0xFF68477C),
                    Color(0xFF80552F),
                    Color(0xFF365F78),
                    Color(0xFF754653)
                )

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            expandedBoxGroup =
                                if (expandedBoxGroup == group.first) ""
                                else group.first
                        },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor =
                            cardColors[groupIndex % cardColors.size]
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                group.first,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )

                            Text(
                                "$selectedCount / ${group.second.size} चुने",
                                color = Color(0xFFDDEAFF),
                                fontSize = 10.sp
                            )

                            Text(
                                "लिस्ट खोलें ›",
                                color = Color.White,
                                fontSize = 10.sp
                            )
                        }

                        Checkbox(
                            checked = allSelected,
                            onCheckedChange = { checked ->
                                val updated =
                                    if (checked) {
                                        selectedBoxTargets + group.second
                                    } else {
                                        selectedBoxTargets - group.second.toSet()
                                    }

                                onBoxTargetsChange(updated)
                            }
                        )
                    }
                }
            }

            if (rowGroups.size == 1) {
                Spacer(Modifier.weight(1f))
            }
        }

        Spacer(Modifier.height(7.dp))
    }
}

    if (expandedBoxGroup.isNotEmpty()) {
        val activeGroup =
            boxDesignTargetGroups.find {
                it.first == expandedBoxGroup
            }

        activeGroup?.let { group ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF172B43)
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(
                    modifier = Modifier.padding(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(
                            onClick = {
                                expandedBoxGroup = ""
                            }
                        ) {
                            Text("← वापस")
                        }

                        Text(
                            group.first,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    group.second.forEach { target ->
                        val targetName = when (target) {
                            "home" -> "मुख्य पेज का बैकग्राउंड"
                            "pieces" -> "पीस हिसाब पेज का बैकग्राउंड"
                            "history" -> "हिस्ट्री पेज का बैकग्राउंड"
                            "settings" -> "सेटिंग पेज का बैकग्राउंड"
                            "balance_card" -> "बैलेंस बॉक्स"
                            "income_card" -> "कमाई बॉक्स"
                            "expense_card" -> "खर्च बॉक्स"
                            "main_buttons" -> "कमाई जोड़ें / खर्च जोड़ें"
                            "income_action_button" -> "कमाई एंट्री बटन"
                            "expense_action_button" -> "खर्च एंट्री बटन"
                            "entry_dialog" -> "एंट्री विंडो"
                            "home_title" -> "मुख्य स्क्रीन का शीर्षक"
                            "home_recent_card" -> "हाल की हिस्ट्री बॉक्स"
                            "pieces_title" -> "पीस पेज का शीर्षक"
                            "pieces_entry_card" -> "पीस नाम चुनने वाला बॉक्स"
                            "pieces_rate_card" -> "पीस रेट बॉक्स"
                            "pieces_saved_title" -> "सेव पीस का शीर्षक"
                            "history_title" -> "हिस्ट्री का शीर्षक"
                            "history_piece_card" -> "पीस हिस्ट्री बॉक्स"
                            "history_entry_card" -> "एंट्री हिस्ट्री बॉक्स"
                            "settings_header" -> "सेटिंग का शीर्षक"
                            "settings_rate_card" -> "पीस नाम और रेट सेव करने का बॉक्स"
                            "settings_rates_menu" -> "पीस रेट सेटिंग बॉक्स"
                            "settings_design_menu" -> "डिजाइन स्टूडियो बॉक्स"
                            "settings_gradient_menu" -> "ग्रेडिएंट स्टूडियो बॉक्स"
                            else -> target
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    val updated =
                                        if (target in selectedBoxTargets) {
                                            selectedBoxTargets - target
                                        } else {
                                            selectedBoxTargets + target
                                        }

                                    onBoxTargetsChange(updated)
                                }
                                .padding(vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = target in selectedBoxTargets,
                                onCheckedChange = { checked ->
                                    val updated =
                                        if (checked) {
                                            selectedBoxTargets + target
                                        } else {
                                            selectedBoxTargets - target
                                        }

                                    onBoxTargetsChange(updated)
                                }
                            )

                            Text(
                                targetName,
                                color = Color.White,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }
    }
}              
         }
     }
 }
        item {
    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onOpenAnimationStudio()
            },
        design = designs["settings_design_menu"] ?: ScreenDesign()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "✦",
                color = Color(0xFFFFC857),
                fontSize = 30.sp
            )

            Spacer(Modifier.width(12.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    "MASTER ANIMATION STUDIO",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Page Swipe • Whole App • Live Controls",
                    color = Color(0xFFD6E9FF),
                    fontSize = 11.sp
                )
            }

            Text(
                "›",
                color = Color(0xFFFFC857),
                fontSize = 28.sp
            )
        }
    }
        }

        item {
    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onOpenTextStudio()
            },
        design = designs["settings_design_menu"] ?: ScreenDesign()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "T",
                color = Color(0xFF55E7FF),
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(Modifier.width(12.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    "TEXT STUDIO",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "6 असली Fonts और Live Preview",
                    color = Color(0xFFD6E9FF),
                    fontSize = 12.sp
                )
            }

            Text(
                "›",
                color = Color(0xFF55E7FF),
                fontSize = 28.sp
            )
        }
    }
        }
        
        item {
            GlassCard(
    modifier = Modifier.fillMaxWidth().clickable {
        showGradientWindow = true
        gradientPanel = ""
    },
    design = designs["settings_gradient_menu"] ?: ScreenDesign()
) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                                        Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .background(Color(0xFF263F73), RoundedCornerShape(14.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("🌈", color = if ((designs["settings_gradient_menu"] ?: ScreenDesign()).gradientEnabled) Color.Unspecified else Color((designs["settings_gradient_menu"] ?: ScreenDesign()).iconColor), fontSize = 23.sp)
                        }
                        Column(Modifier.weight(1f)) {
                            Text("GRADIENT STUDIO", color = if ((designs["settings_gradient_menu"] ?: ScreenDesign()).gradientEnabled) Color.Unspecified else Color((designs["settings_gradient_menu"] ?: ScreenDesign()).titleTextColor), fontWeight = FontWeight.Bold)
                            Text("रंग और डिजाइन बदलें", color = if ((designs["settings_gradient_menu"] ?: ScreenDesign()).gradientEnabled) Color.Unspecified else Color((designs["settings_gradient_menu"] ?: ScreenDesign()).subtitleTextColor), fontSize = 12.sp)
                        }
                        Text("›", fontSize = 27.sp, color = if ((designs["settings_gradient_menu"] ?: ScreenDesign()).gradientEnabled) Color.Unspecified else Color((designs["settings_gradient_menu"] ?: ScreenDesign()).iconColor))
                    }
                }
            }
        }
    }
    }
    
    if (showGradientWindow) {
var gradientWindowSize by remember {
    mutableStateOf(IntSize.Zero)
}
var gradientWindowOffset by remember {
    mutableStateOf(IntOffset.Zero)
}
        
        Dialog(
            onDismissRequest = {
                showGradientWindow = false
                gradientPanel = ""
            },
            properties = DialogProperties(
                usePlatformDefaultWidth = false
            )
        ) {
            BoxWithConstraints(
    modifier = Modifier.fillMaxSize(),
    contentAlignment = Alignment.Center
) {
    val gradientAvailableWidthPx = with(LocalDensity.current) {
        maxWidth.roundToPx()
    }
    val gradientAvailableHeightPx = with(LocalDensity.current) {
        maxHeight.roundToPx()
    }
                     Surface(
                     modifier = Modifier
                    .onSizeChanged {
                        gradientWindowSize = it
                    }
                    .offset { gradientWindowOffset }
                    .fillMaxWidth(0.88f)
                    .widthIn(max = 320.dp)
                    .navigationBarsPadding()
                    .heightIn(max = maxHeight * 0.42f)
                    .drawWithCache {
                        val center = Offset(
                            size.width / 2f,
                            size.height / 2f
                        )
                        val angle = Math.toRadians(
                            gradientWindowDesign.gradientAngle.toDouble()
                        )
                        val dx = kotlin.math.cos(angle).toFloat() *
                            size.width / 2f
                        val dy = kotlin.math.sin(angle).toFloat() *
                            size.height / 2f

                        val brush = makeGradientBrush(
                            type = gradientWindowDesign.gradientType,
                            colors = gradientWindowColors,
                            positions = gradientWindowPositions,
                            start = Offset(center.x - dx, center.y - dy),
                            end = Offset(center.x + dx, center.y + dy),
                            center = center,
                            width = size.width,
                            height = size.height
                        )

                        onDrawBehind {
                            drawRoundRect(
                                brush = brush,
                                cornerRadius = CornerRadius(22.dp.toPx())
                            )
                        }
                    },
                shape = RoundedCornerShape(22.dp),
                color = Color.Transparent,
                tonalElevation = 12.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(9.dp)
                        .verticalScroll(
                            androidx.compose.foundation.rememberScrollState()
                        ),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                                        Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .pointerInput(
                                gradientAvailableWidthPx,
                                gradientAvailableHeightPx,
                                gradientWindowSize
                            ) {
                                detectDragGestures { change, dragAmount ->
                                    change.consume()

                                    val maxX = (
                                        gradientAvailableWidthPx -
                                            gradientWindowSize.width
                                    ).div(2).coerceAtLeast(0)

                                    val maxY = (
                                        gradientAvailableHeightPx -
                                            gradientWindowSize.height
                                    ).div(2).coerceAtLeast(0)

                                    gradientWindowOffset = IntOffset(
                                        (gradientWindowOffset.x +
                                            dragAmount.x.roundToInt())
                                            .coerceIn(-maxX, maxX),
                                        (gradientWindowOffset.y +
                                            dragAmount.y.roundToInt())
                                            .coerceIn(-maxY, maxY)
                                    )
                                }
                            },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "GRADIENT STUDIO",
                            color = Color(gradientWindowDesign.windowTextColor),
                            fontWeight = FontWeight.Bold
                        )

                        TextButton(
                            onClick = {
                                if (gradientPanel.isNotEmpty()) {
                                    gradientPanel = ""
                                } else {
                                    showGradientWindow = false
                                }
                            }
                        ) {
                            Text(
                                if (gradientPanel.isNotEmpty()) "वापस"
                                else "बंद करें"
                            )
                        }
                    }

                    if (gradientPanel.isEmpty()) {
                        val gradientOptions = listOf(
                            "Gradient Type",
                            "5 Gradient Colors",
                            "Gradient Angle",
                            "Color Position",
                            "Intensity",
                            "Transparency",
                            "Shading & Lighting",
                            "Gradient Presets",
                            "Live Preview",
                            "Save / Apply"
                        )

                        gradientOptions.forEach { option ->
                            Card(
                                onClick = {
                                    gradientPanel = option
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(8.dp),
                                    horizontalArrangement =
                                        Arrangement.SpaceBetween,
                                    verticalAlignment =
                                        Alignment.CenterVertically
                                ) {
                                    Text(
                                        option,
                                        color = Color(gradientWindowDesign.optionTextColor),
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text("›")
                                }
                            }
                        }
                                        } else {
                        Text(
                            gradientPanel,
                            color = Color(gradientWindowDesign.windowTextColor),
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )

                        when (gradientPanel) {
                            "Gradient Angle" -> {
                                Text(
                                    "कोण: ${gradientWindowDesign.gradientAngle.toInt()}°",
                                    color = Color(gradientWindowDesign.windowSecondaryTextColor)
                                )
                                Slider(
                                    value = gradientWindowDesign.gradientAngle,
                                    onValueChange = {
                                        onDesignChange(
                                            "gradient_window",
                                            gradientWindowDesign.copy(
                                                gradientAngle = it
                                            )
                                        )
                                    },
                                    valueRange = 0f..360f
                                )
                            }

                            "Transparency" -> {
                                Text(
                                    "पारदर्शिता: ${(gradientWindowDesign.transparency * 100).toInt()}%",
                                    color = Color(gradientWindowDesign.windowSecondaryTextColor)
                                )
                                Slider(
                                    value = gradientWindowDesign.transparency,
                                    onValueChange = {
                                        onDesignChange(
                                            "gradient_window",
                                            gradientWindowDesign.copy(
                                                transparency = it
                                            )
                                        )
                                    },
                                    valueRange = 0f..1f
                                )
                            }

                            "Intensity" -> {
                                Text(
                                    "Glow: ${(gradientWindowDesign.glow * 100).toInt()}%",
                                    color = Color(gradientWindowDesign.windowSecondaryTextColor)
                                )
                                Slider(
                                    value = gradientWindowDesign.glow,
                                    onValueChange = {
                                        onDesignChange(
                                            "gradient_window",
                                            gradientWindowDesign.copy(glow = it)
                                        )
                                    },
                                    valueRange = 0f..1f
                                )
                            }

                            "Shading & Lighting" -> {
                                Text(
                                    "Shading: ${(gradientWindowDesign.shading * 100).toInt()}%",
                                    color = Color(gradientWindowDesign.windowSecondaryTextColor)
                                )
                                Slider(
                                    value = gradientWindowDesign.shading,
                                    onValueChange = {
                                        onDesignChange(
                                            "gradient_window",
                                            gradientWindowDesign.copy(shading = it)
                                        )
                                    },
                                    valueRange = 0f..1f
                                )
                            }

                            
                            

"5 Gradient Colors" -> {
    val swatchColors =
        gradientWindowDesign.colors.take(20).ifEmpty {
            listOf(0xFF4D8CA6L)
        }

    val palette = listOf(
        0xFFFF3B5CL,
        0xFFFFB52EL,
        0xFF35D6A0L,
        0xFF398BFFL,
        0xFFA76BFFL
    )

    Text(
        "COLOUR STOPS • ${swatchColors.size}/20",
        color = Color(gradientWindowDesign.windowTextColor),
        fontWeight = FontWeight.Bold
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        swatchColors.forEachIndexed { index, color ->
            Card(
                onClick = {
                    selectedGradientColorIndex = index

                    val hsv = FloatArray(3)
                    android.graphics.Color.colorToHSV(
                        color.toInt(),
                        hsv
                    )

                    gradientColorHue = hsv[0]
                    gradientColorSaturation = hsv[1]
                    gradientColorBrightness = hsv[2]
                    gradientColorAlpha =
                        android.graphics.Color.alpha(
                            color.toInt()
                        ) / 255f

                    showGradientColorPicker = true
                },
                modifier = Modifier
                    .size(38.dp)
                    .border(
                        if (selectedGradientColorIndex == index)
                            2.dp else 1.dp,
                        if (selectedGradientColorIndex == index)
                            Color.White else Color.Gray,
                        RoundedCornerShape(8.dp)
                    ),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(color)
                )
            ) {}
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(
            enabled = swatchColors.size < 20,
            onClick = {
                val nextColors = swatchColors +
                    palette[swatchColors.size % palette.size]

                val last = nextColors.lastIndex

                onDesignChange(
                    "gradient_window",
                    gradientWindowDesign.copy(
                        colors = nextColors,
                        colorPositions = nextColors.indices.map {
                            if (last == 0) 0f
                            else it.toFloat() / last
                        }
                    )
                )

                selectedGradientColorIndex = last
            },
            modifier = Modifier.weight(1f)
        ) {
            Text("＋ रंग जोड़ें")
        }

        TextButton(
            enabled = swatchColors.size > 1,
            onClick = {
                val nextColors = swatchColors.dropLast(1)
                val last = nextColors.lastIndex

                onDesignChange(
                    "gradient_window",
                    gradientWindowDesign.copy(
                        colors = nextColors,
                        color1 = nextColors.first(),
                        color2 = nextColors.last(),
                        colorPositions = nextColors.indices.map {
                            if (last == 0) 0f
                            else it.toFloat() / last
                        }
                    )
                )

                selectedGradientColorIndex =
                    selectedGradientColorIndex.coerceAtMost(last)
            },
            modifier = Modifier.weight(1f)
        ) {
            Text("− रंग हटाएँ")
        }
    }

    if (swatchColors.size == 1) {
        Text(
            "SOLID COLOUR • एक रंग का इस्तेमाल हो रहा है",
            color = Color(0xFF8FEAFF)
        )
    } else {
        val selectedIndex =
            selectedGradientColorIndex.coerceIn(
                0,
                swatchColors.lastIndex
            )

        val position =
            gradientWindowDesign.colorPositions.getOrElse(
                selectedIndex
            ) {
                selectedIndex.toFloat() /
                    swatchColors.lastIndex
            }

        Text(
            "रंग ${selectedIndex + 1} की जगह • ${(position * 100).toInt()}%",
            color = Color(
                gradientWindowDesign.windowSecondaryTextColor
            )
        )

        Slider(
            value = position,
            onValueChange = { newPosition ->
                val positions = swatchColors.indices.map { i ->
                    if (i == selectedIndex) newPosition
                    else gradientWindowDesign.colorPositions
                        .getOrElse(i) {
                            i.toFloat() /
                                swatchColors.lastIndex
                        }
                }

                onDesignChange(
                    "gradient_window",
                    gradientWindowDesign.copy(
                        colorPositions = positions
                    )
                )
            },
            valueRange = 0f..1f
        )
    }
}


                            "Gradient Type" -> {
                                Text(
                                    "Gradient का प्रकार चुनें",
                                    color = Color(gradientWindowDesign.windowSecondaryTextColor)
                                )

                                listOf(
                                    "linear" to "Linear",
                                    "radial" to "Radial",
                                    "sweep" to "Sweep",
                                    "mirror" to "Mirror",
                                    "diagonal" to "Diagonal",
                                    "horizontal" to "Horizontal",
                                    "vertical" to "Vertical",
                                    "reflected" to "Reflected",
                                    "diamond" to "Diamond",
                                    "crystal" to "Crystal",
                                    "spiral" to "Spiral",
                                    "vortex" to "Vortex"
                                ).forEach { (type, label) ->
                                    TextButton(
                                        onClick = {
                                            onDesignChange(
                                                "gradient_window",
                                                gradientWindowDesign.copy(
                                                    gradientType = type
                                                )
                                            )
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            if (gradientWindowDesign.gradientType == type) {
                                                "✓ $label"
                                            } else {
                                                label
                                            },
                                            color = Color(
                                                gradientWindowDesign.windowTextColor
                                            )
                                        )
                                    }
                                }
                            }

                            
                            "Live Preview" -> {
                                Text(
                                    "तुम्हारा Gradient Preview",
                                    color = Color(gradientWindowDesign.windowTextColor),
                                    fontWeight = FontWeight.Bold
                                )

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp)
                                        .drawWithCache {
                                            val center = Offset(
                                                size.width / 2f,
                                                size.height / 2f
                                            )
                                            val angle = Math.toRadians(
                                                gradientWindowDesign.gradientAngle.toDouble()
                                            )
                                            val dx = kotlin.math.cos(angle).toFloat() *
                                                size.width / 2f
                                            val dy = kotlin.math.sin(angle).toFloat() *
                                                size.height / 2f

                                            val brush = makeGradientBrush(
                                                type = gradientWindowDesign.gradientType,
                                                colors = gradientWindowColors,
                                                positions = gradientWindowPositions,
                                                start = Offset(center.x - dx, center.y - dy),
                                                end = Offset(center.x + dx, center.y + dy),
                                                center = center,
                                                width = size.width,
                                                height = size.height
                                            )

                                            onDrawBehind {
                                                drawRoundRect(
                                                    brush = brush,
                                                    cornerRadius = CornerRadius(14.dp.toPx())
                                                )
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        "HISAAB",
                                        color = Color.White,
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                                                      "Gradient Presets" -> {
                                Text(
                                    "अपना पसंदीदा प्रीमियम Gradient चुनें",
                                    color = Color(gradientWindowDesign.windowSecondaryTextColor)
                                )

                                val gradientPresets = listOf(
                                    Triple("01 • Aurora", "linear", listOf(0xFF00F5D4L, 0xFF00BBF9L, 0xFF4361EEL, 0xFF7209B7L, 0xFFF72585L)),
                                    Triple("02 • Sunset", "diagonal", listOf(0xFFFF4D6DL, 0xFFFF758FL, 0xFFFF9E00L, 0xFFFFC857L, 0xFFFFE29AL)),
                                    Triple("03 • Ocean", "radial", listOf(0xFF03045EL, 0xFF0077B6L, 0xFF00B4D8L, 0xFF48CAE4L, 0xFFCAF0F8L)),
                                    Triple("04 • Galaxy", "sweep", listOf(0xFF10002BL, 0xFF5A189AL, 0xFF9D4EDDL, 0xFFE0AAFFL, 0xFF240046L)),
                                    Triple("05 • Emerald", "mirror", listOf(0xFF004B23L, 0xFF008000L, 0xFF38B000L, 0xFF70E000L, 0xFFCCFF33L)),
                                    Triple("06 • Fire", "vortex", listOf(0xFF590D22L, 0xFF800F2FL, 0xFFC9184AL, 0xFFFF4D00L, 0xFFFFC300L)),
                                    Triple("07 • Diamond", "diamond", listOf(0xFF14213DL, 0xFF4361EEL, 0xFF90E0EFL, 0xFFFFFFFFL, 0xFF3A0CA3L)),
                                    Triple("08 • Royal", "reflected", listOf(0xFF240046L, 0xFF7B2CBFL, 0xFFC77DFFL, 0xFFE0AAFFL, 0xFF3C096CL)),
                                    Triple("09 • Rose Gold", "linear", listOf(0xFF6D213CL, 0xFFAD6A6CL, 0xFFE6B8A2L, 0xFFFFD6A5L, 0xFF9D8189L)),
                                    Triple("10 • Ice", "crystal", listOf(0xFF03045EL, 0xFF48CAE4L, 0xFFADE8F4L, 0xFFFFFFFFL, 0xFF90DBF4L)),
                                    Triple("11 • Neon", "sweep", listOf(0xFF080808L, 0xFF39FF14L, 0xFF00F5FFL, 0xFFFF00E5L, 0xFF7209B7L)),
                                    Triple("12 • Copper", "horizontal", listOf(0xFF4A2511L, 0xFF9C4A1AL, 0xFFCD7F32L, 0xFFE6A15CL, 0xFFFFD7A0L)),
                                    Triple("13 • Midnight", "radial", listOf(0xFF020617L, 0xFF0F172AL, 0xFF1E293BL, 0xFF334155L, 0xFF64748BL)),
                                    Triple("14 • Lavender", "diagonal", listOf(0xFF5A189AL, 0xFF9D4EDDL, 0xFFC77DFFL, 0xFFE0AAFFL, 0xFFF3C4F3L)),
                                    Triple("15 • Mint", "linear", listOf(0xFF064E3BL, 0xFF047857L, 0xFF10B981L, 0xFF6EE7B7L, 0xFFD1FAE5L)),
                                    Triple("16 • Coral", "sweep", listOf(0xFF7F1D1DL, 0xFFDC2626L, 0xFFF87171L, 0xFFFDA4A4L, 0xFFFFE4E6L)),
                                    Triple("17 • Sapphire", "crystal", listOf(0xFF03045EL, 0xFF023E8AL, 0xFF0077B6L, 0xFF0096C7L, 0xFF90E0EFL)),
                                    Triple("18 • Lemon", "mirror", listOf(0xFF713F12L, 0xFFCA8A04L, 0xFFFACC15L, 0xFFFEF08AL, 0xFFFFF7C2L)),
                                    Triple("19 • Plum", "vortex", listOf(0xFF2E1065L, 0xFF581C87L, 0xFF7E22CEL, 0xFFA855F7L, 0xFFE9D5FFL)),
                                    Triple("20 • Arctic", "reflected", listOf(0xFF164E63L, 0xFF0891B2L, 0xFF67E8F9L, 0xFFCFFAFEL, 0xFFFFFFFFL)),
                                    Triple("21 • Ruby", "diamond", listOf(0xFF450A0AL, 0xFF991B1BL, 0xFFDC2626L, 0xFFF87171L, 0xFFFECACAL)),
                                    Triple("22 • Forest", "horizontal", listOf(0xFF052E16L, 0xFF14532DL, 0xFF166534L, 0xFF4D7C0FL, 0xFFA3E635L)),
                                    Triple("23 • Peach", "linear", listOf(0xFF9A3412L, 0xFFEA580CL, 0xFFFDBA74L, 0xFFFED7AAL, 0xFFFFEDD5L)),
                                    Triple("24 • Steel", "radial", listOf(0xFF0F172AL, 0xFF334155L, 0xFF64748BL, 0xFFCBD5E1L, 0xFFF8FAFCL)),
                                    Triple("25 • Tropical", "sweep", listOf(0xFF006D77L, 0xFF83C5BEL, 0xFFEDF6F9L, 0xFFFFDDD2L, 0xFFE29578L)),
                                    Triple("26 • Magma", "vortex", listOf(0xFF190A05L, 0xFF7F1D1DL, 0xFFB91C1CL, 0xFFF97316L, 0xFFFDE047L)),
                                    Triple("27 • Cotton Candy", "diagonal", listOf(0xFFDB2777L, 0xFFF472B6L, 0xFFFBCFE8L, 0xFFC4B5FDL, 0xFF818CF8L)),
                                    Triple("28 • Turquoise", "mirror", listOf(0xFF134E4AL, 0xFF0F766EL, 0xFF14B8A6L, 0xFF5EEAD4L, 0xFFCCFBF1L)),
                                    Triple("29 • Champagne", "reflected", listOf(0xFF78350FL, 0xFFB45309L, 0xFFFBBF24L, 0xFFFDE68AL, 0xFFFFFBEBL)),
                                    Triple("30 • Cyber", "crystal", listOf(0xFF111827L, 0xFF4F46E5L, 0xFF06B6D4L, 0xFF22D3EEL, 0xFF67E8F9L)),
                                    Triple("31 • Cherry", "linear", listOf(0xFF500724L, 0xFF9D174DL, 0xFFE11D48L, 0xFFFB7185L, 0xFFFFE4E6L)),
                                    Triple("32 • Moss", "horizontal", listOf(0xFF1A2E05L, 0xFF365314L, 0xFF4D7C0FL, 0xFF84CC16L, 0xFFD9F99DL)),
                                    Triple("33 • Violet Smoke", "sweep", listOf(0xFF1E1B4BL, 0xFF4338CAL, 0xFF6366F1L, 0xFFA5B4FCL, 0xFFE0E7FFL)),
                                    Triple("34 • Desert", "diagonal", listOf(0xFF451A03L, 0xFF92400EL, 0xFFD97706L, 0xFFFBBF24L, 0xFFFEF3C7L)),
                                    Triple("35 • Blue Flame", "vortex", listOf(0xFF082F49L, 0xFF075985L, 0xFF0284C7L, 0xFF38BDF8L, 0xFFE0F2FEL)),
                                    Triple("36 • Orchid", "diamond", listOf(0xFF4A044EL, 0xFF86198FL, 0xFFC026D3L, 0xFFE879F9L, 0xFFF5D0FEL)),
                                    Triple("37 • Lime Fresh", "mirror", listOf(0xFF14532DL, 0xFF3F6212L, 0xFF65A30DL, 0xFFA3E635L, 0xFFECFCCBL)),
                                    Triple("38 • Storm", "radial", listOf(0xFF111827L, 0xFF374151L, 0xFF6B7280L, 0xFF9CA3AFL, 0xFFE5E7EBL)),
                                    Triple("39 • Flamingo", "sweep", listOf(0xFF831843L, 0xFFBE185DL, 0xFFEC4899L, 0xFFF9A8D4L, 0xFFFCE7F3L)),
                                    Triple("40 • Deep Sea", "crystal", listOf(0xFF042F2EL, 0xFF115E59L, 0xFF0F766EL, 0xFF2DD4BFL, 0xFF99F6E4L)),
                                    Triple("41 • Bronze", "linear", listOf(0xFF292524L, 0xFF78350FL, 0xFFB45309L, 0xFFD6A15CL, 0xFFFEF3C7L)),
                                    Triple("42 • Electric", "diagonal", listOf(0xFF172554L, 0xFF1D4ED8L, 0xFF2563EBL, 0xFF60A5FAL, 0xFFBFDBFEL)),
                                    Triple("43 • Watermelon", "mirror", listOf(0xFF14532DL, 0xFF16A34AL, 0xFF86EFACL, 0xFFFDA4A4L, 0xFFBE123CL)),
                                    Triple("44 • Smoky Rose", "reflected", listOf(0xFF3F1D2EL, 0xFF7F1D4EL, 0xFFBE6B82L, 0xFFE8A6B7L, 0xFFFCE7F3L)),
                                    Triple("45 • Gold Night", "vortex", listOf(0xFF18181BL, 0xFF713F12L, 0xFFCA8A04L, 0xFFEAB308L, 0xFFFEF08AL)),
                                    Triple("46 • Spring", "horizontal", listOf(0xFF166534L, 0xFF4ADE80L, 0xFFBBF7D0L, 0xFFFEF08AL, 0xFFFDE68AL)),
                                    Triple("47 • Blueberry", "radial", listOf(0xFF1E1B4BL, 0xFF3730A3L, 0xFF6366F1L, 0xFFA5B4FCL, 0xFFE0E7FFL)),
                                    Triple("48 • Silver Ice", "crystal", listOf(0xFF1F2937L, 0xFF6B7280L, 0xFFCBD5E1L, 0xFFF1F5F9L, 0xFFFFFFFFL)),
                                    Triple("49 • Passion", "sweep", listOf(0xFF4C0519L, 0xFF9F1239L, 0xFFE11D48L, 0xFFF43F5EL, 0xFFFFA3B1L)),
                                    Triple("50 • Rainbow Prism", "spiral", listOf(0xFFEF4444L, 0xFFF59E0BL, 0xFFEAB308L, 0xFF22C55EL, 0xFF3B82F6L))
                                )
                                

                                gradientPresets.forEach { preset ->
                                    val presetName = preset.first
                                    val presetType = preset.second
                                    val presetColors = preset.third

                                    Card(
                                        onClick = {
                                            onDesignChange(
                                                "gradient_window",
                                                gradientWindowDesign.copy(
                                                    colors = presetColors,
                                                    color1 = presetColors.first(),
                                                    color2 = presetColors.last(),
                                                    gradientType = presetType,
                                                    gradientAngle = 45f,
                                                    colorPositions = listOf(
                                                        0f, 0.25f, 0.5f, 0.75f, 1f
                                                    ),
                                                    shading = 0.35f,
                                                    glow = 0.5f
                                                )
                                            )
                                        },
                                       

modifier = Modifier
    .fillMaxWidth()
    .padding(vertical = 3.dp)
    .background(
        brush = Brush.linearGradient(
            colors = presetColors.map { Color(it) }
        ),
        shape = RoundedCornerShape(14.dp)
    ),
colors = CardDefaults.cardColors(
    containerColor = Color.Transparent
)


                                    ) {
                                        Column(
                                            modifier = Modifier.padding(10.dp)
                                        ) {
                                            Text(
                                                presetName,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold
                                            )

                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(top = 7.dp),
                                                horizontalArrangement =
                                                    Arrangement.spacedBy(5.dp)
                                            ) {
                                                presetColors.forEach { presetColor ->
                                                    Box(
                                                        modifier = Modifier
                                                            .weight(1f)
                                                            .height(15.dp)
                                                            .background(
                                                                Color(presetColor),
                                                                RoundedCornerShape(5.dp)
                                                            )
                                                    )
                                                }
                                            }

                                            Text(
                                                "इस Gradient को लागू करें",
                                                color = Color.White,
                                                fontSize = 11.sp
                                            )
                                        }
                                    }
                                }
                             }

                                                    "Save / Apply" -> {
                                Text(
                                    "तुम्हारा Gradient सुरक्षित है",
                                    color = Color(gradientWindowDesign.windowTextColor),
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    "रंग, कोण, Gradient Type, Shading और Glow अपने आप सेव होते हैं।",
                                    color = Color(gradientWindowDesign.windowSecondaryTextColor),
                                    fontSize = 12.sp
                                )

                                Button(
    onClick = {
        if (selectedBoxTargets.isNotEmpty()) {
            onDesignChange(
                "__all__",
                gradientWindowDesign.copy(
                    gradientEnabled = true
                )
            )

            gradientPanel = ""
            showGradientWindow = false
        }
    },
    modifier = Modifier.fillMaxWidth()
) {
    Text("✓ चुने हुए ${selectedBoxTargets.size} बॉक्स पर APPLY करें")
                                }
                                }
                            else -> {
                                Text(
                                    "इस विकल्प का कंट्रोल अगले सुधार में जोड़ा जाएगा।",
                                    color = Color(gradientWindowDesign.windowSecondaryTextColor)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
    
if (showGradientColorPicker) {
    val configuration = LocalConfiguration.current
    val density = LocalDensity.current
    val screenWidthPx = with(density) {
        configuration.screenWidthDp.dp.roundToPx()
    }
    val screenHeightPx = with(density) {
        configuration.screenHeightDp.dp.roundToPx()
    }
    val safeMarginPx = with(density) { 32.dp.roundToPx() }
val compactScale = (configuration.screenHeightDp / 800f)
    .coerceIn(0.62f, 1f)

val wheelSize = (112f * compactScale)
    .coerceAtLeast(72f).dp

val previewHeight = (70f * compactScale)
    .coerceAtLeast(44f).dp

val sliderHeight = (32f * compactScale)
    .coerceAtLeast(26f).dp

val buttonHeight = (42f * compactScale)
    .coerceAtLeast(34f).dp

val contentPadding = (10f * compactScale)
    .coerceAtLeast(5f).dp

val compactGap = (5f * compactScale)
    .coerceAtLeast(2f).dp

    var pickerSize by remember {
        mutableStateOf(IntSize.Zero)
    }
    var pickerOffset by remember {
        mutableStateOf(IntOffset.Zero)
    }

    Dialog(
        onDismissRequest = {
            showGradientColorPicker = false
        },
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .onSizeChanged { pickerSize = it }
                .offset {
                    val maxX = (
                        screenWidthPx - pickerSize.width
                    ).div(2).coerceAtLeast(0)

                    val maxY = (
                        screenHeightPx -
                            pickerSize.height -
                            safeMarginPx * 2
                    ).div(2).coerceAtLeast(0)

                    IntOffset(
                        pickerOffset.x.coerceIn(-maxX, maxX),
                        pickerOffset.y.coerceIn(-maxY, maxY)
                    )
                }
                .fillMaxWidth(0.90f)
                .widthIn(max = 340.dp)
                .heightIn(
    max = (configuration.screenHeightDp - 48)
        .coerceAtLeast(220).dp
)
                .padding(6.dp),
            shape = RoundedCornerShape(22.dp),
            color = Color(0xFF101C2C)
        ) {
            Column(
                modifier = Modifier.padding(contentPadding),
                verticalArrangement = Arrangement.spacedBy(compactGap)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .pointerInput(pickerSize, screenWidthPx, screenHeightPx) {
                            detectDragGestures { change, drag ->
                                change.consume()

                                val maxX = (
                                    screenWidthPx - pickerSize.width
                                ).div(2).coerceAtLeast(0)

                                val maxY = (
                                    screenHeightPx -
                                        pickerSize.height -
                                        safeMarginPx * 2
                                ).div(2).coerceAtLeast(0)

                                pickerOffset = IntOffset(
                                    (pickerOffset.x + drag.x.roundToInt())
                                        .coerceIn(-maxX, maxX),
                                    (pickerOffset.y + drag.y.roundToInt())
                                        .coerceIn(-maxY, maxY)
                                )
                            }
                        },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "MASTER COLOUR LAB",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "रंग ${selectedGradientColorIndex + 1}",
                            color = Color(0xFF9EB5CC),
                            fontSize = 11.sp
                        )
                    }

                    TextButton(
                        onClick = {
                            showGradientColorPicker = false
                        }
                    ) {
                        Text("✕", color = Color.White)
                    }
                }

                val livePickerColor = Color(
                    android.graphics.Color.HSVToColor(
                        (gradientColorAlpha * 255).toInt(),
                        floatArrayOf(
                            gradientColorHue,
                            gradientColorSaturation,
                            gradientColorBrightness
                        )
                    )
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Canvas(
                        modifier = Modifier
                            .size(wheelSize)
                            .pointerInput(Unit) {
                                detectTapGestures { point ->
                                    val dx = point.x - size.width / 2f
                                    val dy = point.y - size.height / 2f
                                    val radius = minOf(size.width, size.height) / 2f

                                    gradientColorHue = (
                                        kotlin.math.atan2(dy, dx) *
                                            180f / kotlin.math.PI.toFloat() +
                                            360f
                                    ) % 360f

                                    gradientColorSaturation = (
                                        kotlin.math.sqrt(dx * dx + dy * dy) /
                                            radius
                                    ).coerceIn(0f, 1f)
                                }
                            }
                            .pointerInput(Unit) {
                                detectDragGestures { change, _ ->
                                    change.consume()

                                    val dx = change.position.x - size.width / 2f
                                    val dy = change.position.y - size.height / 2f
                                    val radius = minOf(size.width, size.height) / 2f

                                    gradientColorHue = (
                                        kotlin.math.atan2(dy, dx) *
                                            180f / kotlin.math.PI.toFloat() +
                                            360f
                                    ) % 360f

                                    gradientColorSaturation = (
                                        kotlin.math.sqrt(dx * dx + dy * dy) /
                                            radius
                                    ).coerceIn(0f, 1f)
                                }
                            }
                    ) {
                        val center = Offset(size.width / 2f, size.height / 2f)
                        val radius = size.minDimension / 2f

                        drawCircle(
                            brush = Brush.sweepGradient(
                                listOf(
                                    Color.Red,
                                    Color.Yellow,
                                    Color.Green,
                                    Color.Cyan,
                                    Color.Blue,
                                    Color.Magenta,
                                    Color.Red
                                ),
                                center
                            ),
                            radius = radius,
                            center = center
                        )

                        drawCircle(
                            brush = Brush.radialGradient(
                                listOf(Color.White, Color.Transparent),
                                center,
                                radius
                            ),
                            radius = radius,
                            center = center
                        )

                        drawCircle(
                            color = Color.White,
                            radius = 6.dp.toPx(),
                            center = Offset(
                                center.x +
                                    kotlin.math.cos(
                                        gradientColorHue *
                                            kotlin.math.PI.toFloat() / 180f
                                    ) * gradientColorSaturation * radius,
                                center.y +
                                    kotlin.math.sin(
                                        gradientColorHue *
                                            kotlin.math.PI.toFloat() / 180f
                                    ) * gradientColorSaturation * radius
                            ),
                            style = Stroke(width = 2.dp.toPx())
                        )
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(previewHeight)
                            .background(
                                livePickerColor,
                                RoundedCornerShape(12.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "LIVE PREVIEW",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "BRIGHTNESS ${ (gradientColorBrightness * 100).toInt() }%",
                            color = Color.White,
                            fontSize = 10.sp
                        )
                        Slider(
                            value = gradientColorBrightness,
                            onValueChange = {
                                gradientColorBrightness = it
                            },
                            valueRange = 0f..1f,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(sliderHeight)
                                .graphicsLayer { scaleY = 0.8f }
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "OPACITY ${ (gradientColorAlpha * 100).toInt() }%",
                            color = Color.White,
                            fontSize = 10.sp
                        )
                        Slider(
                            value = gradientColorAlpha,
                            onValueChange = {
                                gradientColorAlpha = it
                            },
                            valueRange = 0f..1f,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(sliderHeight)
                                .graphicsLayer { scaleY = 0.8f }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            showGradientColorPicker = false
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(buttonHeight)
                    ) {
                        Text("रद्द करें", maxLines = 1)
                    }

                    Button(
                        onClick = {
                            val newColor =
                                android.graphics.Color.HSVToColor(
                                    (gradientColorAlpha * 255).toInt(),
                                    floatArrayOf(
                                        gradientColorHue,
                                        gradientColorSaturation,
                                        gradientColorBrightness
                                    )
                                ).toLong() and 0xFFFFFFFFL

                            val updatedColors =
                                gradientWindowDesign.colors
                                    .take(20)
                                    .ifEmpty {
                                        listOf(0xFF4D8CA6L)
                                    }
                                    .toMutableList()

                            val safeIndex =
                                selectedGradientColorIndex.coerceIn(
                                    0,
                                    updatedColors.lastIndex
                                )

                            updatedColors[safeIndex] = newColor

                            val updatedPositions =
                                if (
                                    gradientWindowDesign.colorPositions.size ==
                                    updatedColors.size
                                ) {
                                    gradientWindowDesign.colorPositions
                                } else {
                                    updatedColors.indices.map { index ->
                                        if (updatedColors.size <= 1) 0f
                                        else index.toFloat() /
                                            (updatedColors.size - 1)
                                    }
                                }

                            onDesignChange(
                                "gradient_window",
                                gradientWindowDesign.copy(
                                    colors = updatedColors,
                                    color1 = updatedColors.first(),
                                    color2 = updatedColors.last(),
                                    colorPositions = updatedPositions
                                )
                            )

                            showGradientColorPicker = false
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(buttonHeight)
                    ) {
                        Text("✓ APPLY", maxLines = 1)
                    }
                }
            }
        }
    }
}
}
}

@Composable
private fun DesignStudio(
    designs: Map<String, ScreenDesign>,
    onDesignChange: (String, ScreenDesign) -> Unit,
    initialScreen: String = "",
    onScreenSelected: (String) -> Unit = {}
) {
    var selectedScreen by remember(initialScreen) {
        mutableStateOf(initialScreen.ifBlank { "home" })
    }
    var copiedDesign by remember {
        mutableStateOf<ScreenDesign?>(null)
    }

    var selectedCategory by remember {
        mutableStateOf("Material")
    }
   
    var selectedPreset by remember {
    mutableStateOf<DesignPreset?>(null)
    }

    var menuExpanded by remember {
        mutableStateOf(false)
    }
    
    var showQuickControls by remember {
        mutableStateOf(false)
    }
    
    var showGradientGallery by remember {
        mutableStateOf(false)
    }

    var showGradientPositions by remember {
        mutableStateOf(false)
    }
    
    var selectedGradientStyle by remember {
        mutableStateOf<DesignPreset?>(null)
    }

    val gradientFamilies = listOf(
    "Linear" to "linear",
    "Radial" to "radial",
    "Sweep" to "sweep",
    "Diagonal" to "diagonal",
    "Horizontal" to "horizontal",
    "Vertical" to "vertical",
    "Mirror" to "mirror",
    "Reflected" to "reflected",
    "Diamond" to "diamond",
    "Spiral" to "spiral",
    "Mesh" to "mesh",
    "Aurora" to "aurora",
    "Liquid" to "liquid",
    "Prism" to "prism",
    "Multi-Stop" to "multi-stop",
    "Wave" to "wave",
    "Vortex" to "vortex",
    "Neon" to "neon",
    "Galaxy" to "galaxy",
    "Sunset" to "sunset",
    "Ocean" to "ocean",
    "Flame" to "flame",
    "Rainbow" to "rainbow",
    "Chrome" to "chrome",
    "Pearl" to "pearl",
    "Aurora Glow" to "aurora-glow",
    "Liquid Flow" to "liquid-flow",
    "Color Burst" to "color-burst",
    "Crystal" to "crystal",
    "Holographic" to "holographic"
)

    
    val gradientStyles = remember {
        (1..50).map { index ->
            val family = gradientFamilies[(index - 1) / 2]
            val variant = if (index % 2 == 0) 2 else 1

            val baseHue = ((index - 1) * 137.508f) % 360f

            val hueOffsets = listOf(0f, 48f, 112f, 196f, 278f)

            val colors = hueOffsets.mapIndexed { colorIndex, offset ->
                val hue = (baseHue + offset) % 360f
                val saturation = when ((index + colorIndex) % 3) {
                    0 -> 0.95f
                    1 -> 0.78f
                    else -> 0.88f
                }
                val brightness = when ((index + colorIndex) % 3) {
                    0 -> 0.96f
                    1 -> 0.82f
                    else -> 0.90f
                }

                android.graphics.Color.HSVToColor(
                    floatArrayOf(hue, saturation, brightness)
                ).toLong() and 0xFFFFFFFFL
            }

            DesignPreset(
                id = "gradient_$index",
                name = "${family.first} $variant",
                category = "Gradient",
                colors = colors,
                effect = family.second,
                angle = ((index * 47) % 360).toFloat(),
                depth = 8f + (index % 5) * 4f,
                glow = 0.2f + (index % 8) * 0.1f
            )
        }
    }

        val colorGallery = remember {
        (0 until 30).map { index ->
            val baseHue = (index * 37f) % 360f

            listOf(
                android.graphics.Color.HSVToColor(
                    floatArrayOf(baseHue, 0.78f, 0.96f)
                ).toLong() and 0xFFFFFFFFL,

                android.graphics.Color.HSVToColor(
                    floatArrayOf((baseHue + 42f) % 360f, 0.70f, 0.82f)
                ).toLong() and 0xFFFFFFFFL,

                android.graphics.Color.HSVToColor(
                    floatArrayOf((baseHue + 190f) % 360f, 0.55f, 0.72f)
                ).toLong() and 0xFFFFFFFFL
            )
        }
        }
    val design = designs[selectedScreen] ?: ScreenDesign()
    
    
    
    var selectedColorPreset by remember {
        mutableStateOf<List<Long>?>(null)
    }


var manualColors by remember(selectedScreen, design.colors) {
    mutableStateOf(
        design.colors.take(20).ifEmpty {
            listOf(0xFF4D8CA6L)
        }
    )
}

var selectedManualColor by remember(selectedScreen, design.colors) {
    mutableIntStateOf(0)
}

var manualColorDialogOpen by remember {
    mutableStateOf(false)
}

var hue by remember { mutableFloatStateOf(210f) }
var saturation by remember { mutableFloatStateOf(0.72f) }
var brightness by remember { mutableFloatStateOf(0.92f) }

    
        Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(560.dp)
            .background(
                Color(0x26172B43),
                RoundedCornerShape(22.dp)
            )
            .border(
                1.dp,
                Color(0x5570DDF5),
                RoundedCornerShape(22.dp)
            )
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
                
val livePreset = selectedGradientStyle ?: selectedPreset

val selectedColors = livePreset?.colors
    ?: selectedColorPreset
    ?: if (selectedCategory == "Colors" || selectedCategory == "Gradient") {
        manualColors
    } else {
        design.colors
    }

val liveColors = (selectedColors + manualColors.drop(selectedColors.size)).take(20)
val liveEffect = livePreset?.effect ?: design.gradientType

val liveAngle = if (selectedCategory == "Gradient") {
    selectedGradientStyle?.angle ?: design.gradientAngle
} else {
    design.gradientAngle
}

val liveDepth = if (selectedCategory == "Gradient") {
    selectedGradientStyle?.depth ?: design.depth
} else {
    design.depth
}

val liveGlow = if (selectedCategory == "Gradient") {
    selectedGradientStyle?.glow ?: design.glow
} else {
    design.glow
}

Text(
    "LIVE DESIGN PREVIEW",
    color = Color(0xFF8FEAFF),
    fontWeight = FontWeight.Bold,
    fontSize = 12.sp
)

GlassCard(
    modifier = Modifier
        .fillMaxWidth()
        .height(72.dp),
        design = design.copy(
        colors = liveColors,
        gradientType = liveEffect,
        gradientAngle = liveAngle,
        depth = liveDepth,
        glow = liveGlow,
        gradientEnabled = true,
        textGradientEnabled = true,
        colorPositions = design.colorPositions
    )
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            livePreset?.name ?: "HISAAB LIVE PREVIEW",
            color = Color.Unspecified,
            fontWeight = FontWeight.Bold
        )
    }
}

        
// बदलाव 1: लाइन 4973 से 5093 तक पूरा बदलो

Card(
    onClick = {
        showQuickControls = !showQuickControls
    },
    modifier = Modifier.fillMaxWidth()
) {
    Column(
        Modifier.padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            if (showQuickControls) "−  QUICK CONTROLS"
            else "＋  QUICK CONTROLS",
            color = Color(0xFF17324A),
            fontWeight = FontWeight.Bold
        )

        if (showQuickControls) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Column(Modifier.weight(1f)) {
                    val currentAngle = if (selectedCategory == "Gradient") {
                        selectedGradientStyle?.angle ?: design.gradientAngle
                    } else {
                        design.gradientAngle
                    }

                    Text("Angle: ${currentAngle.toInt()}°", color = Color.White, fontSize = 10.sp)

                    Slider(
                        value = currentAngle,
                        onValueChange = {
                            if (selectedCategory == "Gradient" && selectedGradientStyle != null) {
                                selectedGradientStyle = selectedGradientStyle?.copy(angle = it)
                            } else {
                                onDesignChange(selectedScreen, design.copy(gradientAngle = it))
                            }
                        },
                        valueRange = 0f..360f,
                        modifier = Modifier.height(20.dp)
                    )
                }

                Column(Modifier.weight(1f)) {
                    Text("Intensity: ${(design.shading * 100).toInt()}%", color = Color.White, fontSize = 10.sp)
                    Slider(
                        value = design.shading,
                        onValueChange = {
                            onDesignChange(selectedScreen, design.copy(shading = it))
                        },
                        valueRange = 0f..1f,
                        modifier = Modifier.height(20.dp)
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Column(Modifier.weight(1f)) {
                    Text("Transparency: ${(design.transparency * 100).toInt()}%", color = Color.White, fontSize = 10.sp)
                    Slider(
                        value = design.transparency,
                        onValueChange = {
                            onDesignChange(selectedScreen, design.copy(transparency = it))
                        },
                        valueRange = 0.1f..1f,
                        modifier = Modifier.height(20.dp)
                    )
                }

                Column(Modifier.weight(1f)) {
                    val currentGlow = if (selectedCategory == "Gradient") {
                        selectedGradientStyle?.glow ?: design.glow
                    } else {
                        design.glow
                    }

                    Text("Glow: ${(currentGlow * 100).toInt()}%", color = Color.White, fontSize = 10.sp)
                    Slider(
                        value = currentGlow,
                        onValueChange = {
                            if (selectedCategory == "Gradient" && selectedGradientStyle != null) {
                                selectedGradientStyle = selectedGradientStyle?.copy(glow = it)
                            } else {
                                onDesignChange(selectedScreen, design.copy(glow = it))
                            }
                        },
                        valueRange = 0f..1f,
                        modifier = Modifier.height(20.dp)
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Column(Modifier.weight(1f)) {
                    val currentDepth = if (selectedCategory == "Gradient") {
                        selectedGradientStyle?.depth ?: design.depth
                    } else {
                        design.depth
                    }

                    Text("3D Depth: ${currentDepth.toInt()}", color = Color.White, fontSize = 10.sp)
                    Slider(
                        value = currentDepth,
                        onValueChange = {
                            if (selectedCategory == "Gradient" && selectedGradientStyle != null) {
                                selectedGradientStyle = selectedGradientStyle?.copy(depth = it)
                            } else {
                                onDesignChange(selectedScreen, design.copy(depth = it))
                            }
                        },
                        valueRange = 0f..30f,
                        modifier = Modifier.height(20.dp)
                    )
                }

                Row(
                    Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("3D Glass", color = Color.White, fontSize = 11.sp, modifier = Modifier.weight(1f))
                    Switch(
                        checked = design.enabled,
                        onCheckedChange = {
                            onDesignChange(selectedScreen, design.copy(enabled = it))
                        }
                    )
                }
            }
        }
    }
}

        

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(
                    androidx.compose.foundation.rememberScrollState()
                ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
                Text(
            "DESIGN CATEGORIES",
            color = Color(0xFF8FEAFF),
            fontWeight = FontWeight.Bold
        )

        ScrollableTabRow(
            selectedTabIndex = designCategories.indexOf(selectedCategory),
            containerColor = Color.Transparent,
            contentColor = Color(0xFF65E6D2),
            edgePadding = 0.dp
        ) {
            designCategories.forEachIndexed { index, category ->
                Tab(
                    selected = selectedCategory == category,
                                        onClick = {
                        selectedCategory = category
                        selectedGradientStyle = null
                        selectedPreset = null
                        selectedColorPreset = null
                    },
                    text = {
                        Text(
                            category,
                            fontSize = 11.sp
                        )
                    }
                )
            }
        }
     
        if (selectedCategory == "Gradient") {
        
TextButton(
    onClick = {
        showGradientGallery = !showGradientGallery
    }
) {
    Text(
        
        if (showGradientGallery) "− 50 UNIQUE GRADIENT STYLES"
        else "＋ 50 UNIQUE GRADIENT STYLES",
        color = Color(0xFF8FEAFF),
        fontWeight = FontWeight.Bold,
        fontSize = 17.sp
    )
}

if (showGradientGallery) {
    Text(
        "किसी भी बॉक्स को टच करके उसका Preview चुनें।",
        color = Color.LightGray,
        fontSize = 12.sp
    )

    gradientStyles.chunked(3).forEach { styleRow ->
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            styleRow.forEach { style ->
                val sampleColors = style.colors.map { Color(it) }

                val sampleBrush = makeGradientBrush(
                    type = style.effect,
                    colors = sampleColors,
                    positions = sampleColors.indices.map {
                        if (sampleColors.size <= 1) 0f
                        else it.toFloat() / (sampleColors.size - 1)
                    },
                    start = Offset(
                        90f - kotlin.math.cos(Math.toRadians(style.angle.toDouble())).toFloat() * 90f,
                        50f - kotlin.math.sin(Math.toRadians(style.angle.toDouble())).toFloat() * 50f
                    ),
                    end = Offset(
                        90f + kotlin.math.cos(Math.toRadians(style.angle.toDouble())).toFloat() * 90f,
                        50f + kotlin.math.sin(Math.toRadians(style.angle.toDouble())).toFloat() * 50f
                    ),
                    center = Offset(90f, 50f),
                    width = 180f,
                    height = 100f
                )

                Card(
                    onClick = {
                        selectedGradientStyle = style
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(sampleBrush),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            style.id.substringAfter("_"),
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }
    }
}


        Text(
    "GRADIENT DIRECTION: ${design.gradientAngle.toInt()}°",
    color = Color(0xFF8FEAFF),
    fontWeight = FontWeight.Bold
)

Slider(
    value = design.gradientAngle,
    onValueChange = {
        onDesignChange(
            selectedScreen,
            design.copy(gradientAngle = it)
        )
    },
    valueRange = 0f..360f
)

Text(
    "GRADIENT INTENSITY: ${(design.shading * 100).toInt()}%",
    color = Color(0xFF8FEAFF),
    fontWeight = FontWeight.Bold
)

Slider(
    value = design.shading,
    onValueChange = {
        onDesignChange(
            selectedScreen,
            design.copy(shading = it)
        )
    },
    valueRange = 0f..1f
)


TextButton(
    onClick = {
        showGradientPositions = !showGradientPositions
    }
) {
    Text(
    if (showGradientPositions) {
        "− COLOUR POSITION CONTROL"
    } else {
        "＋ COLOUR POSITION CONTROL"
    },
    color = Color(0xFF8FEAFF),
    fontWeight = FontWeight.Bold
)
}

if (showGradientPositions) {
    liveColors.indices.forEach { index ->
        val position = design.colorPositions.getOrElse(index) {
            if (liveColors.size <= 1) 0f
            else index.toFloat() / (liveColors.size - 1)
        }

        Text(
            "रंग ${index + 1}: ${(position * 100).toInt()}%",
            color = Color.White,
            fontSize = 11.sp
        )

        Slider(
            value = position.coerceIn(0f, 1f),
            onValueChange = { newPosition ->
                val positions = liveColors.indices.map { i ->
                    if (i == index) newPosition
                    else design.colorPositions.getOrElse(i) {
                        if (liveColors.size <= 1) 0f
                        else i.toFloat() / (liveColors.size - 1)
                    }
                }
                onDesignChange(
                    selectedScreen,
                    design.copy(colorPositions = positions)
                )
            },
            valueRange = 0f..1f,
            modifier = Modifier.height(24.dp)
        )
    }
}
        }
        
            selectedGradientStyle?.let { style ->
                val stylePreviewColors = (
    style.colors + manualColors.drop(style.colors.size)
).take(20)

                                val previewPositions = stylePreviewColors.indices.map { index ->
                    design.colorPositions.getOrElse(index) {
                        if (stylePreviewColors.size <= 1) 0f
                        else index.toFloat() / (stylePreviewColors.size - 1)
                    }
                }

                                val previewAngle = Math.toRadians(
                    style.angle.toDouble()
                )
                val previewDx = kotlin.math.cos(previewAngle).toFloat() * 180f
                val previewDy = kotlin.math.sin(previewAngle).toFloat() * 57.5f
                Text(
                    "PREVIEW: ${style.name}",
                    color = Color(0xFF8FEAFF),
                    fontWeight = FontWeight.Bold
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(115.dp)
                        .background(
                            makeGradientBrush(
                                type = style.effect,
                                colors = stylePreviewColors.map { Color(it) },
                                positions = previewPositions,
                                start = Offset(180f - previewDx, 57.5f - previewDy),
                                end = Offset(180f + previewDx, 57.5f + previewDy),
                                center = Offset(180f, 57.5f),
                                width = 360f,
                                height = 115f
                            ),
                            RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        style.name,
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }


Button(
    onClick = {
        onDesignChange(
            selectedScreen,
            design.copy(
                color1 = stylePreviewColors.first(),
                color2 = stylePreviewColors.getOrElse(1) {
                    stylePreviewColors.first()
                },
                colors = stylePreviewColors,
                colorPositions = previewPositions,
                gradientType = style.effect,
                gradientAngle = style.angle,
                depth = style.depth,
                glow = style.glow,
                gradientEnabled = true,
                textGradientEnabled = true
            )
        )
    },
    modifier = Modifier.fillMaxWidth()
) {
    Text("इस Gradient को APPLY करें")
}
        }
        }

        Text(
            "चुनी हुई कैटेगरी: $selectedCategory",
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
        if (selectedCategory != "Gradient" && selectedCategory != "Colors") {
        Text(
    "DESIGN GALLERY — 30 STYLES",
    color = Color(0xFF8FEAFF),
    fontWeight = FontWeight.Bold
)

designPresets
    .filter { it.category == selectedCategory }
    .chunked(5)
    .forEach { presetRow ->

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            presetRow.forEach { preset ->

                Card(
                    onClick = {
                        selectedPreset = preset
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(65.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.Transparent
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.linearGradient(
                                    preset.colors.map { Color(it) }
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            preset.name.substringAfterLast(" "),
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            repeat(5 - presetRow.size) {
                Spacer(
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }

selectedPreset?.let { preset ->

    Text(
        "SELECTED: ${preset.name}",
        color = Color(0xFF8FEAFF),
        fontWeight = FontWeight.Bold
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        preset.colors.map { Color(it) }
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                preset.name,
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

    Button(
        onClick = {
            onDesignChange(
                selectedScreen,
                design.copy(
                    color1 = preset.colors[0],
                    color2 = preset.colors[1],
                    colors = preset.colors,
                    gradientAngle = preset.angle,
                    gradientType = if (
                        selectedCategory == "Gradient" ||
                        selectedCategory == "Metallic Effects"
                    ) {
                        preset.effect
                    } else {
                        design.gradientType
                    },
                    depth = preset.depth,
                    glow = preset.glow,
                       gradientEnabled = if (
                        selectedCategory == "Gradient" ||
                        selectedCategory == "Metallic Effects"
                    ) {
                        true
                    } else {
                        design.gradientEnabled
                    },
                )
            )
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("इस स्क्रीन पर APPLY करें")
    }
}

       if (selectedCategory == "Colors") {
        Text(
            "READY-MADE COLOR GALLERY — 30",
            color = Color(0xFF8FEAFF),
            fontWeight = FontWeight.Bold
        )

        Text(
            "रंग के नमूने को टच करके Preview देखें।",
            color = Color.LightGray,
            fontSize = 12.sp
        )

        colorGallery.chunked(5).forEachIndexed { rowIndex, rowColors ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                rowColors.forEachIndexed { columnIndex, colors ->
                    val number = rowIndex * 5 + columnIndex + 1

                    Card(
                        onClick = {
                            selectedColorPreset = colors
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(55.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.linearGradient(
                                        colors.map { Color(it) }
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "$number",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                repeat(5 - rowColors.size) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }

        selectedColorPreset?.let { colors ->
            Text(
                "COLOR PREVIEW",
                color = Color(0xFF8FEAFF),
                fontWeight = FontWeight.Bold
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(95.dp)
                    .background(
                        Brush.linearGradient(
                            colors.map { Color(it) }
                        ),
                        RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "आपका चुना हुआ रंग",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            Button(
                onClick = {
                    onDesignChange(
                        selectedScreen,
                        design.copy(
                            color1 = colors[0],
                            color2 = colors[1],
                            colors = colors,
                            gradientEnabled = true
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("READY-MADE COLOR APPLY करें")
            }
        }

        Divider(color = Color(0xFF52718A))
        
Text(
    "MANUAL COLOUR STUDIO — ${manualColors.size}/20",
    color = Color(0xFF8FEAFF),
    fontWeight = FontWeight.Bold
)

Text(
    "हर रंग को अलग चुनकर Advanced Picker से बदलें।",
    color = Color.LightGray,
    fontSize = 12.sp
)

Row(
    modifier = Modifier
        .fillMaxWidth()
        .horizontalScroll(rememberScrollState()),
    horizontalArrangement = Arrangement.spacedBy(7.dp)
) {
    manualColors.forEachIndexed { index, value ->
        Card(
            onClick = {
                selectedManualColor = index

                val hsv = FloatArray(3)
                android.graphics.Color.colorToHSV(
                    value.toInt(),
                    hsv
                )

                hue = hsv[0]
                saturation = hsv[1]
                brightness = hsv[2]
                manualColorDialogOpen = true
            },
            modifier = Modifier.size(42.dp),
            shape = RoundedCornerShape(9.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(value)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "${index + 1}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(8.dp)
) {
    TextButton(
        enabled = manualColors.size < 20,
        onClick = {
            val palette = listOf(
                0xFFFF3B5CL,
                0xFFFFB52EL,
                0xFF35D6A0L,
                0xFF398BFFL,
                0xFFA76BFFL
            )
            manualColors = manualColors +
                palette[manualColors.size % palette.size]
            selectedManualColor = manualColors.lastIndex
        },
        modifier = Modifier.weight(1f)
    ) {
        Text("＋ रंग जोड़ें")
    }

    TextButton(
        enabled = manualColors.size > 1,
        onClick = {
            manualColors = manualColors.dropLast(1)
            selectedManualColor =
                selectedManualColor.coerceAtMost(manualColors.lastIndex)
        },
        modifier = Modifier.weight(1f)
    ) {
        Text("− रंग हटाएँ")
    }
}
 Button(
    onClick = {
        val positions = manualColors.indices.map { index ->
            if (manualColors.size <= 1) 0f
            else index.toFloat() / (manualColors.size - 1)
        }

        onDesignChange(
            selectedScreen,
            design.copy(
                color1 = manualColors.first(),
                color2 = manualColors.getOrElse(1) {
                    manualColors.first()
                },
                colors = manualColors,
                                colorPositions = positions,
                gradientEnabled = true
            )
        )
    },
    modifier = Modifier.fillMaxWidth()
) {
    Text("मेरे सभी ${manualColors.size} रंग APPLY करें")
 }
    if (manualColorDialogOpen) {
    val metrics = LocalContext.current.resources.displayMetrics
    val density = metrics.density
    val screenWidthDp = metrics.widthPixels / density
    val screenHeightDp = metrics.heightPixels / density

    val maxPickerWidth = maxOf(
        250f,
        minOf(380f, screenWidthDp - 16f)
    )

    val maxPickerHeight = maxOf(
        300f,
        minOf(600f, screenHeightDp - 80f)
    )

    var pickerX by remember {
        mutableIntStateOf(20)
    }

    var pickerY by remember {
        mutableIntStateOf(100)
    }

    var pickerWidth by remember {
        mutableFloatStateOf(minOf(290f, maxPickerWidth))
    }

    var pickerHeight by remember {
        mutableFloatStateOf(minOf(430f, maxPickerHeight))
    }

    val pickedColor =
        android.graphics.Color.HSVToColor(
            floatArrayOf(hue, saturation, brightness)
        ).toLong() and 0xFFFFFFFFL


    Popup(
        alignment = Alignment.TopStart,
        offset = IntOffset(pickerX, pickerY),
        onDismissRequest = {
            manualColorDialogOpen = false
        }
    ) {
        Card(
            modifier = Modifier
                .width(pickerWidth.dp)
                .height(pickerHeight.dp)
                .border(
                    2.dp,
                    Color(0xFF65DDF5),
                    RoundedCornerShape(18.dp)
                ),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF172B43)
            ),
            elevation = CardDefaults.cardElevation(18.dp)
        ) {
            Column(
    modifier = Modifier
        .fillMaxSize()
        .padding(10.dp)
        .verticalScroll(androidx.compose.foundation.rememberScrollState()),
            ) {

                // DRAG HEADER
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Color(0xFF294761),
                            RoundedCornerShape(10.dp)
                        )
                        .pointerInput(Unit) {
                            detectDragGestures { change, drag ->
                                change.consume()

                                pickerX = (
                                    pickerX + drag.x.toInt()
                                ).coerceIn(
                                    0,
                                    (
                                        metrics.widthPixels -
                                            pickerWidth * density
                                    ).toInt().coerceAtLeast(0)
                                )

                                pickerY = (
                                    pickerY + drag.y.toInt()
                                ).coerceIn(
                                    0,
                                    (
                                        metrics.heightPixels -
                                            pickerHeight * density
                                    ).toInt().coerceAtLeast(0)
                                )
                            }
                        }
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "रंग ${selectedManualColor + 1} चुनें",
                        color = Color.White,
                        modifier = Modifier.weight(1f),
                        fontWeight = FontWeight.Bold
                    )

                    TextButton(
                        onClick = {
                            manualColorDialogOpen = false
                        }
                    ) {
                        Text("✕", color = Color.White)
                    }
                }

                Spacer(Modifier.height(8.dp))

// COLOUR WHEEL: HUE + SATURATION
Canvas(
    modifier = Modifier
        .size(190.dp)
        .pointerInput(Unit) {
            detectTapGestures { point ->
                val dx = point.x - size.width / 2f
                val dy = point.y - size.height / 2f
                val radius = minOf(size.width, size.height) / 2f
                hue = (
                    Math.toDegrees(
                        kotlin.math.atan2(dy.toDouble(), dx.toDouble())
                    ).toFloat() + 360f
                ) % 360f

                saturation = (
                    kotlin.math.sqrt(dx * dx + dy * dy) / radius
                ).coerceIn(0f, 1f)
            }
        }
        .pointerInput(Unit) {
            detectDragGestures { change, _ ->
                change.consume()

                val dx = change.position.x - size.width / 2f
                val dy = change.position.y - size.height / 2f
                val radius = minOf(size.width, size.height) / 2f

                hue = (
                    Math.toDegrees(
                        kotlin.math.atan2(dy.toDouble(), dx.toDouble())
                    ).toFloat() + 360f
                ) % 360f

                saturation = (
                    kotlin.math.sqrt(dx * dx + dy * dy) / radius
                ).coerceIn(0f, 1f)
            }
        }
) {
    val center = Offset(size.width / 2f, size.height / 2f)
    val radius = size.minDimension / 2f

    drawCircle(
        brush = Brush.sweepGradient(
            listOf(
                Color.Red, Color.Yellow, Color.Green,
                Color.Cyan, Color.Blue, Color.Magenta, Color.Red
            ),
            center = center
        ),
        radius = radius,
        center = center
    )

    drawCircle(
        brush = Brush.radialGradient(
            listOf(Color.White, Color.Transparent),
            center = center,
            radius = radius
        ),
        radius = radius,
        center = center
    )

    drawCircle(
        Color.Black,
        radius = 6.dp.toPx(),
        center = Offset(
            center.x + kotlin.math.cos(
                hue * kotlin.math.PI.toFloat() / 180f
            ) * saturation * radius,
            center.y + kotlin.math.sin(
                hue * kotlin.math.PI.toFloat() / 180f
            ) * saturation * radius
        ),
        style = Stroke(2.dp.toPx())
    )
}

                Spacer(Modifier.height(6.dp))

                Text(
                    "रंग की चमक और गहराई",
                    color = Color.White
                )

                Text(
                    "चमक: ${(brightness * 100).toInt()}%",
                    color = Color.LightGray
                )

                Slider(
                    value = brightness,
                    onValueChange = { brightness = it },
                    valueRange = 0f..1f
                )

                
                // LIVE COLOR PREVIEW
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp)
                        .background(
                            Color(pickedColor),
                            RoundedCornerShape(10.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "#${pickedColor.toString(16).uppercase().takeLast(6)}",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }

                // SAVE AND CANCEL
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    TextButton(
                        onClick = {
                            manualColorDialogOpen = false
                        }
                    ) {
                        Text("रद्द करें")
                    }

                                        TextButton(
                        onClick = {
                            val updatedColors =
                                manualColors.toMutableList().also {
                                    it[selectedManualColor] = pickedColor
                                }

                            manualColors = updatedColors

                            val positions = updatedColors.indices.map { index ->
                                if (updatedColors.size <= 1) 0f
                                else index.toFloat() / (updatedColors.size - 1)
                            }

                            onDesignChange(
                                selectedScreen,
                                design.copy(
                                    color1 = updatedColors.first(),
                                    color2 = updatedColors.getOrElse(1) {
                                        updatedColors.first()
                                    },
                                    colors = updatedColors,
                                   colorPositions = positions,
                                    gradientEnabled = true
                                )
                            )

                            manualColorDialogOpen = false
                        }
                    ) {
                        Text("रंग सेव करें")
                    }
                }
                // RESIZE CORNER
                Box(
                    modifier = Modifier
                        .align(Alignment.End)
                        .size(30.dp)
                        .background(
                            Color(0xFF65DDF5),
                            RoundedCornerShape(6.dp)
                        )
                        .pointerInput(Unit) {
                            detectDragGestures { change, drag ->

                                change.consume()

                                pickerWidth = (
                                    pickerWidth + drag.x / density
                                ).coerceIn(
                                    250f,
                                    maxPickerWidth
                                )

                                pickerHeight = (
                                    pickerHeight + drag.y / density
                                ).coerceIn(
                                    300f,
                                    maxPickerHeight
                                )

                                pickerX = pickerX.coerceIn(
                                    0,
                                    (
                                        metrics.widthPixels -
                                            pickerWidth * density
                                    ).toInt().coerceAtLeast(0)
                                )

                                pickerY = pickerY.coerceIn(
                                    0,
                                    (
                                        metrics.heightPixels -
                                            pickerHeight * density
                                    ).toInt().coerceAtLeast(0)
                                )
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "↘",
                        color = Color.Black
                    )
                }
            }
        }
    }
    }


           Divider(color = Color(0xFF52718A))

        Text(
            "किस स्क्रीन का डिजाइन बदलना है?",
            color = Color.LightGray
        )

                Button(
            onClick = { menuExpanded = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                when (selectedScreen) {
                    "home" -> "Home Dashboard"
                    "home_title" -> "Home Title"
                    "home_recent_card" -> "Home Recent Card"
                    "income_card" -> "Income Card"
                    "expense_card" -> "Expense Card"
                    "balance_card" -> "Balance Card"
                    "main_buttons" -> "Main Buttons"
                    "pieces" -> "Pieces Screen"
                    "pieces_title" -> "Pieces Title"
                    "pieces_entry_card" -> "Pieces Entry Card"
                    "pieces_saved_title" -> "Saved Pieces Title"
                    "pieces_rate_card" -> "Pieces Rate Card"
                    "history" -> "History Screen"
                    "history_piece_card" -> "History Piece Card"
                    "history_title" -> "History Title"
                    "history_entry_card" -> "History Entry Card"
                    "settings" -> "Settings Screen"
                    "settings_header" -> "Settings Header"
                    "settings_rate_card" -> "Settings Rate Card"
                    "settings_menu" -> "Settings Menu"
                    "settings_rates_menu" -> "Piece Rates Menu"
                    "settings_design_menu" -> "Design Studio Menu"
                    "settings_gradient_menu" -> "Gradient Studio Menu"
                    "settings_icon" -> "Settings Icon"
                    "clock" -> "Clock"
                    "clock_date" -> "Clock Date"
                    "clock_custom_text" -> "Clock Custom Text"
                    "gradient_window" -> "Gradient Window"
                    else -> selectedScreen
                }
            )
        }

        DropdownMenu(
            expanded = menuExpanded,
            onDismissRequest = { menuExpanded = false }
        ) {
            designScreens.forEach { screen ->
                DropdownMenuItem(
                    text = {
                        Text(
                            when (screen) {
                                "home" -> "Home Dashboard"
                                "home_title" -> "Home Title"
                                "home_recent_card" -> "Home Recent Card"
                                "income_card" -> "Income Card"
                                "expense_card" -> "Expense Card"
                                "balance_card" -> "Balance Card"
                                "main_buttons" -> "Main Buttons"
                                "income_action_button" -> "Income Add Button"
                                "expense_action_button" -> "Expense Add Button"
                                "pieces" -> "Pieces Screen"
                                "pieces_title" -> "Pieces Title"
                                "pieces_entry_card" -> "Pieces Entry Card"
                                "pieces_rate_card" -> "Pieces Rate Card"
                                "pieces_saved_title" -> "Saved Pieces Title"
                                "history" -> "History Screen"
                                "history_piece_card" -> "History Piece Card"
                                "history_entry_card" -> "History Entry Card"
                                "history_title" -> "History Title"
                                "settings" -> "Settings Screen"
                                "settings_header" -> "Settings Header"
                                "settings_rate_card" -> "Settings Rate Card"
                                "settings_menu" -> "Settings Menu"
                                "settings_rates_menu" -> "Piece Rates Menu"
                                "settings_design_menu" -> "Design Studio Menu"
                                "settings_gradient_menu" -> "Gradient Studio Menu"
                                "settings_icon" -> "Settings Icon"
                                "clock" -> "Clock"
                                "clock_date" -> "Clock Date"
                                "clock_custom_text" -> "Clock Custom Text"
                                "gradient_window" -> "Gradient Window"
                                else -> screen
                            }
                        )
                    },
                                        onClick = {
                        selectedScreen = screen
                        onScreenSelected(screen)
                        menuExpanded = false
                    }
                )
            }
        }

Card(
    modifier = Modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(
        containerColor = Color(design.optionCardColor)
    )
) {
    Column(
        modifier = Modifier.padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            "TEXT COLOUR STUDIO",
            color = Color(design.windowTextColor),
            fontWeight = FontWeight.Bold
        )

        Text(
            "शीर्षक का नमूना",
            color = Color(design.titleTextColor),
            fontWeight = FontWeight.Bold
        )

        val textColorOptions = listOf(
            0xFFFFFFFFL, 0xFF000000L, 0xFF17324AL,
            0xFF176B61L, 0xFF263F73L, 0xFF8E24AAL,
            0xFFE53935L, 0xFFFF9800L, 0xFF43A047L,
            0xFF00ACC1L, 0xFFFF4081L, 0xFFFFD600L
        )

        Text("TITLE TEXT COLOR", color = Color(design.windowTextColor))

        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            textColorOptions.forEach { shade ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(28.dp)
                        .background(Color(shade), RoundedCornerShape(6.dp))
                        .border(
                            if (design.titleTextColor == shade) 3.dp else 1.dp,
                            Color.Cyan,
                            RoundedCornerShape(6.dp)
                        )
                        .clickable {
                            onDesignChange(
                                selectedScreen,
                                design.copy(titleTextColor = shade)
                            )
                        }
                )
            }
        }

        Text(
            "छोटे विवरण का नमूना",
            color = Color(design.subtitleTextColor),
            fontSize = 12.sp
        )

        Text("SUBTITLE TEXT COLOR", color = Color(design.windowTextColor))

        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            textColorOptions.forEach { shade ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(28.dp)
                        .background(Color(shade), RoundedCornerShape(6.dp))
                        .border(
                            if (design.subtitleTextColor == shade) 3.dp else 1.dp,
                            Color.Cyan,
                            RoundedCornerShape(6.dp)
                        )
                        .clickable {
                            onDesignChange(
                                selectedScreen,
                                design.copy(subtitleTextColor = shade)
                            )
                        }
                )
            }
        }
    }
}
        
Card(
    modifier = Modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(
        containerColor = Color(design.optionCardColor)
    )
) {
    Column(
        modifier = Modifier.padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val detailColorOptions = listOf(
            0xFFFFFFFFL, 0xFF000000L, 0xFF17324AL,
            0xFF176B61L, 0xFF263F73L, 0xFF8E24AAL,
            0xFFE53935L, 0xFFFF9800L, 0xFF43A047L,
            0xFF00ACC1L, 0xFFFF4081L, 0xFFFFD600L
        )

        Text(
            "बॉक्स के अंदर का टेक्स्ट",
            color = Color(design.bodyTextColor),
            fontWeight = FontWeight.Bold
        )

        Text("BODY TEXT COLOR", color = Color(design.windowTextColor))

        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            detailColorOptions.forEach { shade ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(28.dp)
                        .background(Color(shade), RoundedCornerShape(6.dp))
                        .border(
                            if (design.bodyTextColor == shade) 3.dp else 1.dp,
                            Color.Cyan,
                            RoundedCornerShape(6.dp)
                        )
                        .clickable {
                            onDesignChange(
                                selectedScreen,
                                design.copy(bodyTextColor = shade)
                            )
                        }
                )
            }
        }

        Text(
            "आइकन का नमूना  ₹  ›  ✦",
            color = Color(design.iconColor),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Text("ICON COLOR", color = Color(design.windowTextColor))

        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            detailColorOptions.forEach { shade ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(28.dp)
                        .background(Color(shade), RoundedCornerShape(6.dp))
                        .border(
                            if (design.iconColor == shade) 3.dp else 1.dp,
                            Color.Cyan,
                            RoundedCornerShape(6.dp)
                        )
                        .clickable {
                            onDesignChange(
                                selectedScreen,
                                design.copy(iconColor = shade)
                            )
                        }
                )
            }
        }
    }
    Text(
        "TEXT GLOW  ${design.textGlow.toInt()}",
        color = Color(design.windowTextColor),
        fontWeight = FontWeight.Bold
    )

    Slider(
        value = design.textGlow,
        onValueChange = {
            onDesignChange(
                selectedScreen,
                design.copy(textGlow = it)
            )
        },
        valueRange = 0f..20f
    )

    Text(
        "TEXT 3D DEPTH  ${design.textDepth.toInt()}",
        color = Color(design.windowTextColor),
        fontWeight = FontWeight.Bold
    )

    Slider(
        value = design.textDepth,
        onValueChange = {
            onDesignChange(
                selectedScreen,
                design.copy(textDepth = it)
            )
        },
        valueRange = 0f..8f
    )
    Text(
    "GRADIENT TEXT",
    color = Color(design.windowTextColor),
    fontWeight = FontWeight.Bold
)

Switch(
    checked = design.textGradientEnabled,
    onCheckedChange = {
        onDesignChange(
            selectedScreen,
            design.copy(textGradientEnabled = it)
        )
    }
)
}
    Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(8.dp)
) {
    OutlinedButton(
        onClick = {
            copiedDesign = design
        },
        modifier = Modifier.weight(1f)
    ) {
        Text("COPY DESIGN")
    }

    Button(
        onClick = {
            copiedDesign?.let { copied ->
                onDesignChange(selectedScreen, copied)
            }
        },
        enabled = copiedDesign != null,
        modifier = Modifier.weight(1f)
    ) {
        Text("PASTE DESIGN")
    }
}
        Text(
            "इस स्क्रीन की डिजाइन अलग सेव होती है।",
            color = Color(0xFF8FEAFF),
            fontSize = 12.sp
        )
    }
}
}
}

private fun makeGradientBrush(
    type: String,
    colors: List<Color>,
    positions: List<Float>,
    start: Offset,
    end: Offset,
    center: Offset,
    width: Float,
    height: Float
): Brush {
    val c = colors.ifEmpty {
        listOf(Color.Blue, Color.Cyan, Color.Magenta)
    }
    if (c.size == 1) {
    return androidx.compose.ui.graphics.SolidColor(c.first())
    }

    val directionAngle = kotlin.math.atan2(
        (end.y - start.y) / height.coerceAtLeast(1f),
        (end.x - start.x) / width.coerceAtLeast(1f)
    )

    val angleShift = (
        (directionAngle - Math.PI / 4.0) /
            (2.0 * Math.PI)
    ).toFloat()

        val stops = c.mapIndexed { i, color ->
        val position = if (positions.size == c.size) {
            positions[i]
        } else {
            if (c.size <= 1) 0f
            else i.toFloat() / (c.size - 1)
        }.coerceIn(0f, 1f)

        position to color
    }.sortedBy { it.first }.toTypedArray()

    val angleStops = stops.map { stop ->
        val shifted = (
            (stop.first + angleShift) % 1f + 1f
        ) % 1f

        shifted to stop.second
    }.sortedBy { it.first }.toTypedArray()

    val radius = maxOf(width, height).coerceAtLeast(1f)

    val mirrorStops = (
        stops.map { (it.first * 0.5f) to it.second } +
        stops.reversed().map {
            (1f - it.first * 0.5f) to it.second
        }
    ).sortedBy { it.first }.toTypedArray()

    val angleMirrorStops = (
        angleStops.map { (it.first * 0.5f) to it.second } +
        angleStops.reversed().map {
            (1f - it.first * 0.5f) to it.second
        }
    ).sortedBy { it.first }.toTypedArray()

    val reverseStops = stops.map {
        (1f - it.first) to it.second
    }.sortedBy { it.first }.toTypedArray()

    val angleReverseStops = angleStops.map {
        (1f - it.first) to it.second
    }.sortedBy { it.first }.toTypedArray()

    return when (type) {
        "linear", "diagonal" ->
            Brush.linearGradient(
                colorStops = stops,
                start = start,
                end = end
            )

        "radial" ->
            Brush.radialGradient(
                colorStops = stops,
                center = center,
                radius = radius
            )

        "sweep" ->
            Brush.sweepGradient(
                colorStops = angleStops,
                center = center
            )

        "horizontal" ->
            Brush.linearGradient(
                colorStops = stops,
                start = start,
                end = end
            )

        "vertical" ->
            Brush.linearGradient(
                colorStops = stops,
                start = start,
                end = end
            )

        "mirror" ->
            Brush.linearGradient(
                colorStops = mirrorStops,
                start = start,
                end = end
            )

        "reflected" ->
            Brush.linearGradient(
                colorStops = reverseStops,
                start = start,
                end = end
            )

        "diamond", "crystal" ->
            Brush.radialGradient(
                colorStops = reverseStops,
                center = Offset(width * 0.5f, height * 0.5f),
                radius = radius * 0.72f
            )

        "spiral", "vortex" ->
            Brush.sweepGradient(
                colorStops = angleMirrorStops,
                center = Offset(width * 0.42f, height * 0.55f)
            )

        "mesh" ->
            Brush.radialGradient(
                colorStops = mirrorStops,
                center = Offset(width * 0.72f, height * 0.32f),
                radius = radius * 0.85f
            )

        "aurora", "aurora-glow" ->
            Brush.linearGradient(
                colorStops = reverseStops,
                start = start,
                end = end
            )

        "liquid", "liquid-flow" ->
            Brush.radialGradient(
                colorStops = stops,
                center = Offset(width * 0.3f, height * 0.7f),
                radius = radius * 1.1f
            )

        "prism", "holographic" ->
            Brush.sweepGradient(
                colorStops = angleMirrorStops,
                center = Offset(width * 0.5f, height * 0.4f)
            )

        "multi-stop" ->
            Brush.linearGradient(
                colorStops = stops,
                start = start,
                end = end
            )

        "wave" ->
            Brush.linearGradient(
                colorStops = mirrorStops,
                start = start,
                end = end
            )

        "neon" ->
            Brush.radialGradient(
                colorStops = stops,
                center = Offset(width * 0.5f, height * 0.5f),
                radius = radius * 0.65f
            )

        "galaxy" ->
            Brush.sweepGradient(
                colorStops = angleReverseStops,
                center = Offset(width * 0.35f, height * 0.45f)
            )

        "sunset" ->
            Brush.linearGradient(
                colorStops = stops,
                start = start,
                end = end
            )

        "ocean" ->
            Brush.radialGradient(
                colorStops = reverseStops,
                center = Offset(width * 0.25f, height * 0.75f),
                radius = radius
            )

        "flame" ->
            Brush.linearGradient(
                colorStops = reverseStops,
                start = start,
                end = end
            )

        "rainbow" ->
            Brush.sweepGradient(
                colorStops = angleMirrorStops,
                center = center
            )

                "chrome", "metal-silver", "metal-gold",
        "metal-rose-gold", "metal-chrome", "metal-brushed" ->
            Brush.linearGradient(
                colorStops = stops,
                start = start,
                end = end
            )

        "pearl" ->
            Brush.radialGradient(
                colorStops = stops,
                center = Offset(width * 0.35f, height * 0.3f),
                radius = radius * 0.9f
            )

        "color-burst" ->
            Brush.radialGradient(
                colorStops = mirrorStops,
                center = Offset(width * 0.8f, height * 0.5f),
                radius = radius * 0.7f
            )

        else ->
            Brush.linearGradient(
                colorStops = stops,
                start = start,
                end = end
            )
    }
}
private fun Modifier.designBackground(
    design: ScreenDesign
): Modifier = this.drawWithCache {
    val colors = design.colors
        .take(20)
        .ifEmpty { listOf(0xFF101B2BL) }
        .map { Color(it) }

    val center = Offset(
        size.width / 2f,
        size.height / 2f
    )

    val angle = Math.toRadians(
        design.gradientAngle.toDouble()
    )

    val dx = cos(angle).toFloat() * size.width / 2f
    val dy = sin(angle).toFloat() * size.height / 2f

    val brush = if (design.gradientEnabled) {
        makeGradientBrush(
            type = design.gradientType,
            colors = colors,
            positions = design.colorPositions,
            start = Offset(center.x - dx, center.y - dy),
            end = Offset(center.x + dx, center.y + dy),
            center = center,
            width = size.width,
            height = size.height
        )
    } else {
        androidx.compose.ui.graphics.SolidColor(colors.first())
    }

    onDrawBehind {
        drawRect(brush = brush)
    }
}

@Composable 
private fun GlassCard(
    modifier: Modifier = Modifier,
    design: ScreenDesign = ScreenDesign(),
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(25.dp)
    val enabled = design.enabled

    val glow = design.glow.coerceIn(0f, 1f)
    val depth = if (enabled) {
        design.depth.coerceIn(12f, 30f)
    } else {
        0f
    }
    
    // OFF: keep user's selected colors solid.
    // ON: translucent glass color.
    val cardColors = design.colors.ifEmpty {
        listOf(0xFF263B59L, 0xFF17243D)
    }.map { value ->
        val original = Color(value)
        original.copy(
            alpha = if (enabled) {
                (1f - design.transparency.coerceIn(0f, 1f) * 0.72f)
                    .coerceIn(0.22f, 0.82f)
            } else {
                1f
            }
        )
    }

    val safeColors = if (cardColors.size == 1) {
        listOf(cardColors.first(), cardColors.first())
    } else {
        cardColors
    }

    Column(
        modifier
            .shadow(
                elevation = depth.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.65f),
                spotColor = if (enabled) {
                    Color(0xFF65E8FF).copy(alpha = 0.35f + glow * 0.4f)
                } else {
                    Color.Black.copy(alpha = 0.35f)
                }
            )
            .drawWithCache {
                val corner = CornerRadius(25.dp.toPx())
                val center = Offset(size.width / 2f, size.height / 2f)

                val angle = Math.toRadians(
                    design.gradientAngle.toDouble()
                )

                val dx = kotlin.math.cos(angle).toFloat() * size.width / 2f
                val dy = kotlin.math.sin(angle).toFloat() * size.height / 2f

                val baseBrush = makeGradientBrush(
                    type = design.gradientType,
                    colors = safeColors,
                    start = Offset(center.x - dx, center.y - dy),
                    positions = design.colorPositions,
                    end = Offset(center.x + dx, center.y + dy),
                    center = center,
                    width = size.width,
                    height = size.height
                )

                val darkSide = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF020817).copy(alpha = 0.85f),
                        Color(0xFF101C35).copy(alpha = 0.95f),
                        Color(0xFF020817).copy(alpha = 0.9f)
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(size.width, size.height)
                )

                val topLight = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = if (enabled) 0.82f else 0.16f),
                        Color.White.copy(alpha = if (enabled) 0.28f else 0.04f),
                        Color.Transparent
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(size.width * 0.9f, size.height * 0.65f)
                )

                val bottomShade = Brush.linearGradient(
                    colors = listOf(
                        Color.Transparent,
                        Color.Black.copy(alpha = if (enabled) (0.08f + design.shading * 0.65f) else 0.12f)
                    ),
                    start = Offset(0f, size.height * 0.45f),
                    end = Offset(size.width, size.height)
                )

                val glassEdge = Brush.sweepGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.95f),
                        Color(0xFF55E9FF).copy(alpha = 0.9f),
                        Color(0xFF9A7CFF).copy(alpha = 0.85f),
                        Color.White.copy(alpha = 0.95f)
                    ),
                    center = center
                )

                val innerEdge = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.85f),
                        Color.White.copy(alpha = 0.08f),
                        Color.Black.copy(alpha = 0.55f)
                    ),
                    start = Offset.Zero,
                    end = Offset(size.width, size.height)
                )

                val reflection = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.62f),
                        Color.White.copy(alpha = 0.20f),
                        Color.Transparent
                    ),
                    start = Offset(8.dp.toPx(), 2.dp.toPx()),
                    end = Offset(size.width * 0.75f, size.height * 0.35f)
                )

                onDrawBehind {
                    if (enabled) {
                        // Deep 3D body underneath the glass face.
                        drawRoundRect(
                            brush = darkSide,
                            topLeft = Offset(0f, 7.dp.toPx()),
                            size = size,
                            cornerRadius = corner
                        )
                    }

                                        // Main face.
                    drawRoundRect(
                        brush = if (design.gradientEnabled) {
                            baseBrush
                            
} else {
    androidx.compose.ui.graphics.SolidColor(safeColors.first())
},

                        cornerRadius = corner
                    )
                                        if (
                        design.gradientEnabled &&
                        design.gradientType == "metal-brushed"
                    ) {
                        val stripeGap = 5.dp.toPx().coerceAtLeast(1f)
                        var stripeY = stripeGap
                        var stripeIndex = 0

                        while (stripeY < size.height) {
                            drawLine(
                                color = if (stripeIndex % 2 == 0) {
                                    Color.White.copy(alpha = 0.20f)
                                } else {
                                    Color.Black.copy(alpha = 0.12f)
                                },
                                start = Offset(0f, stripeY),
                                end = Offset(size.width, stripeY),
                                strokeWidth = 0.7.dp.toPx()
                            )
                            stripeY += stripeGap
                            stripeIndex++
                        }
                    }
                            val metalType = if (design.gradientEnabled) {
                        design.gradientType
                    } else {
                        ""
                    }

                    if (metalType in listOf(
                            "metal-silver",
                            "metal-gold",
                            "metal-rose-gold",
                            "metal-chrome"
                        )
                    ) {
                        val shineColor = when (metalType) {
                            "metal-gold" -> Color(0xFFFFE7A0)
                            "metal-rose-gold" -> Color(0xFFFFC5C8)
                            "metal-chrome" -> Color.White
                            else -> Color(0xFFEAF4FF)
                        }

                        drawRoundRect(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    shineColor.copy(alpha = 0.16f),
                                    Color.White.copy(alpha = 0.48f),
                                    shineColor.copy(alpha = 0.18f),
                                    Color.Transparent
                                ),
                                start = Offset(size.width * 0.12f, 0f),
                                end = Offset(size.width * 0.88f, size.height)
                            ),
                            cornerRadius = corner
                        )
                    }     

                   // Mesh effect: angle-controlled glowing color fields.
if (design.gradientEnabled && design.gradientType == "mesh") {
    val meshRadius = size.minDimension * 0.65f
    val meshRotation = Math.toRadians(
        (design.gradientAngle - 45f).toDouble()
    )
    val meshCos = kotlin.math.cos(meshRotation).toFloat()
    val meshSin = kotlin.math.sin(meshRotation).toFloat()

    val originalMeshPoints = listOf(
        Offset(size.width * 0.22f, size.height * 0.30f),
        Offset(size.width * 0.72f, size.height * 0.28f),
        Offset(size.width * 0.50f, size.height * 0.78f)
    )

    val meshPoints = originalMeshPoints.map { point ->
        val dx = point.x - center.x
        val dy = point.y - center.y

        Offset(
            center.x + dx * meshCos - dy * meshSin,
            center.y + dx * meshSin + dy * meshCos
        )
    }

    meshPoints.forEachIndexed { index, point ->
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    safeColors[index % safeColors.size].copy(alpha = 0.55f),
                    Color.Transparent
                ),
                center = point,
                radius = meshRadius
            ),
            radius = meshRadius,
            center = point
        )
    }
}
                  // Spiral effect: angle-controlled colorful curved path.
if (design.gradientEnabled && design.gradientType == "spiral") {
    val spiralCenter = Offset(
        size.width / 2f,
        size.height / 2f
    )

    val rotation = Math.toRadians(
        (design.gradientAngle - 45f).toDouble()
    )
    val rotationCos = kotlin.math.cos(rotation).toFloat()
    val rotationSin = kotlin.math.sin(rotation).toFloat()

    var previousPoint = spiralCenter

    for (step in 1..120) {
        val spiralTheta = step * 0.16f
        val distance = size.minDimension *
            (0.04f + step / 120f * 0.42f)

        val localX =
            kotlin.math.cos(spiralTheta.toDouble()).toFloat() * distance
        val localY =
            kotlin.math.sin(spiralTheta.toDouble()).toFloat() *
            distance * 0.65f

        val currentPoint = Offset(
            spiralCenter.x +
                localX * rotationCos - localY * rotationSin,
            spiralCenter.y +
                localX * rotationSin + localY * rotationCos
        )

        drawLine(
            color = safeColors[step % safeColors.size]
                .copy(alpha = 0.75f),
            start = previousPoint,
            end = currentPoint,
            strokeWidth = size.minDimension * 0.012f
        )

        previousPoint = currentPoint
    }
}
                  
            // Aurora Glow: angle-controlled flowing light.
if (
    design.gradientEnabled &&
    (design.gradientType == "aurora" ||
     design.gradientType == "aurora-glow")
) {
    val auroraColors = safeColors

    rotate(
        degrees = design.gradientAngle - 45f,
        pivot = center
    ) {
        for (index in 0..2) {
            val auroraBrush = Brush.linearGradient(
                colors = listOf(
                    Color.Transparent,
                    auroraColors[index % auroraColors.size]
                        .copy(alpha = 0.48f),
                    Color.Transparent
                ),
                start = Offset(
                    size.width * (index * 0.25f),
                    size.height
                ),
                end = Offset(
                    size.width * (0.45f + index * 0.2f),
                    0f
                )
            )

            drawRoundRect(
                brush = auroraBrush,
                topLeft = Offset(
                    size.width * (index * 0.08f),
                    size.height * (index * 0.12f)
                ),
                size = androidx.compose.ui.geometry.Size(
                    size.width * 0.85f,
                    size.height * 0.76f
                ),
                cornerRadius = corner
            )
        }
    }
}// Liquid Flow: angle-controlled colorful liquid waves.
if (design.gradientEnabled && design.gradientType == "liquid-flow") {
    rotate(
        degrees = design.gradientAngle - 45f,
        pivot = center
    ) {
        for (index in 0..3) {
            val liquidColor =
                safeColors[index % safeColors.size]

            drawOval(
                brush = Brush.radialGradient(
                    colors = listOf(
                        liquidColor.copy(alpha = 0.72f),
                        liquidColor.copy(alpha = 0.18f),
                        Color.Transparent
                    ),
                    center = Offset(
                        size.width * (0.18f + index * 0.22f),
                        size.height * (0.30f + (index % 2) * 0.35f)
                    ),
                    radius = size.minDimension * 0.62f
                ),
                topLeft = Offset(
                    size.width * (index * 0.12f),
                    size.height * (index % 2) * 0.18f
                ),
                size = androidx.compose.ui.geometry.Size(
                    size.width * 0.72f,
                    size.height * 0.72f
                )
            )
        }
    }
}
                    if (enabled) {
                        // Light and dark depth.
                        drawRoundRect(
                            brush = topLight,
                            cornerRadius = corner
                        )

                        drawRoundRect(
                            brush = bottomShade,
                            cornerRadius = corner
                        )

                        // Bright outer glass rim.
                        drawRoundRect(
                            brush = glassEdge,
                            cornerRadius = corner,
                            style = androidx.compose.ui.graphics.drawscope.Stroke(
                                width = 3.dp.toPx()
                            )
                        )

                        // Inner bevel.
                        drawRoundRect(
                            brush = innerEdge,
                            topLeft = Offset(2.dp.toPx(), 2.dp.toPx()),
                            size = androidx.compose.ui.geometry.Size(
                                size.width - 4.dp.toPx(),
                                size.height - 4.dp.toPx()
                            ),
                            cornerRadius = CornerRadius(23.dp.toPx()),
                            style = androidx.compose.ui.graphics.drawscope.Stroke(
                                width = 1.5.dp.toPx()
                            )
                        )

                        // Glossy reflection.
                        drawRoundRect(
                            brush = reflection,
                            topLeft = Offset(5.dp.toPx(), 4.dp.toPx()),
                            size = androidx.compose.ui.geometry.Size(
                                size.width - 10.dp.toPx(),
                                size.height * 0.38f
                            ),
                            cornerRadius = CornerRadius(21.dp.toPx())
                        )
                    }
                }
            }
            .border(
    width = if (enabled) 1.8.dp else 0.dp,
    color = Color.Transparent,
    shape = shape
)
            .padding(16.dp),
                                content = {
                    CompositionLocalProvider(
                        LocalContentColor provides Color(design.iconColor),
                        LocalTextStyle provides LocalTextStyle.current.copy(
                            brush = if (design.textGradientEnabled) {
                                Brush.linearGradient(
                                    colorStops = safeColors.mapIndexed { index, shade ->
                                        Pair(
                                            (
                                                design.colorPositions.getOrNull(index)
                                                    ?: index.toFloat() / (safeColors.size - 1).coerceAtLeast(1)
                                            ).coerceIn(0f, 1f),
                                            shade
                                        )
                                    }.toTypedArray(),
                                    start = Offset.Zero,
                                    end = Offset(
                                        kotlin.math.cos(Math.toRadians(design.gradientAngle.toDouble())).toFloat() * 1000f,
                                        kotlin.math.sin(Math.toRadians(design.gradientAngle.toDouble())).toFloat() * 1000f
                                    )
                                )
                            } else {
                                null
                            },
                            shadow = if (design.textGlow > 0f || design.textDepth > 0f) {
                                androidx.compose.ui.graphics.Shadow(
                                    color = Color(design.iconColor).copy(
                                        alpha = (design.textGlow / 20f).coerceIn(0f, 1f)
                                    ),
                                    offset = Offset(design.textDepth, design.textDepth),
                                    blurRadius = design.textGlow
                                )
                            } else {
                                null
                            }
                        )
                    ) {
                        content()
                 }
            }
    )
}

@Composable
private fun HistoryStyledCard(
    style: HistoryCardStyle,
    screenDesign: ScreenDesign? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(style.cornerRadius.dp)
    val defaultDesign = ScreenDesign()

    val hasMasterCustomization = screenDesign != null &&
        (
            screenDesign.colors != defaultDesign.colors ||
            screenDesign.gradientAngle != defaultDesign.gradientAngle ||
            screenDesign.gradientType != defaultDesign.gradientType ||
            screenDesign.colorPositions != defaultDesign.colorPositions ||
            screenDesign.windowBackgroundColor != defaultDesign.windowBackgroundColor
        )

    val masterColors = screenDesign?.colors
        ?.take(20)
        ?.map { Color(it) }
        ?.ifEmpty { listOf(Color(style.backgroundColor)) }
        ?: emptyList()

    val textColors = if (masterColors.size == 1) {
        listOf(masterColors.first(), masterColors.first())
    } else {
        masterColors
    }

val textBrush = if (screenDesign?.textGradientEnabled == true) {
        Brush.linearGradient(
            colorStops = textColors.mapIndexed { index, color ->
                val position = (
                    screenDesign.colorPositions.getOrNull(index)
                        ?: index.toFloat() /
                            (textColors.size - 1).coerceAtLeast(1)
                ).coerceIn(0f, 1f)

                position to color
            }.toTypedArray(),
            start = Offset.Zero,
            end = Offset(
                kotlin.math.cos(
                    Math.toRadians(screenDesign.gradientAngle.toDouble())
                ).toFloat() * 1000f,
                kotlin.math.sin(
                    Math.toRadians(screenDesign.gradientAngle.toDouble())
                ).toFloat() * 1000f
            )
        )
    } else {
        null
    }

    val textShadow = if (
        screenDesign != null &&
        (screenDesign.textGlow > 0f || screenDesign.textDepth > 0f)
    ) {
        androidx.compose.ui.graphics.Shadow(
            color = Color(screenDesign.iconColor).copy(
                alpha = (screenDesign.textGlow / 20f).coerceIn(0f, 1f)
            ),
            offset = Offset(
                screenDesign.textDepth,
                screenDesign.textDepth
            ),
            blurRadius = screenDesign.textGlow
        )
    } else {
        null
    }

    Column(
        modifier = Modifier
            .fillMaxWidth(
                (style.widthPercent / 100f).coerceIn(0.1f, 1f)
            )
            .then(
                if (style.heightDp > 0f) {
                    Modifier.heightIn(min = style.heightDp.dp)
                } else {
                    Modifier
                }
            )
            .shadow(8.dp, shape)
            .drawWithCache {
                val useMasterGradient =
                    screenDesign?.gradientEnabled == true

                val useMasterSolid =
                    !useMasterGradient && hasMasterCustomization

                val oldColors = style.gradientColors
                    .take(5)
                    .ifEmpty { listOf(style.backgroundColor) }
                    .map { Color(it) }

                val activeColors = when {
                    useMasterGradient -> masterColors
                    useMasterSolid -> listOf(
                        Color(
                            if (
                                screenDesign!!.windowBackgroundColor !=
                                defaultDesign.windowBackgroundColor
                            ) {
                                screenDesign.windowBackgroundColor
                            } else {
                                screenDesign.colors.firstOrNull()
                                    ?: style.backgroundColor
                            }
                        )
                    )
                    else -> oldColors
                }

                val angle = Math.toRadians(
                    (
                        if (useMasterGradient) {
                            screenDesign!!.gradientAngle
                        } else {
                            style.gradientAngle
                        }
                    ).toDouble()
                )

                val center = Offset(
                    size.width / 2f,
                    size.height / 2f
                )

                val dx = kotlin.math.cos(angle).toFloat() *
                    size.width / 2f

                val dy = kotlin.math.sin(angle).toFloat() *
                    size.height / 2f

                val positions = if (useMasterGradient) {
                    screenDesign!!.colorPositions
                } else {
                    activeColors.indices.map {
                        if (activeColors.size <= 1) 0f
                        else it.toFloat() / (activeColors.size - 1)
                    }
                }

                val brush = makeGradientBrush(
                    type = if (useMasterGradient) {
                        screenDesign!!.gradientType
                    } else {
                        "linear"
                    },
                    colors = activeColors,
                    positions = positions,
                    start = Offset(center.x - dx, center.y - dy),
                    end = Offset(center.x + dx, center.y + dy),
                    center = center,
                    width = size.width,
                    height = size.height
                )

                onDrawBehind {
                    drawRoundRect(
                        brush = brush,
                        cornerRadius = CornerRadius(
                            style.cornerRadius.dp.toPx()
                        )
                    )
                                        if (
                        useMasterGradient &&
                        screenDesign!!.gradientType == "metal-brushed"
                    ) {
                        val stripeGap = 5.dp.toPx().coerceAtLeast(1f)
                        var stripeY = stripeGap
                        var stripeIndex = 0

                        while (stripeY < size.height) {
                            drawLine(
                                color = if (stripeIndex % 2 == 0) {
                                    Color.White.copy(alpha = 0.20f)
                                } else {
                                    Color.Black.copy(alpha = 0.12f)
                                },
                                start = Offset(0f, stripeY),
                                end = Offset(size.width, stripeY),
                                strokeWidth = 0.7.dp.toPx()
                            )
                            stripeY += stripeGap
                            stripeIndex++
                        }
                                        }
                                                            val metalType = if (useMasterGradient) {
                        screenDesign!!.gradientType
                    } else {
                        ""
                    }

                    if (metalType in listOf(
                            "metal-silver",
                            "metal-gold",
                            "metal-rose-gold",
                            "metal-chrome"
                        )
                    ) {
                        val shineColor = when (metalType) {
                            "metal-gold" -> Color(0xFFFFE7A0)
                            "metal-rose-gold" -> Color(0xFFFFC5C8)
                            "metal-chrome" -> Color.White
                            else -> Color(0xFFEAF4FF)
                        }

                        drawRoundRect(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    shineColor.copy(alpha = 0.16f),
                                    Color.White.copy(alpha = 0.48f),
                                    shineColor.copy(alpha = 0.18f),
                                    Color.Transparent
                                ),
                                start = Offset(size.width * 0.12f, 0f),
                                end = Offset(size.width * 0.88f, size.height)
                            ),
                            cornerRadius = CornerRadius(
                                style.cornerRadius.dp.toPx()
                            )
                        )
                    }
                                        if (useMasterGradient) {
                        val effectType = screenDesign!!.gradientType
                        val effectColors = activeColors
                        val effectAngle = screenDesign.gradientAngle

                        // Mesh color fields
                        if (effectType == "mesh") {
                            val radius = size.minDimension * 0.65f
                            val points = listOf(
                                Offset(size.width * 0.22f, size.height * 0.30f),
                                Offset(size.width * 0.72f, size.height * 0.28f),
                                Offset(size.width * 0.50f, size.height * 0.78f)
                            )
                            points.forEachIndexed { index, point ->
                                drawCircle(
                                    brush = Brush.radialGradient(
                                        colors = listOf(
                                            effectColors[index % effectColors.size]
                                                .copy(alpha = 0.55f),
                                            Color.Transparent
                                        ),
                                        center = point,
                                        radius = radius
                                    ),
                                    radius = radius,
                                    center = point
                                )
                            }
                        }

                        // Spiral color path
                        if (effectType == "spiral") {
                            val spiralCenter = center
                            var previousPoint = spiralCenter
                            val rotation = Math.toRadians(
                                (effectAngle - 45f).toDouble()
                            )
                            val cosR = kotlin.math.cos(rotation).toFloat()
                            val sinR = kotlin.math.sin(rotation).toFloat()

                            for (step in 1..100) {
                                val theta = step * 0.16f
                                val distance = size.minDimension *
                                    (0.04f + step / 100f * 0.42f)
                                val x = kotlin.math.cos(theta.toDouble()).toFloat() * distance
                                val y = kotlin.math.sin(theta.toDouble()).toFloat() *
                                    distance * 0.65f
                                val point = Offset(
                                    center.x + x * cosR - y * sinR,
                                    center.y + x * sinR + y * cosR
                                )
                                drawLine(
                                    color = effectColors[step % effectColors.size]
                                        .copy(alpha = 0.75f),
                                    start = previousPoint,
                                    end = point,
                                    strokeWidth = size.minDimension * 0.012f
                                )
                                previousPoint = point
                            }
                        }

                        // Aurora glow
                        if (effectType == "aurora" ||
                            effectType == "aurora-glow"
                        ) {
                            rotate(
                                degrees = effectAngle - 45f,
                                pivot = center
                            ) {
                                for (index in 0..2) {
                                    drawRoundRect(
                                        brush = Brush.linearGradient(
                                            colors = listOf(
                                                Color.Transparent,
                                                effectColors[index % effectColors.size]
                                                    .copy(alpha = 0.48f),
                                                Color.Transparent
                                            ),
                                            start = Offset(
                                                size.width * index * 0.25f,
                                                size.height
                                            ),
                                            end = Offset(
                                                size.width * (0.45f + index * 0.2f),
                                                0f
                                            )
                                        ),
                                        topLeft = Offset(
                                            size.width * index * 0.08f,
                                            size.height * index * 0.12f
                                        ),
                                        size = androidx.compose.ui.geometry.Size(
                                            size.width * 0.85f,
                                            size.height * 0.76f
                                        ),
                                        cornerRadius = CornerRadius(
                                            style.cornerRadius.dp.toPx()
                                        )
                                    )
                                }
                            }
                        }

                        // Liquid Flow
                        if (effectType == "liquid-flow") {
                            rotate(
                                degrees = effectAngle - 45f,
                                pivot = center
                            ) {
                                for (index in 0..3) {
                                    val liquidColor =
                                        effectColors[index % effectColors.size]
                                    drawOval(
                                        brush = Brush.radialGradient(
                                            colors = listOf(
                                                liquidColor.copy(alpha = 0.72f),
                                                liquidColor.copy(alpha = 0.18f),
                                                Color.Transparent
                                            ),
                                            center = Offset(
                                                size.width * (0.18f + index * 0.22f),
                                                size.height * (0.30f + (index % 2) * 0.35f)
                                            ),
                                            radius = size.minDimension * 0.62f
                                        ),
                                        topLeft = Offset(
                                            size.width * index * 0.12f,
                                            size.height * (index % 2) * 0.18f
                                        ),
                                        size = androidx.compose.ui.geometry.Size(
                                            size.width * 0.72f,
                                            size.height * 0.72f
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
            .border(
                style.borderWidth.dp,
                Color(style.borderColor),
                shape
            )
            .padding(
                horizontal = style.horizontalPadding.dp,
                vertical = style.verticalPadding.dp
            ),
        content = {
            CompositionLocalProvider(
                LocalContentColor provides (
                    screenDesign?.iconColor?.let { Color(it) }
                        ?: Color.Unspecified
                ),
                LocalTextStyle provides LocalTextStyle.current.copy(
                    brush = textBrush,
                    shadow = textShadow
                )
            ) {
                content()
            }
        }
    )
}


private fun now(): String {
    return SimpleDateFormat(
        "dd MMM yyyy, hh:mm a",
        Locale.getDefault()
    ).format(Date())
}

private fun money(value: Double): String {
    return String.format(Locale.US, "%,.2f", value)
}

private fun savePiecePhoto(
    context: android.content.Context,
    bitmap: Bitmap?,
    uri: Uri?
): String {
    return try {
        val file = File(
            context.filesDir,
            "piece_${System.currentTimeMillis()}.jpg"
        )

        if (bitmap != null) {
            FileOutputStream(file).use { output ->
                bitmap.compress(
                    Bitmap.CompressFormat.JPEG,
                    92,
                    output
                )
            }
        } else if (uri != null) {
            val input = context.contentResolver.openInputStream(uri)
                ?: return ""

            input.use { source ->
                FileOutputStream(file).use { output ->
                    source.copyTo(output)
                }
            }
        } else {
            return ""
        }

        file.absolutePath
    } catch (_: Exception) {
        ""
    }
}

private fun loadEntries(
    p: android.content.SharedPreferences
): List<Entry> {
    return try {
        val a = JSONArray(
            p.getString("entries", "[]")
        )

        (0 until a.length()).map {
            val o = a.getJSONObject(it)

            Entry(
                o.getString("title"),
                o.getDouble("amount"),
                o.getBoolean("income"),
                o.getString("time")
            )
        }
    } catch (_: Exception) {
        emptyList()
    }
}

private fun saveEntries(
    p: android.content.SharedPreferences,
    list: List<Entry>
) {
    val a = JSONArray()

    list.forEach {
        a.put(
            JSONObject()
                .put("title", it.title)
                .put("amount", it.amount)
                .put("income", it.income)
                .put("time", it.time)
        )
    }

    p.edit()
        .putString("entries", a.toString())
        .apply()
}

private fun loadRates(
    p: android.content.SharedPreferences
): List<PieceRate> {
    return try {
        val a = JSONArray(
            p.getString("piece_rates", "[]")
        )

        (0 until a.length()).map {
            val o = a.getJSONObject(it)

            PieceRate(
                o.getString("name"),
                o.getDouble("rate")
            )
        }
    } catch (_: Exception) {
        emptyList()
    }
}

private fun saveRates(
    p: android.content.SharedPreferences,
    list: List<PieceRate>
) {
    val a = JSONArray()

    list.forEach {
        a.put(
            JSONObject()
                .put("name", it.name)
                .put("rate", it.rate)
        )
    }

    p.edit()
        .putString("piece_rates", a.toString())
        .apply()
}

private fun loadPieces(
    p: android.content.SharedPreferences
): List<PieceRecord> {
    return try {
        val a = JSONArray(
            p.getString("piece_records", "[]")
        )

        (0 until a.length()).map {
            val o = a.getJSONObject(it)

            PieceRecord(
    o.getString("name"),
    o.optDouble("rate", 0.0),
    o.getInt("quantity"),
    o.optDouble("total", 0.0),
    o.getString("time"),
    o.optString("photoPath", ""),
    o.optBoolean("hasRate", true)
)
        } 
    } catch (_: Exception) {
        emptyList()
    }
}

private fun savePieces(
    p: android.content.SharedPreferences,
    list: List<PieceRecord>
) {
    val a = JSONArray()

    list.forEach {
        a.put(
            JSONObject()
    .put("name", it.name)
    .put("rate", it.rate)
    .put("quantity", it.quantity)
    .put("total", it.total)
    .put("time", it.time)
    .put("photoPath", it.photoPath)
    .put("hasRate", it.hasRate)
        )
    }

    p.edit()
        .putString("piece_records", a.toString())
        .apply()
}


private fun loadDesigns(
    prefs: android.content.SharedPreferences
): Map<String, ScreenDesign> {

    val json = JSONObject(
        prefs.getString("screen_designs", "{}") ?: "{}"
    )

    val allDesignKeys = LinkedHashSet<String>().apply {
        addAll(designScreens)

        val savedKeys = json.keys()
        while (savedKeys.hasNext()) {
            add(savedKeys.next())
        }
    }

    return allDesignKeys.associateWith { screen ->
        val defaultDesign = defaultDesignFor(screen)
        val item = json.optJSONObject(screen)

        if (item == null) {
            defaultDesign
        } else {
            val savedColors = item.optJSONArray("colors")

            val storedColors = savedColors?.let { array ->
                (0 until array.length())
                    .map { array.optLong(it) }
                    .take(20)
            }?.takeIf { it.isNotEmpty() }
                ?: listOf(
                    item.optLong("color1", defaultDesign.color1),
                    item.optLong("color2", defaultDesign.color2)
                )

val oldDefaultPalette = listOf(
    0xFF4D8CA6L,
    0xFF334270L
)

val previousDefaultPalette = when (screen) {
    "home" -> listOf(0xFF163B5CL, 0xFF245B78L, 0xFF347C8EL)
    "history" -> listOf(0xFF342B62L, 0xFF51427FL, 0xFF765B9CL)
    "settings" -> listOf(0xFFEDE5F9L, 0xFFDCD0F0L, 0xFFCFC1E9L)
    "pieces" -> listOf(0xFFE8F5FBL, 0xFFD7EDF6L, 0xFFC7E5F0L)
    "income_card", "income_action_button" ->
        listOf(0xFFDDF5E9L, 0xFFBDEBD2L, 0xFFA5DFC1L)
    "expense_card", "expense_action_button" ->
        listOf(0xFFFFF0E4L, 0xFFFFDEC8L, 0xFFFFD0B0L)
    "balance_card" -> listOf(0xFFDDF5F4L, 0xFFC2EAE8L, 0xFFA8DEDBL)
    "pieces_title" -> listOf(0xFFDDF0FBL, 0xFFC8E5F5L)
    "pieces_entry_card", "pieces_rate_card" ->
        listOf(0xFFE9F6FBL, 0xFFD7EDF5L)
    "pieces_saved_title" -> listOf(0xFFF0E8FBL, 0xFFE2D5F5L)
    "history_piece_card", "history_entry_card" ->
        listOf(0xFFE9E7F8L, 0xFFDCD9F1L)
    "history_title" -> listOf(0xFFE5E0F8L, 0xFFD4C9F0L)
    "main_buttons" -> listOf(0xFF244B70L, 0xFF34769AL)
    "entry_dialog" -> listOf(0xFFE8F4F9L, 0xFFD8EAF3L)
    else -> listOf(0xFFE8F2F8L, 0xFFD7E8F2L)
}

val isOldDefault =
    storedColors == oldDefaultPalette ||
    storedColors == previousDefaultPalette

            val colorList = if (isOldDefault) {
                defaultDesign.colors
            } else {
                storedColors
            }

            val savedPositions =
                item.optJSONArray("colorPositions")?.let { array ->
                    (0 until array.length())
                        .map { array.optDouble(it).toFloat() }
                        .take(20)
                }

            val positions =
                savedPositions?.takeIf {
                    it.size == colorList.size
                } ?: colorList.indices.map { index ->
                    if (colorList.size <= 1) 0f
                    else index.toFloat() / (colorList.size - 1)
                }

            ScreenDesign(
                enabled = item.optBoolean(
                    "enabled",
                    defaultDesign.enabled
                ),
                gradientEnabled = item.optBoolean(
                    "gradientEnabled",
                    defaultDesign.gradientEnabled
                ) || isOldDefault,
                color1 = if (isOldDefault) {
                    defaultDesign.color1
                } else {
                    item.optLong("color1", defaultDesign.color1)
                },
                color2 = if (isOldDefault) {
                    defaultDesign.color2
                } else {
                    item.optLong("color2", defaultDesign.color2)
                },
                colors = colorList,
                transparency = item.optDouble(
                    "transparency", 0.65
                ).toFloat(),
                depth = item.optDouble(
                    "depth", 12.0
                ).toFloat(),
                glow = item.optDouble("glow", 0.5).toFloat(),
                gradientAngle = item.optDouble(
                    "gradientAngle", 45.0
                ).toFloat(),
                gradientType = item.optString(
                    "gradientType",
                    defaultDesign.gradientType
                ),
                shading = item.optDouble(
                    "shading", 0.35
                ).toFloat(),
                colorPositions = positions,
                windowBackgroundColor = item.optLong(
                    "windowBackgroundColor",
                    defaultDesign.windowBackgroundColor
                ).let {
                    if (it == 0xFF102B40L) {
                        defaultDesign.windowBackgroundColor
                    } else it
                },
                windowTextColor = item.optLong(
                    "windowTextColor",
                    defaultDesign.windowTextColor
                ),
                windowSecondaryTextColor = item.optLong(
                    "windowSecondaryTextColor",
                    defaultDesign.windowSecondaryTextColor
                ),
                optionCardColor = item.optLong(
                    "optionCardColor",
                    defaultDesign.optionCardColor
                ),
                optionTextColor = item.optLong(
                    "optionTextColor",
                    defaultDesign.optionTextColor
                ),
                titleTextColor = item.optLong(
                    "titleTextColor",
                    defaultDesign.titleTextColor
                ).let {
                    if (it == 0xFF17324AL) {
                        defaultDesign.titleTextColor
                    } else it
                },
                subtitleTextColor = item.optLong(
                    "subtitleTextColor",
                    defaultDesign.subtitleTextColor
                ).let {
                    if (it == 0xFF808080L) {
                        defaultDesign.subtitleTextColor
                    } else it
                },
                bodyTextColor = item.optLong(
                    "bodyTextColor",
                    defaultDesign.bodyTextColor
                ).let {
                    if (it == 0xFF17324AL) {
                        defaultDesign.bodyTextColor
                    } else it
                },
                iconColor = item.optLong(
                    "iconColor",
                    defaultDesign.iconColor
                ).let {
                    if (it == 0xFF176B61L) {
                        defaultDesign.iconColor
                    } else it
                },
                textGradientEnabled = item.optBoolean(
                    "textGradientEnabled", false
                ),
                textGlow = item.optDouble(
                    "textGlow", 0.0
                ).toFloat(),
                textDepth = item.optDouble(
                    "textDepth", 0.0
                ).toFloat(),
                windowOverlayAlpha = item.optDouble(
                    "windowOverlayAlpha", 0.35
                ).toFloat()
            )
        }
    }
}

private fun saveDesigns(
    prefs: android.content.SharedPreferences,
    designs: Map<String, ScreenDesign>
) {
    val json = JSONObject()

    designs.forEach { (screen, design) ->
        val item = JSONObject()
        val colorArray = JSONArray()

        design.colors.take(20).forEach { color ->
            colorArray.put(color)
        }
val positionArray = JSONArray()

design.colorPositions.take(20).forEach { position ->
    positionArray.put(position.toDouble())
}
        item.put("enabled", design.enabled)
        item.put("gradientEnabled", design.gradientEnabled)
        item.put("color1", design.color1)
        item.put("color2", design.color2)
        item.put("colors", colorArray)
        item.put("transparency", design.transparency)
        item.put("depth", design.depth)
        item.put("glow", design.glow)
        item.put("gradientAngle", design.gradientAngle)
item.put("gradientType", design.gradientType)
item.put("shading", design.shading)
item.put("colorPositions", positionArray)
        item.put("windowBackgroundColor", design.windowBackgroundColor)
        item.put("windowTextColor", design.windowTextColor)
        item.put("windowSecondaryTextColor", design.windowSecondaryTextColor)
        item.put("optionCardColor", design.optionCardColor)
        item.put("optionTextColor", design.optionTextColor)
        item.put("titleTextColor", design.titleTextColor)
item.put("subtitleTextColor", design.subtitleTextColor)
item.put("bodyTextColor", design.bodyTextColor)
item.put("iconColor", design.iconColor)
item.put("textGradientEnabled", design.textGradientEnabled)
item.put("textGlow", design.textGlow)
item.put("textDepth", design.textDepth)
        item.put("windowOverlayAlpha", design.windowOverlayAlpha)
        json.put(screen, item)
    }

    prefs.edit()
        .putString("screen_designs", json.toString())
        .apply()
}
private fun loadPieceBoxLayouts(
    prefs: android.content.SharedPreferences
): Map<String, PieceBoxLayout> {
    return try {
        val json = JSONObject(
            prefs.getString("piece_box_layouts", "{}") ?: "{}"
        )

        listOf(
            "pieces_title",
            "pieces_entry_card",
            "pieces_saved_title"
        ).associateWith { key ->
            val item = json.optJSONObject(key) ?: JSONObject()

            PieceBoxLayout(
                x = item.optDouble("x", 0.0).toFloat(),
                y = item.optDouble("y", 0.0).toFloat(),
                width = item.optDouble("width", 0.0).toFloat(),
                height = item.optDouble("height", 0.0).toFloat()
            )
        }
    } catch (_: Exception) {
        mapOf(
            "pieces_title" to PieceBoxLayout(),
            "pieces_entry_card" to PieceBoxLayout(),
            "pieces_saved_title" to PieceBoxLayout()
        )
    }
}

private fun savePieceBoxLayouts(
    prefs: android.content.SharedPreferences,
    layouts: Map<String, PieceBoxLayout>
) {
    val json = JSONObject()

    layouts.forEach { (key, layout) ->
        json.put(
            key,
            JSONObject()
                .put("x", layout.x.toDouble())
                .put("y", layout.y.toDouble())
                .put("width", layout.width.toDouble())
                .put("height", layout.height.toDouble())
        )
    }

    prefs.edit()
        .putString("piece_box_layouts", json.toString())
        .apply()
}
private fun loadHistoryCardStyle(
    prefs: android.content.SharedPreferences,
    key: String
): HistoryCardStyle {
    val item = JSONObject(
        prefs.getString(key, "{}") ?: "{}"
    )

    return HistoryCardStyle(
        backgroundColor = item.optLong("backgroundColor", 0xFF263B59L),
        textColor = item.optLong("textColor", 0xFFFFFFFFL),
        secondaryTextColor = item.optLong("secondaryTextColor", 0xFFCFD8E8L),
        accentColor = item.optLong("accentColor", 0xFF65E6D2L),
        fontSize = item.optDouble("fontSize", 16.0).toFloat(),
        fontStyle = item.optString("fontStyle", "bold"),
        cornerRadius = item.optDouble("cornerRadius", 20.0).toFloat(),
        widthPercent = item.optDouble("widthPercent", 100.0).toFloat(),
        heightDp = item.optDouble("heightDp", 0.0).toFloat(),
        horizontalPadding = item.optDouble("horizontalPadding", 16.0).toFloat(),
        verticalPadding = item.optDouble("verticalPadding", 16.0).toFloat(),
        borderColor = item.optLong("borderColor", 0xFF65E6D2L),
borderWidth = item.optDouble("borderWidth", 1.0).toFloat(),
gradientColors = item.optJSONArray("gradientColors")?.let { array ->
    (0 until array.length()).map { array.optLong(it) }.take(5)
}?.takeIf { it.isNotEmpty() }
    ?: listOf(
        0xFF263B59L,
        0xFF315A80L,
        0xFF4169A1L,
        0xFF6756A5L,
        0xFF65E6D2L
    ),
gradientAngle = item.optDouble("gradientAngle", 45.0).toFloat()
    )
}

private fun saveHistoryCardStyle(
    prefs: android.content.SharedPreferences,
    key: String,
    style: HistoryCardStyle
) {
    val item = JSONObject()

    item.put("backgroundColor", style.backgroundColor)
    item.put("textColor", style.textColor)
    item.put("secondaryTextColor", style.secondaryTextColor)
    item.put("accentColor", style.accentColor)
    item.put("fontSize", style.fontSize)
    item.put("fontStyle", style.fontStyle)
    item.put("cornerRadius", style.cornerRadius)
    item.put("widthPercent", style.widthPercent)
    item.put("heightDp", style.heightDp)
    item.put("horizontalPadding", style.horizontalPadding)
    item.put("verticalPadding", style.verticalPadding)
    item.put("borderColor", style.borderColor)
    item.put("borderWidth", style.borderWidth)
    val gradientArray = JSONArray()
style.gradientColors.take(5).forEach { color ->
    gradientArray.put(color)
}

item.put("gradientColors", gradientArray)
item.put("gradientAngle", style.gradientAngle)
    prefs.edit().putString(key, item.toString()).apply()
}

private fun loadTextDesigns(
    prefs: android.content.SharedPreferences
): Map<String, TextDesign> {
    return try {
        val json = JSONObject(
            prefs.getString("text_designs", "{}") ?: "{}"
        )
        val result = mutableMapOf<String, TextDesign>()
        val keys = json.keys()

        while (keys.hasNext()) {
            val key = keys.next()
            val item = json.optJSONObject(key) ?: continue

            result[key] = TextDesign(
                styleId = item.optInt("styleId", 0),
                fontFamily = item.optString("fontFamily", "sans"),
                fontSize = item.optDouble("fontSize", 18.0).toFloat(),
                fontWeight = item.optInt("fontWeight", 700),
                letterSpacing = item.optDouble("letterSpacing", 0.0).toFloat(),
                lineHeight = item.optDouble("lineHeight", 1.1).toFloat(),
                textColor = item.optLong("textColor", 0xFFFFFFFFL),
                gradientEnabled = item.optBoolean("gradientEnabled", false),
                gradientStartColor = item.optLong(
                    "gradientStartColor", 0xFFFFD54FL
                ),
                gradientEndColor = item.optLong(
                    "gradientEndColor", 0xFF00D4FFL
                ),
                gradientAngle = item.optDouble("gradientAngle", 0.0).toFloat(),
                glow = item.optDouble("glow", 0.0).toFloat(),
                depth = item.optDouble("depth", 0.0).toFloat(),
                italic = item.optBoolean("italic", false),
                textEffect = item.optString(
                    "textEffect",
                    "none"
                ),
                unicodeStyleId = item.optInt(
                    "unicodeStyleId",
                    0
                )
            )
        }

        result
    } catch (_: Exception) {
        emptyMap()
    }
}

private fun saveTextDesigns(
    prefs: android.content.SharedPreferences,
    designs: Map<String, TextDesign>
) {
    val json = JSONObject()

    designs.forEach { (key, design) ->
        val item = JSONObject()

        item.put("styleId", design.styleId)
        item.put("fontFamily", design.fontFamily)
        item.put("fontSize", design.fontSize)
        item.put("fontWeight", design.fontWeight)
        item.put("letterSpacing", design.letterSpacing)
        item.put("lineHeight", design.lineHeight)
        item.put("textColor", design.textColor)
        item.put("gradientEnabled", design.gradientEnabled)
        item.put("gradientStartColor", design.gradientStartColor)
        item.put("gradientEndColor", design.gradientEndColor)
        item.put("gradientAngle", design.gradientAngle)
        item.put("glow", design.glow)
        item.put("depth", design.depth)
        item.put("italic", design.italic)
        item.put("textEffect", design.textEffect)
        item.put("unicodeStyleId", design.unicodeStyleId)

        json.put(key, item)
    }

    prefs.edit()
        .putString("text_designs", json.toString())
        .apply()
}
private fun loadTextStudioTemplates(
    prefs: android.content.SharedPreferences
): Map<String, TextDesign> {
    return try {
        val json = JSONObject(
            prefs.getString(
                "text_studio_templates",
                "{}"
            ) ?: "{}"
        )

        val result = mutableMapOf<String, TextDesign>()
        val keys = json.keys()

        while (keys.hasNext()) {
            val name = keys.next()
            val item = json.optJSONObject(name) ?: continue

            result[name] = TextDesign(
                styleId = item.optInt("styleId", 0),
                fontFamily = item.optString("fontFamily", "sans"),
                fontSize = item.optDouble("fontSize", 18.0).toFloat(),
                fontWeight = item.optInt("fontWeight", 700),
                letterSpacing = item.optDouble("letterSpacing", 0.0).toFloat(),
                lineHeight = item.optDouble("lineHeight", 1.1).toFloat(),
                textColor = item.optLong("textColor", 0xFFFFFFFFL),
                gradientEnabled = item.optBoolean("gradientEnabled", false),
                gradientStartColor = item.optLong(
                    "gradientStartColor",
                    0xFFFFD54FL
                ),
                gradientEndColor = item.optLong(
                    "gradientEndColor",
                    0xFF00D4FFL
                ),
                gradientAngle = item.optDouble(
                    "gradientAngle",
                    0.0
                ).toFloat(),
                glow = item.optDouble("glow", 0.0).toFloat(),
                depth = item.optDouble("depth", 0.0).toFloat(),
                italic = item.optBoolean("italic", false),
                textEffect = item.optString(
                    "textEffect",
                    "none"
                ),
                unicodeStyleId = item.optInt(
                    "unicodeStyleId",
                    0
                )
            )
        }

        result
    } catch (_: Exception) {
        emptyMap()
    }
}

private fun saveTextStudioTemplates(
    prefs: android.content.SharedPreferences,
    templates: Map<String, TextDesign>
) {
    val json = JSONObject()

    templates.forEach { (name, design) ->
        val item = JSONObject()

        item.put("styleId", design.styleId)
        item.put("fontFamily", design.fontFamily)
        item.put("fontSize", design.fontSize)
        item.put("fontWeight", design.fontWeight)
        item.put("letterSpacing", design.letterSpacing)
        item.put("lineHeight", design.lineHeight)
        item.put("textColor", design.textColor)
        item.put("gradientEnabled", design.gradientEnabled)
        item.put("gradientStartColor", design.gradientStartColor)
        item.put("gradientEndColor", design.gradientEndColor)
        item.put("gradientAngle", design.gradientAngle)
        item.put("glow", design.glow)
        item.put("depth", design.depth)
        item.put("italic", design.italic)
        item.put("textEffect", design.textEffect)
        item.put("unicodeStyleId", design.unicodeStyleId)

        json.put(name, item)
    }

    prefs.edit()
        .putString("text_studio_templates", json.toString())
        .apply()
}
private fun mapUnicodeLetters(
    value: String,
    upperStart: Int,
    lowerStart: Int
): String = buildString {
    value.forEach { ch ->
        val mapped = when (ch) {
            in 'A'..'Z' -> upperStart + (ch - 'A')
            in 'a'..'z' -> lowerStart + (ch - 'a')
            else -> -1
        }

        if (mapped >= 0) {
            append(String(Character.toChars(mapped)))
        } else {
            append(ch)
        }
    }
}

private fun transformFancyUnicodeText(
    value: String,
    styleId: Int
): String {
    val index = styleId - 391
    if (index !in 0..149) return value

    val group = if (index < 78) {
        index / 13
    } else {
        6 + (index - 78) / 12
    }

    val variant = if (group < 6) {
        index % 13
    } else {
        (index - 78) % 12
    }

    val decorations = listOf(
        listOf("『", "』", "【", "】", "《", "》", "「", "」",
            "〔", "〕", "〘", "〙", "✧"),
        listOf("✦", "✧", "★", "☆", "✪", "✫", "✬",
            "✭", "✮", "✯", "✰", "❖", "◆"),
        listOf("༺", "༻", "꧁", "꧂", "♛", "♜", "♕",
            "♔", "⚜", "❦", "❧", "۞", "✠"),
        listOf("ⓐ", "ⓑ", "ⓒ", "ⓓ", "ⓔ", "ⓕ", "ⓖ",
            "ⓗ", "ⓘ", "ⓙ", "ⓚ", "ⓛ", "ⓜ"),
        listOf("˖", "˚", "⁺", "₊", "ᵕ", "ᵔ", "ᵒ",
            "ᵎ", "ᵕ", "˙", "ᵕ", "ᵔ"),
        listOf("♡", "♥", "ღ", "ෆ", "❥", "დ", "💗",
            "💖", "💕", "💞", "💘", "💝"),
        listOf("✿", "❀", "❁", "❃", "❋", "✾",
            "✽", "❊", "❉", "⚘", "ꕤ", "𖧷"),
        listOf("〰", "̷", "̸", "̶", "̴", "̵",
            "̳", "̲", "̿", "͜", "͡", "̾"),
        listOf("↶", "↺", "⤺", "⤻", "⇜", "⇝",
            "⤴", "⤵", "↻", "⟲", "⟳", "⇋"),
        listOf("✦", "✧", "❖", "◆", "◇", "◈",
            "◉", "◎", "◌", "◍", "◐", "◑"),
        listOf("♫", "♪", "♬", "♩", "♭", "♮",
            "♯", "𝄞", "𝄢", "♧", "♢", "♤"),
        listOf("༄", "࿐", "༆", "༺", "༻", "۝",
            "۞", "※", "⁂", "⁕", "⁑", "✺")
    )

    return when (group) {
        0 -> mapUnicodeLetters(value, 0x1D49C, 0x1D4B6)

        1 -> mapUnicodeLetters(value, 0x1D400, 0x1D41A)

        2 -> mapUnicodeLetters(value, 0x1D504, 0x1D51E)

        3 -> mapUnicodeLetters(value, 0x24B6, 0x24D0)

        4 -> {
            val small = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ"
            val map = ('a'..'z').mapIndexed { index, ch ->
                ch to small[index]
            }.toMap()
            value.map { map[it.lowercaseChar()] ?: it }.joinToString("")
        }

        5, 6, 10, 11 -> {
val symbol = decorations[group][variant % decorations[group].size]
            "$symbol $value $symbol"
        }

        7 -> buildString {
            value.forEachIndexed { i, ch ->
                append(ch)
                repeat(1 + variant % 3) {
                    append(
                        listOf(
                            "\u0301", "\u0307", "\u0336",
                            "\u0338", "\u0346", "\u035C"
                        )[(i + variant + it) % 6]
                    )
                }
            }
        }

        8 -> {
            val mirror = mapOf(
                'a' to 'ɐ', 'b' to 'q', 'c' to 'ɔ',
                'd' to 'p', 'e' to 'ǝ', 'f' to 'ɟ',
                'g' to 'ƃ', 'h' to 'ɥ', 'i' to 'ᴉ',
                'j' to 'ɾ', 'k' to 'ʞ', 'l' to 'l',
                'm' to 'ɯ', 'n' to 'u', 'o' to 'o',
                'p' to 'd', 'q' to 'b', 'r' to 'ɹ',
                's' to 's', 't' to 'ʇ', 'u' to 'n',
                'v' to 'ʌ', 'w' to 'ʍ', 'x' to 'x',
                'y' to 'ʎ', 'z' to 'z'
            )
            value.lowercase().reversed()
                .map { mirror[it] ?: it }
                .joinToString("")
        }

        9 -> value.map { ch ->
            when (ch) {
                in '!'..'~' ->
                    (ch.code + 0xFEE0).toChar()
                ' ' -> '　'
                else -> ch
            }
        }.joinToString("")

        else -> value
    }
}


@Composable
private fun TextStudioWindow(
    textDesigns: Map<String, TextDesign>,
    onTextDesignChange: (String, TextDesign) -> Unit,
    onPreviewTextDesignChange: (String, TextDesign) -> Unit,
    onClose: () -> Unit
) {
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }
    var windowWidth by remember { mutableFloatStateOf(350f) }
    var windowHeight by remember { mutableFloatStateOf(650f) }

    val windowDensity =
        androidx.compose.ui.platform.LocalDensity.current.density

    var activeTab by remember { mutableStateOf("text") }
    var previewText by remember {
        mutableStateOf("बैलेंस रकम")
    }

    
var selectedTextTarget by remember {
    mutableStateOf("app_global")
}

val selectedPreviewDesign =
    textDesigns[selectedTextTarget]
        ?: if (selectedTextTarget == "app_global") {
            listOf(
                "home_balance_value",
                "home_balance_label",
                "home_income_value",
                "home_income_label",
                "home_expense_value",
                "home_expense_label",
                "home_title"
            ).mapNotNull {
                textDesigns[it]
            }.firstOrNull() ?: TextDesign()
        } else {
            TextDesign()
        }

var fontSize by remember(selectedTextTarget) {
    mutableFloatStateOf(selectedPreviewDesign.fontSize)
}

var fontWeight by remember(selectedTextTarget) {
    mutableFloatStateOf(selectedPreviewDesign.fontWeight.toFloat())
}

var letterSpacing by remember(selectedTextTarget) {
    mutableFloatStateOf(selectedPreviewDesign.letterSpacing)
}

var lineHeight by remember(selectedTextTarget) {
    mutableFloatStateOf(selectedPreviewDesign.lineHeight)
}

var fontFamily by remember(selectedTextTarget) {
    mutableStateOf(selectedPreviewDesign.fontFamily)
}

var textColor by remember(selectedTextTarget) {
    mutableStateOf(Color(selectedPreviewDesign.textColor))
}

var gradientEndColor by remember(selectedTextTarget) {
    mutableStateOf(Color(selectedPreviewDesign.gradientEndColor))
}

var selectedSettingsPanel by remember {
    mutableStateOf("colour")
}

var gradientEnabled by remember(selectedTextTarget) {
    mutableStateOf(selectedPreviewDesign.gradientEnabled)
}

var gradientAngle by remember(selectedTextTarget) {
    mutableFloatStateOf(selectedPreviewDesign.gradientAngle)
}

var depth by remember(selectedTextTarget) {
    mutableFloatStateOf(selectedPreviewDesign.depth)
}

var glowEnabled by remember(selectedTextTarget) {
    mutableStateOf(selectedPreviewDesign.glow > 0f)
}

var selectedStyleId by remember(selectedTextTarget) {
    mutableIntStateOf(
        selectedPreviewDesign.styleId.coerceIn(1, 540)
    )
}

var textEffect by remember(selectedTextTarget) {
    mutableStateOf(selectedPreviewDesign.textEffect)
}

var showStyleGallery by remember {
    mutableStateOf(false)
}

var showTextControls by remember {
    mutableStateOf(false)
}

var selectedTemplateDesign by remember(selectedTextTarget) {
    mutableStateOf<TextDesign?>(null)
}

val currentTextDesign = (
    selectedTemplateDesign ?: selectedPreviewDesign
).copy(
    styleId = selectedStyleId,
    unicodeStyleId = if (selectedStyleId in 391..540) {
        selectedStyleId
    } else {
        selectedPreviewDesign.unicodeStyleId
    },
    fontFamily = fontFamily,
    fontSize = fontSize.coerceIn(12f, 60f),
    fontWeight = fontWeight.toInt().coerceIn(100, 900),
    letterSpacing = letterSpacing,
    lineHeight = lineHeight.coerceIn(0.8f, 2f),
    textColor = textColor.value.toLong(),
    gradientEnabled = gradientEnabled,
    gradientStartColor = textColor.value.toLong(),
    gradientEndColor = gradientEndColor.value.toLong(),
    gradientAngle = gradientAngle,
    glow = if (glowEnabled) 0.8f else 0f,
    depth = depth,
    textEffect = textEffect
)
LaunchedEffect(currentTextDesign, selectedTextTarget) {
    onPreviewTextDesignChange(
        selectedTextTarget,
        currentTextDesign
    )
}

    val undoStack = remember {
        androidx.compose.runtime.mutableStateListOf<
            Pair<String, TextDesign>
        >()
    }

    val redoStack = remember {
        androidx.compose.runtime.mutableStateListOf<
            Pair<String, TextDesign>
        >()
    }

    val templateContext = LocalContext.current

    val templatePrefs = remember {
        templateContext.getSharedPreferences(
            "hisaab_local",
            0
        )
    }

    var showTextColourPicker by remember {
        mutableStateOf(false)
    }

    var textColourPickerTarget by remember {
        mutableStateOf("start")
    }
    


    var templateName by remember {
        mutableStateOf("")
    }

    var renameTemplateName by remember {
    mutableStateOf("")
    }
    var selectedTemplateName by remember {
    mutableStateOf("")
    }
    val savedTemplates = remember {
        mutableStateMapOf<String, TextDesign>().apply {
            putAll(
                loadTextStudioTemplates(templatePrefs)
            )
        }
    }
    
    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {

BoxWithConstraints(
    modifier = Modifier.fillMaxSize(),
    contentAlignment = Alignment.TopStart
) {
    val studioWidth = minOf(
        windowWidth.dp,
        maxWidth - 16.dp
    )
    val studioHeight = minOf(
        windowHeight.dp,
        maxHeight - 16.dp
    )

    Column(
        modifier = Modifier
            .offset(
                x = (maxWidth - studioWidth) / 2f + offsetX.dp,
                y = (maxHeight - studioHeight) / 2f + offsetY.dp
            )
            .width(studioWidth)
            .height(studioHeight)
            .background(
                Color(0xFF101A38),
                RoundedCornerShape(22.dp)
            )
            .border(
                2.dp,
                Color(0xFF35CFFF),
                RoundedCornerShape(22.dp)
            )
            .padding(10.dp)
    ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .pointerInput(windowDensity) {
    detectDragGestures { _, drag ->
        offsetX += drag.x / windowDensity
        offsetY += drag.y / windowDensity
    }
},
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "✦ TEXT STUDIO",
                        color = Color(0xFF65E7FF),
                        fontSize = 19.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.weight(1f)
                    )

TextButton(
    enabled = undoStack.isNotEmpty(),
    onClick = {
        val previous = undoStack.removeAt(
            undoStack.lastIndex
        )

        val current = textDesigns[previous.first]
            ?: TextDesign()

        redoStack.add(previous.first to current)

        selectedTextTarget = previous.first
        onTextDesignChange(
            previous.first,
            previous.second
        )
    }
) {
    Text("↶", color = Color.White)
}

TextButton(
    enabled = redoStack.isNotEmpty(),
    onClick = {
        val next = redoStack.removeAt(
            redoStack.lastIndex
        )

        val current = textDesigns[next.first]
            ?: TextDesign()

        undoStack.add(next.first to current)

        selectedTextTarget = next.first
        onTextDesignChange(
            next.first,
            next.second
        )
    }
) {
    Text("↷", color = Color.White)
}

TextButton(onClick = onClose) {
    Text("✕", color = Color(0xFFFF647C))
}
                }

                Text(
    "6 REAL FONTS • LIVE PREVIEW",
    color = Color(0xFFFFD76A),
    fontSize = 11.sp,
    fontWeight = FontWeight.Bold
)

                Spacer(Modifier.height(10.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF071329)
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                                                StudioText(
                            text = previewText.ifBlank { "बैलेंस रकम" },
                            design = currentTextDesign,
                            defaultColor = textColor,
                            defaultSize = fontSize,
                            defaultWeight = FontWeight(
                                fontWeight.toInt().coerceIn(100, 900)
                            )
                        )
                    }
                }
Column(
    modifier = Modifier
        .weight(1f)
        .fillMaxWidth()
        .verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(6.dp)
) {
    if (activeTab == "text") {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    showStyleGallery = !showStyleGallery
                    if (!showStyleGallery) {
                        showTextControls = false
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    if (showStyleGallery)
                        "✓ TEXT DESIGNS"
                    else
                        "✦ TEXT DESIGNS खोलें"
                )
            }

            if (showStyleGallery) {
                OutlinedButton(
                    onClick = {
                        showTextControls = !showTextControls
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        if (showTextControls)
                            "SETTINGS बंद करें"
                        else
                            "TEXT SETTINGS"
                    )
                }
            }
        }
    }   
    if (showStyleGallery && showTextControls) {
Text(
    "किस टेक्स्ट पर स्टाइल लगानी है?",
    color = Color(0xFFFFD76A),
    fontWeight = FontWeight.Bold,
    fontSize = 13.sp
)

Column {
    
val targets = listOf(
    "app_global" to "पूरा ऐप",
    "main_settings" to "मुख्य Settings"
)


    targets.chunked(2).forEach { group ->
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            group.forEach { target ->
                TextButton(
                    onClick = {
                        selectedTextTarget = target.first
                        previewText = target.second
                    }
                ) {
                    Text(
                        if (selectedTextTarget == target.first)
                            "✓ ${target.second}"
                        else target.second
                    )
                }
            }
        }
    }
}

                Text(
                    "SAVED TEMPLATES",
                    color = Color(0xFFFFD76A),
                    fontWeight = FontWeight.Bold
                )

                OutlinedTextField(
                    value = templateName,
                    onValueChange = { templateName = it },
                    label = { Text("Template का नाम") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = {
                        val name = templateName.trim()
                        if (name.isNotEmpty()) {
                                val design = (
    selectedTemplateDesign
        ?: selectedPreviewDesign
        ?: TextDesign()
).copy(
    fontFamily = fontFamily,
    fontSize = fontSize,
    fontWeight = fontWeight.toInt(),
    letterSpacing = letterSpacing,
    lineHeight = lineHeight,
    textColor = textColor.value.toLong(),
    gradientEnabled = gradientEnabled,
    gradientStartColor = textColor.value.toLong(),
    gradientEndColor = gradientEndColor.value.toLong(),
    gradientAngle = gradientAngle,
    glow = if (glowEnabled) 0.8f else 0f,
    depth = depth,
    textEffect = textEffect
)

                            savedTemplates[name] = design
                            saveTextStudioTemplates(
                                templatePrefs,
                                savedTemplates.toMap()
                            )
                            templateName = ""
                        }
                    },
                    enabled = templateName.isNotBlank(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("＋ SAVE TEMPLATE")
                }
OutlinedTextField(
    value = renameTemplateName,
    onValueChange = {
        renameTemplateName = it
    },
    label = {
        Text("चुने हुए Template का नया नाम")
    },
    singleLine = true,
    modifier = Modifier.fillMaxWidth()
)

Button(
    onClick = {
        val newName = renameTemplateName.trim()
        val oldName = selectedTemplateName

        if (
            newName.isNotEmpty() &&
            oldName != null &&
            newName != oldName &&
            !savedTemplates.containsKey(newName)
        ) {
            val design = savedTemplates.remove(oldName)

            if (design != null) {
                savedTemplates[newName] = design
                saveTextStudioTemplates(
                    templatePrefs,
                    savedTemplates.toMap()
                )
                renameTemplateName = newName
            }
        }
    },
    enabled = selectedTemplateName.isNotBlank() &&
    renameTemplateName.isNotBlank(),
    modifier = Modifier.fillMaxWidth()
) {
    Text("✎ RENAME TEMPLATE")
}
                
                savedTemplates.toMap().forEach { (name, design) ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(
                            onClick = {
    selectedTemplateDesign = design
    selectedTemplateName = name
    renameTemplateName = name

    fontFamily = design.fontFamily
    fontSize = design.fontSize
    fontWeight = design.fontWeight.toFloat()
    letterSpacing = design.letterSpacing
    lineHeight = design.lineHeight
    textColor = Color(design.textColor)
    gradientEndColor = Color(design.gradientEndColor)
    gradientEnabled = design.gradientEnabled
    gradientAngle = design.gradientAngle
    glowEnabled = design.glow > 0f
    depth = design.depth
    textEffect = design.textEffect                            

    selectedStyleId = design.styleId.coerceIn(1, 540)
},
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                "↳ $name",
                                color = Color.White
                            )
                        }

                        TextButton(
                            onClick = {
                                savedTemplates.remove(name)
                                saveTextStudioTemplates(
                                    templatePrefs,
                                    savedTemplates.toMap()
                                )
                            }
                        ) {
                            Text(
                                "DELETE",
                                color = Color(0xFFFF647C)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
}

                

                
                    
if (activeTab == "text") {
    if (showStyleGallery) {

        Text(
            "REAL FONTS • 6",
            color = Color(0xFFFFD76A),
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp
        )

        val realFonts = listOf(
            Triple("caveat", "Caveat Hand", "Aa Bb Cc 123"),
            Triple("dancing_script", "Dancing Script", "Aa Bb Cc 123"),
            Triple("pacifico", "Pacifico", "Aa Bb Cc 123"),
            Triple("kalam", "Kalam Hindi", "हिसाब १२३"),
            Triple("hind", "Hind Hindi", "हिसाब १२३"),
            Triple("yatra_one", "Yatra Hindi", "हिसाब १२३")
        )

        realFonts.chunked(2).forEach { fontRow ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                fontRow.forEach { font ->

                    val fontPreviewDesign = currentTextDesign.copy(
                        fontFamily = font.first,
                        gradientEnabled = false,
                        glow = 0f,
                        depth = 0f,
                        textEffect = "none"
                    )

                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .border(
                                2.dp,
                                if (fontFamily == font.first)
                                    Color(0xFF35CFFF)
                                else
                                    Color.Transparent,
                                RoundedCornerShape(10.dp)
                            )
                            .clickable {
    fontFamily = font.first
    previewText = font.third
    selectedTemplateDesign = null
},
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF203958)
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(9.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {

                            StudioText(
                                text = font.third,
                                design = fontPreviewDesign,
                                defaultColor = Color(0xFFFFD76A),
                                defaultSize = 23f,
                                defaultWeight = FontWeight.Bold
                            )

                            Text(
                                font.second,
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )

                            Text(
                                if (fontFamily == font.first)
                                    "✓ SELECTED"
                                else
                                    "TAP TO USE",
                                color = Color(0xFF65E7FF),
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                if (fontRow.size == 1) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}


if (showTextControls) {
    val settingTiles = listOf(
        Triple("colour", "●", Color(0xFFFF4F87)),
        Triple("gradient", "◈", Color(0xFF9B83FF)),
        Triple("font", "Aa", Color(0xFF39C6E8)),
        Triple("size", "↕", Color(0xFF43C98B)),
        Triple("effects", "✦", Color(0xFFFFA640)),
        Triple("depth", "◇", Color(0xFFB18CFF))
    )

    Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
        Text(
            "DESIGN CONTROLS",
            color = Color(0xFFB9C9E8),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
        )

        settingTiles.chunked(3).forEach { tileRow ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                tileRow.forEach { tile ->
                    val selected = selectedSettingsPanel == tile.first

                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(64.dp)
                            .clickable {
                                selectedSettingsPanel = tile.first
                            }
                            .border(
                                if (selected) 1.5.dp else 0.7.dp,
                                if (selected) tile.third else Color(0xFF425477),
                                RoundedCornerShape(13.dp)
                            ),
                        colors = CardDefaults.cardColors(
                            containerColor = if (selected)
                                tile.third.copy(alpha = 0.20f)
                            else Color(0xFF1A2B49)
                        ),
                        shape = RoundedCornerShape(13.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                tile.second,
                                color = tile.third,
                                fontSize = 21.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                when (tile.first) {
                                    "colour" -> "Colour"
                                    "gradient" -> "Gradient"
                                    "font" -> "Font"
                                    "size" -> "Size"
                                    "effects" -> "Effects"
                                    else -> "3D Depth"
                                },
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = if (selected)
                                    FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    }
                }

                repeat(3 - tileRow.size) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF172641)
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(11.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                when (selectedSettingsPanel) {

                    "colour" -> {
                        Text(
                            "TEXT COLOUR",
                            color = Color(0xFFFF8EB5),
                            fontWeight = FontWeight.Bold
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            listOf(
                                Color.White,
                                Color(0xFFFFD54F),
                                Color(0xFF00E5FF),
                                Color(0xFFFF4081),
                                Color(0xFF69F0AE),
                                Color(0xFFB388FF),
                                Color(0xFFFF8A50),
                                Color(0xFF90CAF9)
                            ).forEach { swatch ->
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .background(swatch, CircleShape)
                                        .border(
                                            if (textColor == swatch) 2.dp else 1.dp,
                                            Color.White,
                                            CircleShape
                                        )
                                        .clickable { textColor = swatch }
                                )
                            }
                        }

                        Text(
                            "100 PREMIUM COLOUR PALETTES",
                            color = Color(0xFFFFD76A),
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )

                        val colourPalettes = (0 until 100).map { index ->
                            val startHue = (index * 137.508f) % 360f
                            val endHue = (
                                startHue + 35f + (index % 7) * 17f
                            ) % 360f

                            val start = Color.hsv(
                                startHue, 0.82f, 1f
                            )
                            val end = Color.hsv(
                                endHue, 0.78f, 0.95f
                            )

                            Triple(index + 1, start, end)
                        }

                        colourPalettes.chunked(2).forEach { paletteRow ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                paletteRow.forEach { palette ->
                                    val paletteDesign = currentTextDesign.copy(
                                        textColor = palette.second.value.toLong(),
                                        gradientStartColor = palette.second.value.toLong(),
                                        gradientEndColor = palette.third.value.toLong(),
                                        gradientEnabled = true,
                                        textEffect = "none"
                                    )

                                    Card(
                                        modifier = Modifier
                                            .weight(1f)
                                            .border(
                                                if (
                                                    textColor == palette.second &&
                                                    gradientEndColor == palette.third
                                                ) 2.dp else 0.7.dp,
                                                if (
                                                    textColor == palette.second &&
                                                    gradientEndColor == palette.third
                                                ) Color(0xFF35DFFF)
                                                else Color(0xFF425477),
                                                RoundedCornerShape(10.dp)
                                            )
                                            .clickable {
                                                textColor = palette.second
                                                gradientEndColor = palette.third
                                                gradientEnabled = true
                                                textEffect = "none"
                                                selectedTemplateDesign = null
                                            },
                                        colors = CardDefaults.cardColors(
                                            containerColor = Color(0xFF192C49)
                                        ),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(7.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            StudioText(
                                                text = "Aa हिसाब",
                                                design = paletteDesign,
                                                defaultColor = Color.White,
                                                defaultSize = 17f,
                                                defaultWeight = FontWeight.Bold
                                            )

                                            Text(
                                                "PALETTE ${
                                                    palette.first.toString().padStart(2, '0')
                                                }",
                                                color = Color.White,
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }

                                if (paletteRow.size == 1) {
                                    Spacer(Modifier.weight(1f))
                                }
                            }
                        }

                        OutlinedButton(
                            onClick = {
                                textColourPickerTarget = "start"
                                showTextColourPicker = true
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("✦ OPEN FUTURE COLOUR LAB")
                        }

                        Text(
                            "CUSTOM RGB COLOUR",
                            color = Color(0xFFB9C9E8),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "RED  ${(textColor.red * 255).toInt()}",
                            color = Color(0xFFFF9A9A),
                            fontSize = 11.sp
                        )
                        Slider(
                            value = textColor.red,
                            onValueChange = {
                                textColor = Color(
                                    it, textColor.green, textColor.blue, 1f
                                )
                            }
                        )

                        Text(
                            "GREEN  ${(textColor.green * 255).toInt()}",
                            color = Color(0xFF8DE5B1),
                            fontSize = 11.sp
                        )
                        Slider(
                            value = textColor.green,
                            onValueChange = {
                                textColor = Color(
                                    textColor.red, it, textColor.blue, 1f
                                )
                            }
                        )

                        Text(
                            "BLUE  ${(textColor.blue * 255).toInt()}",
                            color = Color(0xFF91CFFF),
                            fontSize = 11.sp
                        )
                        Slider(
                            value = textColor.blue,
                            onValueChange = {
                                textColor = Color(
                                    textColor.red, textColor.green, it, 1f
                                )
                            }
                        )

                        Box(
                            Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .background(textColor, RoundedCornerShape(8.dp))
                        )
                    }

                    "gradient" -> {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "GRADIENT TEXT",
                                color = Color.White,
                                modifier = Modifier.weight(1f)
                            )
                            Switch(
                                checked = gradientEnabled,
                                onCheckedChange = { gradientEnabled = it }
                            )
                        }

                        Text("START COLOUR", color = Color(0xFFFF8EB5), fontSize = 10.sp)

                        Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                            listOf(
                                Color(0xFFFFD54F),
                                Color(0xFFFF4081),
                                Color(0xFF00E5FF),
                                Color(0xFF69F0AE),
                                Color(0xFFB388FF)
                            ).forEach { swatch ->
                                Box(
                                    Modifier.size(26.dp)
                                        .background(swatch, CircleShape)
                                        .border(1.dp, Color.White, CircleShape)
                                        .clickable { textColor = swatch }
                                )
                            }
                        }

OutlinedButton(
    onClick = {
        textColourPickerTarget = "start"
        showTextColourPicker = true
    },
    modifier = Modifier.fillMaxWidth()
) {
    Text("🌈 ADVANCED START COLOUR PICKER")
}
                        Text("END COLOUR", color = Color(0xFF8FDFFF), fontSize = 10.sp)

                        Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                            listOf(
                                Color(0xFF00D4FF),
                                Color(0xFF7C4DFF),
                                Color(0xFFFF7043),
                                Color(0xFF00C853),
                                Color.White
                            ).forEach { swatch ->
                                Box(
                                    Modifier.size(26.dp)
                                        .background(swatch, CircleShape)
                                        .border(1.dp, Color.White, CircleShape)
                                        .clickable { gradientEndColor = swatch }
                                )
                            }
                        }
OutlinedButton(
    onClick = {
        textColourPickerTarget = "end"
        showTextColourPicker = true
    },
    modifier = Modifier.fillMaxWidth()
) {
    Text("🎨 ADVANCED END COLOUR PICKER")
}
                        Text(
                            "ANGLE  ${gradientAngle.toInt()}°",
                            color = Color.White,
                            fontSize = 11.sp
                        )
                        Slider(
                            value = gradientAngle,
                            onValueChange = { gradientAngle = it },
                            valueRange = 0f..360f
                        )
                    }

                    "font" -> {
                        Text("FONT FAMILY", color = Color(0xFF72DDF5), fontWeight = FontWeight.Bold)

listOf(
    "caveat" to "Caveat Hand",
    "dancing_script" to "Dancing Script",
    "pacifico" to "Pacifico",
    "kalam" to "Kalam Hindi",
    "hind" to "Hind Hindi",
    "yatra_one" to "Yatra Hindi"
).forEach { item ->
    FilterChip(
        selected = fontFamily == item.first,
        onClick = {
    fontFamily = item.first
    previewText = if (
        item.first == "caveat" ||
        item.first == "dancing_script" ||
        item.first == "pacifico"
    ) {
        "Aa Bb Cc 123"
    } else {
        "हिसाब १२३"
    }
    selectedTemplateDesign = null
},
        label = { Text(item.second) }
    )
}
                    }

                    "size" -> {
                        Text("TEXT SIZE: ${fontSize.toInt()} SP", color = Color.White)
                        Slider(
                            value = fontSize,
                            onValueChange = { fontSize = it },
                            valueRange = 12f..60f
                        )

                        Text("WEIGHT: ${fontWeight.toInt()}", color = Color.White)
                        Slider(
                            value = fontWeight,
                            onValueChange = { fontWeight = it },
                            valueRange = 100f..900f
                        )

                        Text("LETTER SPACING: ${letterSpacing.toInt()}", color = Color.White)
                        Slider(
                            value = letterSpacing,
                            onValueChange = { letterSpacing = it },
                            valueRange = -2f..8f
                        )

                        Text("LINE HEIGHT: ${lineHeight}", color = Color.White)
                        Slider(
                            value = lineHeight,
                            onValueChange = { lineHeight = it },
                            valueRange = 0.8f..2f
                        )
                    }


"effects" -> {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            "TEXT GLOW",
            color = Color.White,
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = glowEnabled,
            onCheckedChange = { glowEnabled = it }
        )
    }

    val effectOptions = listOf(
        "none" to "Clean",
        "bubble" to "Bubble 3D",
        "extrude" to "Extrude 3D",
        "metallic" to "Metallic",
        "gold" to "Gold Foil",
        "rose-gold" to "Rose Gold",
        "silver" to "Silver",
        "steel" to "Steel",
        "chrome" to "Chrome",
        "copper" to "Copper",
        "glass" to "Glass",
        "liquid" to "Liquid Glass",
        "ice" to "Ice Crystal",
        "neon" to "Neon Glow",
        "laser" to "Laser",
        "plasma" to "Plasma",
        "fire" to "Fire",
        "rainbow" to "Rainbow",
        "holographic" to "Holographic",
        "digital" to "Digital",
        "pixel" to "Pixel",
        "matrix" to "Matrix",
        "graffiti" to "Graffiti",
        "ink" to "Ink",
        "chalk" to "Chalk",
        "paper" to "Paper",
        "wood" to "Wood",
        "marble" to "Marble",
        "royal" to "Royal Gold",
        "retro" to "Retro",
        "comic" to "Comic",
        "tropical" to "Tropical",
        "hologram" to "Hologram",
        "soft-glow" to "Soft Glow",
        "emboss" to "Emboss",
        "hard-shadow" to "Hard Shadow",
        "carbon-fiber" to "Carbon Fiber",
        "leather" to "Leather Texture",
        "denim" to "Denim Fabric",
        "concrete" to "Concrete Texture",
        "paper-texture" to "Paper Texture"
    )

    effectOptions.chunked(2).forEach { effectRow ->
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            effectRow.forEach { effect ->
                val selected = textEffect == effect.first

                val effectPreviewDesign = currentTextDesign.copy(
                    textEffect = effect.first,
                    gradientEnabled = effect.first != "none",
                    fontSize = 17f,
                    fontWeight = 800
                )

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .border(
                            if (selected) 2.dp else 0.7.dp,
                            if (selected) Color(0xFF35DFFF)
                            else Color(0xFF425477),
                            RoundedCornerShape(12.dp)
                        )
                        .clickable {
                            textEffect = effect.first
                            gradientEnabled = effect.first != "none"
                            selectedTemplateDesign = null
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (selected)
                            Color(0xFF25466B)
                        else
                            Color(0xFF192C49)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(7.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        StudioText(
                            text = "हिसाब १२३",
                            design = effectPreviewDesign,
                            defaultColor = Color(0xFFFFD76A),
                            defaultSize = 17f,
                            defaultWeight = FontWeight.Bold
                        )

                        StudioText(
                            text = "HISAAB 123",
                            design = effectPreviewDesign,
                            defaultColor = Color(0xFFFFD76A),
                            defaultSize = 15f,
                            defaultWeight = FontWeight.Bold
                        )

                        Text(
                            effect.second,
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            if (selected) "✓ SELECTED" else "TAP TO USE",
                            color = Color(0xFF65E7FF),
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            if (effectRow.size == 1) {
                Spacer(Modifier.weight(1f))
            }
        }
    }
}


                    "depth" -> {
                        Text(
                            "3D DEPTH: ${depth.toInt()}",
                            color = Color(0xFFC7A7FF),
                            fontWeight = FontWeight.Bold
                        )
                        Slider(
                            value = depth,
                            onValueChange = { depth = it },
                            valueRange = 0f..20f
                        )
                        Text(
                            "Depth बढ़ाने पर टेक्स्ट का shadow उभरेगा।",
                            color = Color(0xFFB9C9E8),
                            fontSize = 11.sp
                        )
                    }
                }
                        if (showTextColourPicker) {
            AdvancedTextColourDialog(
                initialColor = if (
                    textColourPickerTarget == "end"
                ) gradientEndColor else textColor,
                onDismiss = {
                    showTextColourPicker = false
                },
                onApply = { selectedColor ->
                    if (textColourPickerTarget == "end") {
                        gradientEndColor = selectedColor
                    } else {
                        textColor = selectedColor
                    }
                    showTextColourPicker = false
                }
            )
                        }
            }
        }
    }
} else {
    Text(
        "Text Designs खोलने के लिए ऊपर बटन दबाएँ।",
        color = Color(0xFF65E7FF)
    )
}
   
        

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
TextButton(
    onClick = {
        fontFamily = "sans"
        fontSize = 28f
        fontWeight = 700f
        letterSpacing = 0f
        lineHeight = 1.1f
        textColor = Color(0xFFFFD54F)
        gradientEndColor = Color(0xFF00D4FF)
        selectedSettingsPanel = "colour"
        gradientEnabled = false
        gradientAngle = 0f
        glowEnabled = false
        depth = 0f
        textEffect = "none"
        previewText = "बैलेंस रकम"
        selectedTemplateDesign = null
        selectedStyleId = 1
    }
) {
    Text("Reset", color = Color(0xFFFF8295))
}

Button(
    onClick = {
        val appliedDesign = currentTextDesign

        undoStack.add(
            selectedTextTarget to
                (textDesigns[selectedTextTarget] ?: TextDesign())
        )
        redoStack.clear()

        onTextDesignChange(
            selectedTextTarget,
            appliedDesign
        )
    }
) {
    Text(
        if (selectedTextTarget == "app_global")
            "APPLY TO WHOLE APP"
        else
            "APPLY TO MAIN SETTINGS"
    )
}


                

            
Box(
    modifier = Modifier
        .size(56.dp)
        .background(
            Color(0x3335CFFF),
            RoundedCornerShape(14.dp)
        )
        .pointerInput(windowDensity) {
            detectDragGestures { change, drag ->
                change.consume()

                windowWidth = (
                    windowWidth + drag.x / windowDensity
                ).coerceIn(280f, 390f)

                windowHeight = (
                    windowHeight + drag.y / windowDensity
                ).coerceIn(420f, 780f)
            }
        },
    contentAlignment = Alignment.Center
) {
    Text(
        "◢",
        color = Color(0xFF55E7FF),
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold
    )
}
}
}
}
}
    }
}


@Composable
private fun AdvancedTextColourDialog(
    initialColor: Color,
    onDismiss: () -> Unit,
    onApply: (Color) -> Unit
) {
    val hsv = remember(initialColor) {
        FloatArray(3).also {
            android.graphics.Color.colorToHSV(
                initialColor.toArgb(),
                it
            )
        }
    }

    var hue by remember(initialColor) {
        mutableFloatStateOf(hsv[0])
    }
    var saturation by remember(initialColor) {
        mutableFloatStateOf(hsv[1])
    }
    var brightness by remember(initialColor) {
        mutableFloatStateOf(hsv[2])
    }
    var opacity by remember(initialColor) {
        mutableFloatStateOf(initialColor.alpha)
    }

    val liveColor = Color(
        android.graphics.Color.HSVToColor(
            (opacity * 255).toInt(),
            floatArrayOf(hue, saturation, brightness)
        )
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .widthIn(max = 360.dp)
                .navigationBarsPadding()
                .padding(
                    start = 10.dp,
                    end = 10.dp,
                    top = 10.dp,
                    bottom = 38.dp
                ),
            shape = RoundedCornerShape(22.dp),
            color = Color(0xFF101C2C)
        ) {
            Column(
                modifier = Modifier
                    .padding(12.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "FUTURE COLOUR LAB",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Advanced HSV Colour Engine",
                            color = Color(0xFF8FDFFF),
                            fontSize = 10.sp
                        )
                    }

                    TextButton(onClick = onDismiss) {
                        Text("✕", color = Color.White)
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(34.dp)
                        .background(
                            liveColor,
                            RoundedCornerShape(10.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "LIVE COLOUR PREVIEW",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    "COLOUR WHEEL",
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(
                        modifier = Modifier
                            .size(155.dp)
                            .pointerInput(Unit) {
                                detectTapGestures { point ->
                                    val cx = size.width / 2f
                                    val cy = size.height / 2f
                                    val dx = point.x - cx
                                    val dy = point.y - cy
                                    val radius = size.width / 2f

                                    hue = (
                                        kotlin.math.atan2(dy, dx) *
                                            180f /
                                            kotlin.math.PI.toFloat() +
                                            360f
                                    ) % 360f

                                    saturation = (
                                        kotlin.math.sqrt(
                                            dx * dx + dy * dy
                                        ) / radius
                                    ).coerceIn(0f, 1f)
                                }
                            }
                            .pointerInput(Unit) {
    detectDragGestures { change, _ ->
        change.consume()

        val dx = change.position.x - size.width / 2f
        val dy = change.position.y - size.height / 2f
        val radius = minOf(size.width, size.height) / 2f

        hue = (
            kotlin.math.atan2(dy, dx) *
                180f / kotlin.math.PI.toFloat() + 360f
        ) % 360f

        saturation = (
            kotlin.math.sqrt(dx * dx + dy * dy) / radius
        ).coerceIn(0f, 1f)
    }
                            }
                    ) {
                        val center = Offset(
                            size.width / 2f,
                            size.height / 2f
                        )
                        val radius = size.minDimension / 2f

                        drawCircle(
                            brush = Brush.sweepGradient(
                                colors = listOf(
                                    Color.Red,
                                    Color.Yellow,
                                    Color.Green,
                                    Color.Cyan,
                                    Color.Blue,
                                    Color.Magenta,
                                    Color.Red
                                ),
                                center = center
                            ),
                            radius = radius,
                            center = center
                        )

                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    Color.White,
                                    Color.Transparent
                                ),
                                center = center,
                                radius = radius
                            ),
                            radius = radius,
                            center = center
                        )

                        drawCircle(
                            color = Color.White,
                            radius = 5.dp.toPx(),
                            center = Offset(
                                center.x +
                                    kotlin.math.cos(
                                        hue * kotlin.math.PI.toFloat() / 180f
                                    ) * saturation * radius,
                                center.y +
                                    kotlin.math.sin(
                                        hue * kotlin.math.PI.toFloat() / 180f
                                    ) * saturation * radius
                            ),
                            style = Stroke(width = 2.dp.toPx())
                        )
                    }
                }

                Divider(color = Color(0xFF34485D))

                Text(
                    "BRIGHTNESS • ${(brightness * 100).toInt()}%",
                    color = Color.White,
                    fontSize = 11.sp
                )
                Slider(
                    value = brightness,
                    onValueChange = { brightness = it },
                    valueRange = 0f..1f,
                    modifier = Modifier.graphicsLayer {
                        scaleY = 0.65f
                    }
                )

                Text(
                    "OPACITY • ${(opacity * 100).toInt()}%",
                    color = Color.White,
                    fontSize = 11.sp
                )
                Slider(
                    value = opacity,
                    onValueChange = { opacity = it },
                    valueRange = 0f..1f,
                    modifier = Modifier.graphicsLayer {
                        scaleY = 0.65f
                    }
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .height(42.dp)
                    ) {
                        Text("CANCEL")
                    }

                    Button(
                        onClick = {
                            onApply(liveColor)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(42.dp)
                    ) {
                        Text("✓ APPLY COLOUR")
                    }
                }
            }
        }
    }
}

@Composable
private fun AnimationStudioWindow(
    onClose: () -> Unit
) {
    val context = LocalContext.current
    val prefs = remember {
        context.getSharedPreferences("hisaab_local", 0)
    }

    var section by remember {
        mutableStateOf("PAGE SWIPE")
    }

    var selectedSwipe by remember {
        mutableStateOf(
            prefs.getString("animation_page_swipe", "Slide") ?: "Slide"
        )
    }

    var selectedApp by remember {
        mutableStateOf(
            prefs.getString("animation_whole_app", "Fade") ?: "Fade"
        )
    }

    var selectedIcon by remember {
        mutableStateOf(
            prefs.getString("animation_icon_effect", "Glow") ?: "Glow"
        )
    }

    var menuExpanded by remember {
        mutableStateOf(false)
    }

    var expanded by remember {
        mutableStateOf("")
    }

    var previewOn by remember {
        mutableStateOf(false)
    }

    var speed by remember {
        mutableFloatStateOf(
            prefs.getFloat("animation_speed", 1f)
        )
    }

    var duration by remember {
        mutableFloatStateOf(
            prefs.getFloat("animation_duration", 300f)
        )
    }

    var intensity by remember {
        mutableFloatStateOf(
            prefs.getFloat("animation_intensity", 1f)
        )
    }

    var depth by remember {
        mutableFloatStateOf(
            prefs.getFloat("animation_depth", 35f)
        )
    }

    var direction by remember {
        mutableStateOf(
            prefs.getString("animation_direction", "Right") ?: "Right"
        )
    }

    var reduceMotion by remember {
        mutableStateOf(
            prefs.getBoolean("animation_reduce_motion", false)
        )
    }

    var iconAnimationEnabled by remember {
        mutableStateOf(
            prefs.getBoolean("animation_icon_enabled", true)
        )
    }

    var oldSwipe by remember { mutableStateOf(selectedSwipe) }
    var oldApp by remember { mutableStateOf(selectedApp) }
    var oldIcon by remember { mutableStateOf(selectedIcon) }

    val swipeOptions = listOf(
        "Slide", "3D Cube",
        "Flip", "Zoom",
        "Fade", "Parallax",
        "Rotate", "Liquid"
    )

    val appOptions = listOf(
        "App Open", "Window",
        "Button", "Box",
        "History", "Settings",
        "Loading", "Toggle"
    )

    val iconOptions = listOf(
        "Glow", "Pulse",
        "Rotate", "Bounce",
        "Shake", "Flip",
        "3D", "Shimmer"
    )

    BackHandler(
        enabled = menuExpanded || expanded.isNotEmpty()
    ) {
        if (menuExpanded) {
            menuExpanded = false
        } else {
            expanded = ""
        }
    }

    val previewScale by animateFloatAsState(
        targetValue = if (previewOn) 0.88f else 1f,
        animationSpec = tween(
            durationMillis = (duration / speed.coerceAtLeast(0.5f)).toInt()
        ),
        label = "animationPreviewScale"
    )

    val previewRotation by animateFloatAsState(
        targetValue = if (previewOn &&
            (selectedSwipe == "Rotate" || selectedIcon == "Rotate")
        ) 12f else 0f,
        animationSpec = tween(500),
        label = "animationPreviewRotation"
    )

    val previewRotationY by animateFloatAsState(
        targetValue = if (previewOn &&
            (selectedSwipe == "3D Cube" ||
             selectedSwipe == "Flip" ||
             selectedIcon == "3D" ||
             selectedIcon == "Flip")
        ) 35f else 0f,
        animationSpec = tween(500),
        label = "animationPreviewRotationY"
    )

    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .fillMaxHeight(0.84f)
                .clip(RoundedCornerShape(22.dp))
                .background(Color(0xFF10243A))
                .padding(12.dp)
        ) {

            // STUDIO TOP BAR

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "✦ MASTER ANIMATION STUDIO",
                    color = Color(0xFFFFD166),
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )

                Box {
                    TextButton(
                        onClick = {
                            menuExpanded = true
                        }
                    ) {
                        Text(
                            "⋮",
                            color = Color.White,
                            fontSize = 25.sp
                        )
                    }

                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = {
                            menuExpanded = false
                        }
                    ) {
                        listOf(
                            "PAGE SWIPE",
                            "WHOLE APP",
                            "ICON ANIMATION"
                        ).forEach { name ->
                            DropdownMenuItem(
                                text = {
                                    Text(name)
                                },
                                onClick = {
                                    section = name
                                    expanded = ""
                                    previewOn = false
                                    menuExpanded = false
                                }
                            )
                        }
                    }
                }

                TextButton(onClick = onClose) {
                    Text("✕", color = Color.White)
                }
            }

            // LIVE PREVIEW HEADING

            Text(
                "LIVE ANIMATION PREVIEW",
                color = Color(0xFF65E6D2),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(7.dp))

            // LIVE PREVIEW CARD

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF203B59)
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth(0.78f)
                            .graphicsLayer {
                                scaleX = previewScale
                                scaleY = previewScale
                                rotationZ = previewRotation
                                rotationY = previewRotationY
                                cameraDistance = depth * density
                            },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF315D80)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(15.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "अतहर का हिसाब",
                                color = Color.White,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(Modifier.height(8.dp))

                            Text(
                                "आज की कमाई",
                                color = Color(0xFFB9D9F2),
                                fontSize = 11.sp
                            )

                            Text(
                                "₹ 12,850",
                                color = Color(0xFFFFD166),
                                fontSize = 23.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(7.dp))

            Text(
                "चुना हुआ सेक्शन: $section",
                color = Color.White,
                fontSize = 11.sp
            )

            Spacer(Modifier.height(5.dp))

            // ANIMATION EFFECTS

            val currentOptions = when (section) {
                "PAGE SWIPE" -> swipeOptions
                "WHOLE APP" -> appOptions
                else -> iconOptions
            }

            val currentSelection = when (section) {
                "PAGE SWIPE" -> selectedSwipe
                "WHOLE APP" -> selectedApp
                else -> selectedIcon
            }

            Text(
                when (section) {
                    "PAGE SWIPE" -> "PAGE TRANSITION EFFECTS"
                    "WHOLE APP" -> "APP ANIMATION EFFECTS"
                    else -> "ICON ANIMATION EFFECTS"
                },
                color = Color(0xFFFFD166),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(7.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                currentOptions.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        pair.forEach { effect ->
                            val isSelected = currentSelection == effect

                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(bottom = 7.dp)
                                    .clickable {
                                        when (section) {
                                            "PAGE SWIPE" -> selectedSwipe = effect
                                            "WHOLE APP" -> selectedApp = effect
                                            else -> selectedIcon = effect
                                        }
                                        previewOn = false
                                    },
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected)
                                        Color(0xFF167D83)
                                    else
                                        Color(0xFF29445F)
                                ),
                                border = if (isSelected)
                                    BorderStroke(
                                        1.dp,
                                        Color(0xFFFFD166)
                                    )
                                else null
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        when (effect) {
                                            "Slide" -> "↔"
                                            "3D Cube", "3D" -> "◇"
                                            "Flip" -> "⤾"
                                            "Zoom" -> "⌕"
                                            "Fade" -> "◌"
                                            "Parallax" -> "▤"
                                            "Rotate" -> "⟳"
                                            "Liquid" -> "〰"
                                            "Glow" -> "✧"
                                            "Pulse" -> "♥"
                                            "Bounce" -> "↕"
                                            "Shake" -> "≋"
                                            "Shimmer" -> "✦"
                                            "App Open" -> "▣"
                                            "Window" -> "▢"
                                            "Button" -> "●"
                                            "Box" -> "▦"
                                            "History" -> "◷"
                                            "Settings" -> "⚙"
                                            "Loading" -> "◌"
                                            else -> "✦"
                                        },
                                        color = Color(0xFFFFD166),
                                        fontSize = 19.sp
                                    )

                                    Spacer(Modifier.width(7.dp))

                                    Text(
                                        effect,
                                        color = Color.White,
                                        fontSize = 11.sp,
                                        fontWeight = if (isSelected)
                                            FontWeight.Bold
                                        else
                                            FontWeight.Normal,
                                        modifier = Modifier.weight(1f)
                                    )

                                    if (isSelected) {
                                        Text(
                                            "✓",
                                            color = Color(0xFF8CFFCF),
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }

                        if (pair.size == 1) {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                // CONTEXT-SENSITIVE SETTINGS

                Text(
                    "EFFECT SETTINGS",
                    color = Color(0xFF65E6D2),
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )

                Spacer(Modifier.height(7.dp))

                val needs3D =
                    currentSelection.contains("3D") ||
                    currentSelection == "Flip" ||
                    currentSelection == "3D Cube"

                val needsIntensity =
                    currentSelection == "Fade" ||
                    currentSelection == "Glow" ||
                    currentSelection == "Shimmer" ||
                    currentSelection == "Liquid" ||
                    currentSelection == "Pulse"

                @Composable
                fun SettingSlider(
                    title: String,
                    value: Float,
                    valueRange: ClosedFloatingPointRange<Float>,
                    suffix: String,
                    onValueChange: (Float) -> Unit
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(11.dp))
                            .background(Color(0xFF203B59))
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                title,
                                color = Color.White,
                                fontSize = 11.sp,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                "${value.toInt()}$suffix",
                                color = Color(0xFFFFD166),
                                fontSize = 11.sp
                            )
                        }

                        Slider(
                            value = value,
                            onValueChange = onValueChange,
                            valueRange = valueRange
                        )
                    }

                    Spacer(Modifier.height(6.dp))
                }

                SettingSlider(
                    "Speed",
                    speed,
                    0.5f..2f,
                    "x"
                ) {
                    speed = it
                }

                SettingSlider(
                    "Duration",
                    duration,
                    100f..1000f,
                    " ms"
                ) {
                    duration = it
                }

                if (needsIntensity) {
                    SettingSlider(
                        "Intensity",
                        intensity,
                        0.2f..2f,
                        "x"
                    ) {
                        intensity = it
                    }
                }

                if (needs3D) {
                    SettingSlider(
                        "3D Depth",
                        depth,
                        10f..100f,
                        "%"
                    ) {
                        depth = it
                    }

                    Text(
                        "DIRECTION",
                        color = Color(0xFF65E6D2),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        listOf(
                            "Left", "Right", "Up", "Down"
                        ).forEach { side ->
                            FilterChip(
                                selected = direction == side,
                                onClick = {
                                    direction = side
                                },
                                label = {
                                    Text(side, fontSize = 10.sp)
                                }
                            )
                        }
                    }
                }

                if (section == "ICON ANIMATION") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Icon Animation ON/OFF",
                            color = Color.White,
                            fontSize = 11.sp,
                            modifier = Modifier.weight(1f)
                        )

                        Switch(
                            checked = iconAnimationEnabled,
                            onCheckedChange = {
                                iconAnimationEnabled = it
                            }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Reduce Motion",
                        color = Color.White,
                        fontSize = 11.sp,
                        modifier = Modifier.weight(1f)
                    )

                    Switch(
                        checked = reduceMotion,
                        onCheckedChange = {
                            reduceMotion = it
                        }
                    )
                }
            }


            // LIVE CHECK AND ACTION BUTTONS

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    previewOn = !previewOn
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF167D83)
                )
            ) {
                Text(
                    if (previewOn) "↻ RESET PREVIEW"
                    else "▶ LIVE CHECK",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(7.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        selectedSwipe = oldSwipe
                        selectedApp = oldApp
                        selectedIcon = oldIcon
                        previewOn = false
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("↶ UNDO", fontSize = 10.sp)
                }

                OutlinedButton(
                    onClick = {
                        selectedSwipe = "Slide"
                        selectedApp = "Fade"
                        selectedIcon = "Glow"
                        speed = 1f
                        duration = 300f
                        intensity = 1f
                        depth = 35f
                        direction = "Right"
                        reduceMotion = false
                        iconAnimationEnabled = true
                        previewOn = false
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("⟲ RESET", fontSize = 10.sp)
                }

                Button(
                    onClick = {
                        oldSwipe = selectedSwipe
                        oldApp = selectedApp
                        oldIcon = selectedIcon

                        val editor = prefs.edit()

                        when (section) {
                            "PAGE SWIPE" -> {
                                editor.putString(
                                    "animation_page_swipe",
                                    selectedSwipe
                                )
                            }

                            "WHOLE APP" -> {
                                editor.putString(
                                    "animation_whole_app",
                                    selectedApp
                                )
                            }

                            "ICON ANIMATION" -> {
                                editor.putString(
                                    "animation_icon_effect",
                                    selectedIcon
                                )
                                editor.putBoolean(
                                    "animation_icon_enabled",
                                    iconAnimationEnabled
                                )
                            }
                        }

                        editor.putFloat("animation_speed", speed)
                        editor.putFloat("animation_duration", duration)
                        editor.putFloat("animation_intensity", intensity)
                        editor.putFloat("animation_depth", depth)
                        editor.putString("animation_direction", direction)
                        editor.putBoolean(
                            "animation_reduce_motion",
                            reduceMotion
                        )

                        editor.apply()
                        previewOn = false
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF16865C)
                    )
                ) {
                    Text(
                        "✓ APPLY",
                        fontSize = 10.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}

