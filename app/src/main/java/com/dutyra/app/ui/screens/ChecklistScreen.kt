package com.dutyra.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dutyra.app.ui.theme.IndiaGreen

private data class ChecklistItem(
    val id: Int,
    val clause: String,
    val title: String,
    val subtitle: String
)

private val dailyChecklistItems = listOf(
    ChecklistItem(1, "51A(a)", "Respect National Symbols", "Honour the Constitution, National Flag, and National Anthem."),
    ChecklistItem(2, "51A(e)", "Practice Harmony & Respect", "Treat everyone with dignity regardless of background or gender."),
    ChecklistItem(3, "51A(f)", "Preserve Cultural Heritage", "Appreciate and protect local art, monuments, and traditions."),
    ChecklistItem(4, "51A(g)", "Protect Environment", "Save water, reduce plastic, and show compassion to animals."),
    ChecklistItem(5, "51A(h)", "Think Scientifically", "Verify facts before sharing news and encourage curiosity."),
    ChecklistItem(6, "51A(i)", "Safeguard Public Property", "Keep buses, trains, parks, and public spaces clean."),
    ChecklistItem(7, "51A(j)", "Strive for Excellence", "Give your best effort in your studies, work, or community.")
)

private val practicalActivities = listOf(
    ChecklistItem(101, "51A(g)", "Plant a Native Sapling", "Plant and water a tree in your neighbourhood or school."),
    ChecklistItem(102, "51A(k)", "Mentor a Younger Student", "Help a child aged 6–14 with reading or homework."),
    ChecklistItem(103, "51A(i)", "Keep Transit Clean", "Carry your own waste until you find a bin on buses or trains."),
    ChecklistItem(104, "51A(f)", "Explore Local Heritage", "Visit a local museum or monument and learn its history.")
)

@Composable
fun ChecklistScreen(
    completedIds: Set<Int>,
    onToggleItem: (Int) -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progress = completedIds.size.toFloat() / dailyChecklistItems.size

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Daily Duty Checklist",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        TextButton(onClick = onReset) {
                            Text("Reset")
                        }
                    }
                    Text(
                        text = "${completedIds.size} of ${dailyChecklistItems.size} actions completed today",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        color = IndiaGreen,
                        trackColor = MaterialTheme.colorScheme.surface
                    )
                }
            }
        }

        items(dailyChecklistItems, key = { it.id }) { item ->
            val isChecked = completedIds.contains(item.id)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggleItem(item.id) },
                shape = RoundedCornerShape(14.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .padding(14.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = isChecked,
                        onCheckedChange = { onToggleItem(item.id) }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${item.clause} • ${item.title}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = item.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Real-Life Practical Activities",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        items(practicalActivities, key = { it.id }) { activity ->
            val isChecked = completedIds.contains(activity.id)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggleItem(activity.id) },
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                )
            ) {
                Row(
                    modifier = Modifier
                        .padding(14.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = isChecked,
                        onCheckedChange = { onToggleItem(activity.id) }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${activity.clause} • ${activity.title}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = activity.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
