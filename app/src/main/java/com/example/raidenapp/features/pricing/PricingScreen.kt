package com.example.raidenapp.features.pricing

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.raidenapp.data.MockData
import com.example.raidenapp.data.model.Plan
import com.example.raidenapp.data.model.PlanFeature
import com.example.raidenapp.ui.theme.*

@Composable
fun PricingScreen(
    viewModel: PricingViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PricingScreenContent(
        uiState = uiState,
        onPlanSelected = { planId ->
            viewModel.selectPlan(planId)
        },
        onContinueClicked = {
        }
    )
}

@Composable
fun PricingScreenContent(
    uiState: PricingUiState,
    onPlanSelected: (String) -> Unit,
    onContinueClicked: () -> Unit
) {
    val selectedPlan = uiState.plans.find { it.id == uiState.selectedPlanId }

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
                enter = fadeIn() + slideInVertically(initialOffsetY = { it / 10 })
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(vertical = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Choose your plan",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(vertical = 32.dp)
                    )

                    PlanSelector(
                        plans = uiState.plans,
                        selectedPlanId = uiState.selectedPlanId,
                        onPlanSelected = onPlanSelected
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    if (selectedPlan != null) {
                        FeatureList(plan = selectedPlan)
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    ContinueButton(
                        planName = selectedPlan?.name ?: "Free Plan",
                        onClick = onContinueClicked
                    )

                    FooterLinks()
                }
            }
        }
    }
}

@Composable
fun PlanSelector(
    plans: List<Plan>,
    selectedPlanId: String,
    onPlanSelected: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        plans.forEach { plan ->
            PlanToggleCard(
                plan = plan,
                isSelected = plan.id == selectedPlanId,
                onClick = { onPlanSelected(plan.id) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun PlanToggleCard(
    plan: Plan,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val animSpec = tween<Color>(300)

    val borderColor by animateColorAsState(
        targetValue = if (isSelected) SelectedBorder else UnselectedBorder,
        animationSpec = animSpec, label = "borderColor"
    )

    val backgroundColor by animateColorAsState(
        targetValue = if (isSelected) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.background,
        animationSpec = animSpec, label = "backgroundColor"
    )

    val titleColor by animateColorAsState(
        targetValue = if (isSelected) SelectedPlanText else UnselectedPlanText,
        animationSpec = animSpec, label = "titleColor"
    )

    Card(
        modifier = modifier
            .height(130.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderColor),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(if (isSelected) 8.dp else 0.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = plan.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = titleColor
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isSelected || plan.id == "free") plan.period else plan.price,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }
    }
}

@Composable
fun FeatureList(plan: Plan) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
    ) {
        Text(
            text = "${plan.name.replaceFirstChar { it.uppercase() }} Plan Features",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        plan.features.forEach { feature ->
            FeatureItem(feature = feature)
        }
    }
}

@Composable
fun FeatureItem(feature: PlanFeature) {
    val icon = if (feature.isIncluded) Icons.Filled.CheckCircle else Icons.Outlined.Cancel
    val tint = if (feature.isIncluded) VibrantPurple else IconTint
    val textColor = if (feature.isIncluded) TextPrimary else TextSecondary

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = feature.description,
            style = MaterialTheme.typography.bodyMedium,
            color = textColor
        )
    }
}

@Composable
fun ContinueButton(planName: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(16.dp),
        contentPadding = PaddingValues(0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(PrimaryGradient)
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Continue with $planName",
                style = MaterialTheme.typography.labelLarge,
                color = ButtonText
            )
        }
    }
}

@Composable
fun FooterLinks() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 24.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        TextButton(onClick = { }) {
            Text("Terms", color = TextSecondary, fontSize = 12.sp)
        }
        TextButton(onClick = { }) {
            Text("Restore Purchase", color = TextSecondary, fontSize = 12.sp)
        }
        TextButton(onClick = { }) {
            Text("Privacy", color = TextSecondary, fontSize = 12.sp)
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun PricingScreenPreview() {
    val previewState = PricingUiState(
        isLoading = false,
        plans = MockData.plans,
        selectedPlanId = "free"
    )

    RidanAppTheme {
        PricingScreenContent(
            uiState = previewState,
            onPlanSelected = {},
            onContinueClicked = {}
        )
    }
}