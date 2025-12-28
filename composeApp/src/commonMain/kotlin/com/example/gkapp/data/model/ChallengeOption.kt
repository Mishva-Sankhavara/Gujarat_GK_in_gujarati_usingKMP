package com.example.gkapp.data.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

import org.jetbrains.compose.resources.DrawableResource

data class ChallengeOption(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: DrawableResource,
    val color: Color
)
