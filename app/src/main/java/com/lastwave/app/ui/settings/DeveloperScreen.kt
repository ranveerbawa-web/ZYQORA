package com.lastwave.app.ui.settings

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.lastwave.app.R
import com.lastwave.app.ui.common.ExpressiveHeader
import com.lastwave.app.ui.common.adaptiveContentWidth

private const val YOUTUBE_URL = "https://youtube.com/@ranveer_gaming17"
private const val INSTAGRAM_MAIN_URL = "https://www.instagram.com/ranveerbawa17"
private const val INSTAGRAM_DEV_URL = "https://www.instagram.com/dev.ranveerbawa"
private const val DISCORD_USERNAME = "ranveerbawa"

private val YouTubeRed = Color(0xFFFF0000)
private val DiscordBlurple = Color(0xFF5865F2)
private val InstagramBrush = Brush.linearGradient(
    listOf(Color(0xFF833AB4), Color(0xFFFD1D1D), Color(0xFFFCB045)),
)
private val ButtonShape = RoundedCornerShape(20.dp)

@Composable
fun DeveloperScreen(onBack: () -> Unit) {
    val context = LocalContext.current

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .adaptiveContentWidth(maxWidth = 860.dp)
                .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal)),
        ) {
            ExpressiveHeader(
                title = "About Developer",
                subtitle = "Ranveer Bawa",
                onBack = onBack,
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // ---- Profile card ----
                Card(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        Modifier.fillMaxWidth().padding(vertical = 24.dp, horizontal = 20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Box(
                            Modifier
                                .size(72.dp)
                                .clip(CircleShape)
                                .background(colorResource(R.color.ic_launcher_background)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_launcher_logo),
                                contentDescription = "ZYQORA",
                                tint = Color.Unspecified,
                                modifier = Modifier.size(72.dp),
                            )
                        }
                        Spacer(Modifier.height(12.dp))
                        Text("Ranveer Bawa", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Developer of ZYQORA",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    }
                }

                SectionTitle("Follow me")

                // ---- YouTube ----
                SocialButton(
                    title = "YouTube",
                    subtitle = "@ranveer_gaming17",
                    background = { Modifier.background(YouTubeRed) },
                    icon = { YouTubeLogo(Modifier.size(34.dp)) },
                    onClick = { openUrl(context, YOUTUBE_URL) },
                )

                // ---- Instagram (main) ----
                SocialButton(
                    title = "Instagram · RanveerBawa",
                    subtitle = "Main account",
                    background = { Modifier.background(InstagramBrush) },
                    icon = { InstagramLogo(Modifier.size(30.dp)) },
                    onClick = { openUrl(context, INSTAGRAM_MAIN_URL) },
                )

                // ---- Instagram (developer) ----
                SocialButton(
                    title = "Instagram · Dev.RanveerBawa",
                    subtitle = "Developer account",
                    background = { Modifier.background(InstagramBrush) },
                    icon = { InstagramLogo(Modifier.size(30.dp)) },
                    onClick = { openUrl(context, INSTAGRAM_DEV_URL) },
                )

                // ---- Discord (username, tap to copy) ----
                SocialButton(
                    title = "Discord",
                    subtitle = "$DISCORD_USERNAME · tap to copy",
                    background = { Modifier.background(DiscordBlurple) },
                    icon = {
                        Icon(
                            Icons.AutoMirrored.Filled.Chat,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp),
                        )
                    },
                    trailing = {
                        Icon(
                            Icons.Filled.ContentCopy,
                            contentDescription = "Copy username",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp),
                        )
                    },
                    onClick = { copyToClipboard(context, "Discord username", DISCORD_USERNAME) },
                )

                SectionTitle("Donate")

                // ---- Donate / QR ----
                Card(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        Modifier.fillMaxWidth().padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Filled.Favorite,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp),
                            )
                            Spacer(Modifier.size(8.dp))
                            Text("Support ZYQORA", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "If you enjoy the app, scan this QR code to donate. Thank you!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(Modifier.height(16.dp))
                        Image(
                            painter = painterResource(R.drawable.donate_qr),
                            contentDescription = "Donate QR code",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .size(240.dp)
                                .clip(RoundedCornerShape(20.dp)),
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(start = 6.dp, top = 6.dp),
    )
}

@Composable
private fun SocialButton(
    title: String,
    subtitle: String,
    background: @Composable () -> Modifier,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    trailing: (@Composable () -> Unit)? = null,
) {
    Box(
        Modifier
            .fillMaxWidth()
            .clip(ButtonShape)
            .then(background())
            .clickable(onClick = onClick),
    ) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(Modifier.size(40.dp), contentAlignment = Alignment.Center) { icon() }
            Column(Modifier.weight(1f)) {
                Text(title, color = Color.White, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(subtitle, color = Color.White.copy(alpha = 0.88f), style = MaterialTheme.typography.bodySmall)
            }
            trailing?.invoke()
        }
    }
}

/** White rounded rectangle with a red play triangle (YouTube-style mark). */
@Composable
private fun YouTubeLogo(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height * 0.72f
        val top = (size.height - h) / 2f
        drawRoundRect(
            color = Color.White,
            topLeft = Offset(0f, top),
            size = Size(w, h),
            cornerRadius = CornerRadius(h * 0.3f, h * 0.3f),
        )
        val tri = Path().apply {
            moveTo(w * 0.40f, top + h * 0.25f)
            lineTo(w * 0.40f, top + h * 0.75f)
            lineTo(w * 0.68f, top + h * 0.5f)
            close()
        }
        drawPath(tri, YouTubeRed)
    }
}

/** White outlined camera glyph (Instagram-style mark). */
@Composable
private fun InstagramLogo(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val stroke = size.minDimension * 0.09f
        drawRoundRect(
            color = Color.White,
            topLeft = Offset(stroke / 2, stroke / 2),
            size = Size(size.width - stroke, size.height - stroke),
            cornerRadius = CornerRadius(size.width * 0.3f, size.width * 0.3f),
            style = Stroke(width = stroke),
        )
        drawCircle(
            color = Color.White,
            radius = size.minDimension * 0.22f,
            center = center,
            style = Stroke(width = stroke),
        )
        drawCircle(
            color = Color.White,
            radius = stroke * 0.75f,
            center = Offset(size.width * 0.76f, size.height * 0.24f),
        )
    }
}

private fun openUrl(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
        if (context !is android.app.Activity) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    try {
        context.startActivity(intent)
    } catch (_: Exception) {
        Toast.makeText(context, "No app found to open this link", Toast.LENGTH_SHORT).show()
    }
}

private fun copyToClipboard(context: Context, label: String, text: String) {
    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager ?: return
    cm.setPrimaryClip(ClipData.newPlainText(label, text))
    Toast.makeText(context, "Copied: $text", Toast.LENGTH_SHORT).show()
}
