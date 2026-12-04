@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.example.taskpro.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.taskpro.R
import com.example.taskpro.ui.components.BackHeader
import com.example.taskpro.ui.theme.Blue

const val APP_VERSION = "2.0"

private data class TeamMember(val name: String, val studentId: String, val role: String)

private val team = listOf(
    TeamMember("Martins Maduabuchi", "101496696", "Project coordination, Dashboard UI, integration"),
    TeamMember("Hooman Abedi", "101570367", "Course screens, local storage, data model"),
    TeamMember("Bak Aghedo", "101534808", "Navigation, task screens, validation"),
    TeamMember("Winthrop Oviosun", "101488307", "Testing, documentation, UI review")
)

private val builtWith = listOf(
    "Kotlin & Jetpack Compose (Material 3)",
    "Navigation Compose",
    "Room database (offline storage)",
    "AlarmManager notifications",
    "Nager.Date public holidays API (date.nager.at)"
)

/** About screen: app info and the names of all team members. */
@Composable
fun AboutScreen(onBack: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        BackHeader("About", onBack)

        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                Modifier.size(96.dp).background(Blue, RoundedCornerShape(26.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(painterResource(R.drawable.ic_launcher_foreground), contentDescription = "TaskPro logo",
                    modifier = Modifier.size(96.dp))
            }
            Spacer(Modifier.height(10.dp))
            Text("TaskPro – Student Planner", style = MaterialTheme.typography.titleLarge)
            Text("Version $APP_VERSION", color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(6.dp))
            Text(
                "Keep every course, assignment, quiz and deadline in one place, and get reminded before things are due.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 12.dp)
            )
        }

        AboutCard("Team P34 – COMP3074") {
            team.forEachIndexed { index, member ->
                if (index > 0) HorizontalDivider(Modifier.padding(vertical = 8.dp))
                Text(member.name, fontWeight = FontWeight.SemiBold)
                Text("Student ID: ${member.studentId}", style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(member.role, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        AboutCard("Built with") {
            builtWith.forEach { Text("• $it", style = MaterialTheme.typography.bodyMedium) }
        }

        Text(
            "George Brown College • Fall 2026",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
private fun AboutCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(18.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(10.dp))
            content()
        }
    }
}
