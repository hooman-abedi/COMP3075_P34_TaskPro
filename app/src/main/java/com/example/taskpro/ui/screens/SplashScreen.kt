package com.example.taskpro.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.taskpro.R
import com.example.taskpro.ui.theme.Blue
import kotlinx.coroutines.delay

/** Splash screen with the app logo, shown for a moment when the app starts. */
@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val finish by rememberUpdatedState(onFinished)
    LaunchedEffect(Unit) {
        delay(1400)
        finish()
    }
    Box(Modifier.fillMaxSize().background(Blue), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = "TaskPro logo",
                modifier = Modifier.size(180.dp)
            )
            Text("TaskPro", color = Color.White, style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold)
            Text("Student Planner", color = Color.White.copy(alpha = .85f),
                style = MaterialTheme.typography.titleMedium)
        }
        Text(
            "COMP3074 • Team P34",
            color = Color.White.copy(alpha = .7f),
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 48.dp)
        )
    }
}
