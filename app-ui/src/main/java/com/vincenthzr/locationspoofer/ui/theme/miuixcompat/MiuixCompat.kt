package com.vincenthzr.locationspoofer.ui.theme.miuixcompat

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import top.yukonga.miuix.kmp.basic.ButtonColors as MiuixButtonColors
import top.yukonga.miuix.kmp.basic.Checkbox as MiuixCheckbox
import top.yukonga.miuix.kmp.basic.CheckboxColors as MiuixCheckboxColors
import top.yukonga.miuix.kmp.basic.CheckboxDefaults as MiuixCheckboxDefaults
import top.yukonga.miuix.kmp.basic.ButtonDefaults as MiuixButtonDefaults
import top.yukonga.miuix.kmp.basic.CardColors as MiuixCardColors
import top.yukonga.miuix.kmp.basic.CircularProgressIndicator as MiuixCircularProgressIndicator
import top.yukonga.miuix.kmp.basic.LinearProgressIndicator as MiuixLinearProgressIndicator
import top.yukonga.miuix.kmp.basic.ProgressIndicatorColors as MiuixProgressIndicatorColors
import top.yukonga.miuix.kmp.basic.RadioButton as MiuixRadioButton
import top.yukonga.miuix.kmp.basic.RadioButtonColors as MiuixRadioButtonColors
import top.yukonga.miuix.kmp.basic.RadioButtonDefaults as MiuixRadioButtonDefaults
import top.yukonga.miuix.kmp.basic.ProgressIndicatorDefaults as MiuixProgressIndicatorDefaults
import top.yukonga.miuix.kmp.basic.SliderColors as MiuixSliderColors
import top.yukonga.miuix.kmp.basic.SliderDefaults as MiuixSliderDefaults
import top.yukonga.miuix.kmp.basic.SwitchColors as MiuixSwitchColors
import top.yukonga.miuix.kmp.basic.SwitchDefaults as MiuixSwitchDefaults
import top.yukonga.miuix.kmp.basic.TextFieldColors as MiuixTextFieldColors
import top.yukonga.miuix.kmp.basic.TextFieldDefaults as MiuixTextFieldDefaults
import top.yukonga.miuix.kmp.basic.Button as MiuixButton
import top.yukonga.miuix.kmp.basic.Card as MiuixCard
import top.yukonga.miuix.kmp.basic.Slider as MiuixSlider
import top.yukonga.miuix.kmp.basic.Surface as MiuixSurface
import top.yukonga.miuix.kmp.basic.Switch as MiuixSwitch
import top.yukonga.miuix.kmp.basic.TextField as MiuixTextField
import top.yukonga.miuix.kmp.theme.LocalContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 把原先 Material 3 的调用方式映射到 Miuix 组件，业务代码无需再依赖 Material 3。
 * 这里只保留项目实际用到的参数，未使用的 Material 专有参数（elevation/tonalElevation 等）
 * 会被安全地忽略。
 */

data class PortalColorScheme(
    val primary: Color,
    val onPrimary: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val error: Color,
    val onError: Color,
    val errorContainer: Color,
    val onErrorContainer: Color,
    val outline: Color
)

object PortalTypography {
    val bodySmall: TextStyle = TextStyle(fontSize = 12.sp)
    val labelSmall: TextStyle = TextStyle(fontSize = 11.sp)
    val headlineSmall: TextStyle = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold)
}

/** 兼容原有 MaterialTheme.colorScheme / MaterialTheme.typography 写法。 */
object MaterialTheme {
    @get:Composable
    val colorScheme: PortalColorScheme
        get() {
            val c = MiuixTheme.colorScheme
            return PortalColorScheme(
                primary = c.primary,
                onPrimary = c.onPrimary,
                background = c.background,
                onBackground = c.onBackground,
                surface = c.surface,
                onSurface = c.onSurface,
                surfaceVariant = c.surfaceVariant,
                onSurfaceVariant = c.onSurfaceVariantSummary,
                error = c.error,
                onError = c.onError,
                errorContainer = c.errorContainer,
                onErrorContainer = c.onErrorContainer,
                outline = c.outline
            )
        }

    val typography: PortalTypography = PortalTypography
}

data class PortalButtonColors(
    val containerColor: Color,
    val contentColor: Color,
    val disabledContainerColor: Color,
    val disabledContentColor: Color
)

object ButtonDefaults {
    @Composable
    fun buttonColors(
        containerColor: Color = MiuixTheme.colorScheme.secondaryVariant,
        contentColor: Color = MiuixTheme.colorScheme.onSecondaryVariant,
        disabledContainerColor: Color = MiuixTheme.colorScheme.disabledSecondaryVariant,
        disabledContentColor: Color = MiuixTheme.colorScheme.disabledOnSecondaryVariant
    ) = PortalButtonColors(containerColor, contentColor, disabledContainerColor, disabledContentColor)

    @Composable
    fun textButtonColors(
        containerColor: Color = Color.Transparent,
        contentColor: Color = MiuixTheme.colorScheme.onSurface,
        disabledContainerColor: Color = Color.Transparent,
        disabledContentColor: Color = MiuixTheme.colorScheme.disabledOnSurface
    ) = PortalButtonColors(containerColor, contentColor, disabledContainerColor, disabledContentColor)
}

@Composable
fun Button(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape? = null,
    colors: PortalButtonColors = ButtonDefaults.buttonColors(),
    contentPadding: PaddingValues = MiuixButtonDefaults.InsideMargin,
    border: BorderStroke? = null,
    content: @Composable () -> Unit
) {
    MiuixButton(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        cornerRadius = MiuixButtonDefaults.CornerRadius,
        colors = MiuixButtonColors(
            color = colors.containerColor,
            contentColor = colors.contentColor,
            disabledColor = colors.disabledContainerColor,
            disabledContentColor = colors.disabledContentColor
        ),
        insideMargin = contentPadding,
        content = { content() }
    )
}

@Composable
fun TextButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    contentPadding: PaddingValues = MiuixButtonDefaults.InsideMargin,
    content: @Composable () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        colors = ButtonDefaults.textButtonColors(),
        contentPadding = contentPadding,
        content = content
    )
}

@Composable
fun OutlinedButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape? = null,
    border: BorderStroke? = null,
    contentPadding: PaddingValues = MiuixButtonDefaults.InsideMargin,
    content: @Composable () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        colors = ButtonDefaults.textButtonColors(),
        contentPadding = contentPadding,
        content = content
    )
}

data class PortalCardElevation(val defaultElevation: Dp = 0.dp, val pressedElevation: Dp = 0.dp, val focusedElevation: Dp = 0.dp, val hoveredElevation: Dp = 0.dp)

object CardDefaults {
    @Composable
    fun cardColors(
        containerColor: Color = MiuixTheme.colorScheme.surfaceContainer,
        contentColor: Color = MiuixTheme.colorScheme.onSurfaceContainer
    ): MiuixCardColors = MiuixCardColors(color = containerColor, contentColor = contentColor)

    fun cardElevation(
        defaultElevation: Dp = 0.dp,
        pressedElevation: Dp = 0.dp,
        focusedElevation: Dp = 0.dp,
        hoveredElevation: Dp = 0.dp
    ) = PortalCardElevation(defaultElevation, pressedElevation, focusedElevation, hoveredElevation)
}

@Composable
fun Card(
    modifier: Modifier = Modifier,
    shape: Shape? = null,
    colors: MiuixCardColors = CardDefaults.cardColors(),
    elevation: PortalCardElevation? = null,
    border: BorderStroke? = null,
    enabled: Boolean = true,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    MiuixCard(
        modifier = modifier,
        colors = colors,
        onClick = if (enabled) onClick else null,
        content = content
    )
}

@Composable
fun Surface(
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = androidx.compose.ui.graphics.RectangleShape,
    color: Color = MiuixTheme.colorScheme.surface,
    contentColor: Color = MiuixTheme.colorScheme.onSurface,
    tonalElevation: Dp = 0.dp,
    shadowElevation: Dp = 0.dp,
    border: BorderStroke? = null,
    content: @Composable () -> Unit
) {
    if (onClick != null) {
        MiuixSurface(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            color = color,
            contentColor = contentColor,
            border = border,
            shadowElevation = shadowElevation,
            content = content
        )
    } else {
        MiuixSurface(
            modifier = modifier,
            shape = shape,
            color = color,
            contentColor = contentColor,
            border = border,
            shadowElevation = shadowElevation,
            content = content
        )
    }
}

object SwitchDefaults {
    @Composable
    fun colors(
        checkedThumbColor: Color = MiuixTheme.colorScheme.onPrimary,
        checkedTrackColor: Color = MiuixTheme.colorScheme.primary,
        uncheckedThumbColor: Color = MiuixTheme.colorScheme.onSecondary,
        uncheckedTrackColor: Color = MiuixTheme.colorScheme.secondary,
        disabledCheckedThumbColor: Color = MiuixTheme.colorScheme.disabledOnPrimary,
        disabledUncheckedThumbColor: Color = MiuixTheme.colorScheme.disabledOnSecondary,
        disabledCheckedTrackColor: Color = MiuixTheme.colorScheme.disabledPrimary,
        disabledUncheckedTrackColor: Color = MiuixTheme.colorScheme.disabledSecondary
    ): MiuixSwitchColors = MiuixSwitchDefaults.switchColors(
        checkedThumbColor = checkedThumbColor,
        checkedTrackColor = checkedTrackColor,
        uncheckedThumbColor = uncheckedThumbColor,
        uncheckedTrackColor = uncheckedTrackColor,
        disabledCheckedThumbColor = disabledCheckedThumbColor,
        disabledUncheckedThumbColor = disabledUncheckedThumbColor,
        disabledCheckedTrackColor = disabledCheckedTrackColor,
        disabledUncheckedTrackColor = disabledUncheckedTrackColor
    )
}

@Composable
fun Switch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    thumbContent: (@Composable () -> Unit)? = null,
    enabled: Boolean = true,
    colors: MiuixSwitchColors = MiuixSwitchDefaults.switchColors()
) {
    MiuixSwitch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        colors = colors,
        enabled = enabled
    )
}

object SliderDefaults {
    @Composable
    fun colors(
        thumbColor: Color = MiuixTheme.colorScheme.onPrimary,
        activeTrackColor: Color = MiuixTheme.colorScheme.primary,
        inactiveTrackColor: Color = MiuixTheme.colorScheme.sliderBackground,
        disabledThumbColor: Color = MiuixTheme.colorScheme.disabledOnPrimary,
        disabledActiveTrackColor: Color = MiuixTheme.colorScheme.disabledPrimarySlider,
        disabledInactiveTrackColor: Color = MiuixTheme.colorScheme.disabledSecondary
    ): MiuixSliderColors = MiuixSliderDefaults.sliderColors(
        thumbColor = thumbColor,
        foregroundColor = activeTrackColor,
        backgroundColor = inactiveTrackColor,
        disabledThumbColor = disabledThumbColor,
        disabledForegroundColor = disabledActiveTrackColor,
        disabledBackgroundColor = disabledInactiveTrackColor
    )
}

@Composable
fun Slider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    steps: Int = 0,
    onValueChangeFinished: (() -> Unit)? = null,
    colors: MiuixSliderColors = MiuixSliderDefaults.sliderColors()
) {
    MiuixSlider(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        enabled = enabled,
        valueRange = valueRange,
        steps = steps,
        onValueChangeFinished = onValueChangeFinished,
        colors = colors
    )
}

@Composable
fun CircularProgressIndicator(
    modifier: Modifier = Modifier,
    progress: Float? = null,
    color: Color = MiuixTheme.colorScheme.primary,
    strokeWidth: Dp = 4.dp,
    trackColor: Color = MiuixTheme.colorScheme.secondaryContainer,
    colors: MiuixProgressIndicatorColors? = null
) {
    val usedColors = colors ?: MiuixProgressIndicatorDefaults.progressIndicatorColors(
        foregroundColor = color,
        backgroundColor = trackColor
    )
    MiuixCircularProgressIndicator(
        modifier = modifier,
        progress = progress,
        colors = usedColors,
        strokeWidth = strokeWidth
    )
}

@Composable
fun LinearProgressIndicator(
    modifier: Modifier = Modifier,
    progress: Any? = null,
    color: Color = MiuixTheme.colorScheme.primary,
    trackColor: Color = MiuixTheme.colorScheme.secondaryContainer,
    colors: MiuixProgressIndicatorColors? = null
) {
    val resolved = when (progress) {
        is Float -> progress
        is Function0<*> -> (progress as () -> Float).invoke()
        else -> null
    }
    val usedColors = colors ?: MiuixProgressIndicatorDefaults.progressIndicatorColors(
        foregroundColor = color,
        backgroundColor = trackColor
    )
    MiuixLinearProgressIndicator(modifier = modifier, progress = resolved, colors = usedColors)
}

@Composable
fun FilterChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null,
    colors: MiuixCardColors? = null
) {
    val chipColors = colors ?: CardDefaults.cardColors(
        containerColor = if (selected) MiuixTheme.colorScheme.primary.copy(alpha = 0.16f)
        else MiuixTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)
    )
    MiuixCard(
        modifier = modifier
            .defaultMinSize(minHeight = 36.dp)
            .clickable(enabled = enabled, onClick = onClick),
        colors = chipColors,
        insideMargin = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            leadingIcon?.invoke()
            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.Center) { label() }
        }
    }
}

object OutlinedTextFieldDefaults {
    @Composable
    fun colors(
        focusedBorderColor: Color = MiuixTheme.colorScheme.primary,
        unfocusedBorderColor: Color = MiuixTheme.colorScheme.outline,
        disabledBorderColor: Color = MiuixTheme.colorScheme.outline.copy(alpha = 0.5f),
        errorBorderColor: Color = MiuixTheme.colorScheme.error,
        focusedLabelColor: Color = MiuixTheme.colorScheme.primary,
        unfocusedLabelColor: Color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
        disabledLabelColor: Color = MiuixTheme.colorScheme.disabledOnSurface,
        placeholderColor: Color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
        focusedContainerColor: Color = MiuixTheme.colorScheme.surface,
        unfocusedContainerColor: Color = MiuixTheme.colorScheme.surface,
        disabledContainerColor: Color = MiuixTheme.colorScheme.surface,
        cursorColor: Color = MiuixTheme.colorScheme.primary,
        focusedTextColor: Color = MiuixTheme.colorScheme.onSurface,
        unfocusedTextColor: Color = MiuixTheme.colorScheme.onSurface,
        disabledTextColor: Color = MiuixTheme.colorScheme.disabledOnSurface
    ): MiuixTextFieldColors = MiuixTextFieldDefaults.textFieldColors(
        backgroundColor = focusedContainerColor,
        labelColor = focusedLabelColor,
        borderColor = focusedBorderColor
    )
}

@Composable
fun OutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    shape: Shape? = null,
    label: (@Composable () -> Unit)? = null,
    placeholder: (@Composable () -> Unit)? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    textStyle: TextStyle = MiuixTheme.textStyles.main,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = false,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    minLines: Int = 1,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    colors: MiuixTextFieldColors = OutlinedTextFieldDefaults.colors()
) {
    Column(modifier = modifier) {
        if (label != null) {
            CompositionLocalProvider(LocalContentColor provides colors.labelColor) { label() }
        }
        MiuixTextField(
            value = value,
            onValueChange = onValueChange,
            colors = colors,
            label = if (placeholder == null && value.isEmpty() && label != null) "" else "",
            enabled = enabled,
            readOnly = readOnly,
            textStyle = textStyle,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            singleLine = singleLine,
            maxLines = maxLines,
            minLines = minLines,
            visualTransformation = visualTransformation
        )
        if (placeholder != null && value.isEmpty()) {
            CompositionLocalProvider(LocalContentColor provides MiuixTheme.colorScheme.onSurfaceVariantSummary) {
                placeholder()
            }
        }
    }
}

@Composable
fun AlertDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: (@Composable () -> Unit)? = null,
    icon: (@Composable () -> Unit)? = null,
    title: (@Composable () -> Unit)? = null,
    text: (@Composable () -> Unit)? = null,
    shape: Shape? = null,
    containerColor: Color = MiuixTheme.colorScheme.surfaceContainer,
    properties: DialogProperties = DialogProperties()
) {
    Dialog(onDismissRequest = onDismissRequest, properties = properties) {
        MiuixCard(
            modifier = modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(vertical = 16.dp),
            colors = CardDefaults.cardColors(containerColor = containerColor),
            insideMargin = PaddingValues(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                icon?.invoke()
                title?.invoke()
                text?.invoke()
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    dismissButton?.invoke()
                    confirmButton()
                }
            }
        }
    }
}


object CheckboxDefaults {
    @Composable
    fun colors(
        checkedColor: Color = MiuixTheme.colorScheme.primary,
        uncheckedColor: Color = MiuixTheme.colorScheme.secondary,
        checkmarkColor: Color = MiuixTheme.colorScheme.onPrimary,
        disabledCheckedColor: Color = MiuixTheme.colorScheme.disabledPrimary,
        disabledUncheckedColor: Color = MiuixTheme.colorScheme.disabledSecondary,
        disabledCheckmarkColor: Color = MiuixTheme.colorScheme.disabledOnPrimary
    ): MiuixCheckboxColors = MiuixCheckboxDefaults.checkboxColors(
        checkedForegroundColor = checkmarkColor,
        checkedBackgroundColor = checkedColor,
        uncheckedBackgroundColor = uncheckedColor,
        disabledCheckedForegroundColor = disabledCheckmarkColor,
        disabledCheckedBackgroundColor = disabledCheckedColor,
        disabledUncheckedBackgroundColor = disabledUncheckedColor
    )
}

@Composable
fun Checkbox(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: MiuixCheckboxColors = CheckboxDefaults.colors()
) {
    MiuixCheckbox(
        state = if (checked) ToggleableState.On else ToggleableState.Off,
        onClick = if (onCheckedChange == null) null else ({ onCheckedChange(!checked) }),
        modifier = modifier,
        colors = colors,
        enabled = enabled
    )
}

object RadioButtonDefaults {
    @Composable
    fun colors(
        selectedColor: Color = MiuixTheme.colorScheme.primary,
        disabledSelectedColor: Color = MiuixTheme.colorScheme.disabledPrimary
    ): MiuixRadioButtonColors = MiuixRadioButtonDefaults.radioButtonColors(
        selectedColor = selectedColor,
        disabledSelectedColor = disabledSelectedColor
    )
}

@Composable
fun RadioButton(
    selected: Boolean,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: MiuixRadioButtonColors = RadioButtonDefaults.colors()
) {
    MiuixRadioButton(
        selected = selected,
        onClick = onClick,
        modifier = modifier,
        colors = colors,
        enabled = enabled
    )
}
