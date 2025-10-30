package com.example.raidenapp.features.socialproof

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarHalf
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.raidenapp.data.model.Partner
import com.example.raidenapp.data.model.Testimonial
import com.example.raidenapp.data.model.User
import com.example.raidenapp.ui.theme.GoldStar
import com.example.raidenapp.ui.theme.RidanAppTheme
import com.example.raidenapp.ui.theme.TextSecondary
import kotlin.math.roundToInt

@Composable
fun SocialProofScreen(
    viewModel: SocialProofViewModel = viewModel(),
    onNavigateToPricing: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    SocialProofScreenContent(
        uiState = uiState,
        onNavigateToPricing = onNavigateToPricing
    )
}

@Composable
fun SocialProofScreenContent(
    uiState: SocialProofUiState,
    onNavigateToPricing: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        if (uiState.isLoading) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                CircularProgressIndicator()
            }
        } else {
            AnimatedVisibility(
                visible = !uiState.isLoading,
                enter = fadeIn(animationSpec = tween(500)) + slideInVertically(
                    initialOffsetY = { it / 10 },
                    animationSpec = tween(500)
                )
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    contentPadding = PaddingValues(vertical = 16.dp)
                ) {
                    item {
                        Text(
                            text = "Bringing the tools\nwe wish we had",
                            style = MaterialTheme.typography.displayMedium,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 32.dp)
                        )
                    }

                    item {
                        MarqueePartners(partners = uiState.partners)
                    }

                    item {
                        Spacer(modifier = Modifier.height(32.dp))
                        RatingSection()
                        Spacer(modifier = Modifier.height(16.dp))

                        TextButton(onClick = onNavigateToPricing) {
                            Text("Enjoying Ridan? (Tap to see pricing)")
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    items(uiState.testimonials) { testimonial ->
                        TestimonialCard(
                            testimonial = testimonial,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                        )
                    }

                    item {
                        Spacer(modifier = Modifier.height(40.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun MarqueePartners(partners: List<Partner>) {
    if (partners.isEmpty()) return

    val infiniteTransition = rememberInfiniteTransition(label = "marquee")
    var totalContentWidthPx by remember { mutableStateOf(0) }

    val duplicatedPartners = remember(partners) {
        if (partners.size < 5) {
            partners + partners + partners
        } else {
            partners + partners
        }
    }

    val duration = (totalContentWidthPx * 15).coerceAtLeast(1000)

    val offset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = if (totalContentWidthPx > 0) -totalContentWidthPx.toFloat() else 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(duration, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ), label = "marqueeOffset"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .clip(RoundedCornerShape(0.dp))
    ) {
        Row(
            modifier = Modifier
                .onSizeChanged { size: IntSize ->
                    totalContentWidthPx = size.width / (duplicatedPartners.size / partners.size)
                }
                .offset { IntOffset(offset.roundToInt(), 0) },
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            duplicatedPartners.forEach { partner ->
                PartnerCard(name = partner.name)
            }
        }
    }
}


@Composable
fun PartnerCard(name: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .height(60.dp)
            .width(IntrinsicSize.Min)
            .wrapContentWidth(align = Alignment.CenterHorizontally),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = name,
                style = MaterialTheme.typography.titleMedium,
                color = TextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun RatingSection() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(horizontal = 20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.Star, contentDescription = null, tint = GoldStar)
            Icon(Icons.Filled.Star, contentDescription = null, tint = GoldStar)
            Icon(Icons.Filled.Star, contentDescription = null, tint = GoldStar)
            Icon(Icons.Filled.Star, contentDescription = null, tint = GoldStar)
            Icon(Icons.Filled.StarHalf, contentDescription = null, tint = GoldStar)
        }

        Text(
            text = "4.8",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.width(8.dp))

        Box(modifier = Modifier.width(80.dp)) {
            val urls = listOf(
                "https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?q=80&w=100",
                "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?q=80&w=100",
                "https://images.unsplash.com/photo-1494790108377-be9c29b29330?q=80&w=100"
            )
            urls.forEachIndexed { index, url ->
                AsyncImage(
                    model = url,
                    contentDescription = "User avatar",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(start = (index * 20).dp)
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surface)
                        .border(
                            1.dp,
                            MaterialTheme.colorScheme.background,
                            CircleShape
                        )
                )
            }
        }

        Text(
            text = "1500+ satisfied users",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
    }
}

@Composable
fun TestimonialCard(testimonial: Testimonial, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = testimonial.quote,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 24.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(testimonial.user.avatarUrl)
                        .crossfade(true)
                        .build(),
                    contentDescription = testimonial.user.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.Gray)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = testimonial.user.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = testimonial.user.role,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun SocialProofScreenPreview() {

    val previewState = SocialProofUiState(
        isLoading = false,
        partners = listOf(
            Partner("1", "IITB"),
            Partner("2", "CMU"),
            Partner("3", "Stanford"),
            Partner("4", "Harvard"),
            Partner("5", "Y Combinator")
        ),
        testimonials = listOf(
            Testimonial(
                id = "t1",
                quote = "This app helped me reduce my screen time drastically. I no longer feel trapped by endless scrolling on social media.",
                user = User(
                    name = "Alice Johnson",
                    role = "Content Writer",
                    avatarUrl = "https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?q=80&w=200"
                )
            ),
            Testimonial(
                id = "t2",
                quote = "I used to waste hours daily on adult content. Thanks to this app, I finally broke free.",
                user = User(
                    name = "Michael Smith",
                    role = "Software Engineer",
                    avatarUrl = "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?q=80&w=200"
                )
            )
        )
    )

    RidanAppTheme {
        SocialProofScreenContent(
            uiState = previewState,
            onNavigateToPricing = {}
        )
    }
}