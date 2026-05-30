package com.cleartalk.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.cleartalk.app.ui.theme.ParchmentDark
import com.cleartalk.app.ui.theme.ParchmentLight
import com.cleartalk.app.ui.theme.Radius
import com.cleartalk.app.ui.theme.ScriptBorderDark
import com.cleartalk.app.ui.theme.ScriptBorderLight
import com.cleartalk.app.ui.theme.Spacing

/**
 * A document-style card for displaying script sections.
 * Designed to feel like a proper written document — warm parchment background,
 * clear section labels, and generous reading typography.
 */
@Composable
fun ScriptCard(
    label: String,
    content: String,
    modifier: Modifier = Modifier,
    sectionNumber: Int? = null
) {
    val isDark = isSystemInDarkTheme()
    val backgroundColor = if (isDark) ParchmentDark else ParchmentLight
    val borderColor = if (isDark) ScriptBorderDark else ScriptBorderLight

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Radius.md),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, borderColor),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Spacing.xl)
        ) {
            // Section header
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (sectionNumber != null) {
                    Text(
                        text = "$sectionNumber",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
                    )
                    Spacer(modifier = Modifier.width(Spacing.sm))
                }
                Text(
                    text = label.uppercase(),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    letterSpacing = MaterialTheme.typography.labelLarge.letterSpacing
                )
            }

            Spacer(modifier = Modifier.height(Spacing.md))

            HorizontalDivider(
                color = borderColor,
                thickness = 0.5.dp
            )

            Spacer(modifier = Modifier.height(Spacing.lg))

            // Script content — generous line height for readability
            Text(
                text = "\"$content\"",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontStyle = FontStyle.Italic,
                    lineHeight = MaterialTheme.typography.bodyLarge.lineHeight
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
