package com.dutyra.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.dutyra.app.data.DutyCategory
import com.dutyra.app.data.FundamentalDuty
import com.dutyra.app.ui.theme.IndiaGreen

private data class DailyActivity(
    val id: Int,
    val title: String,
    val clause: String
)

private val dailyActivities = listOf(
    DailyActivity(1, "Save water & switch off unused lights", "51A(g)"),
    DailyActivity(2, "Verify facts before forwarding news", "51A(h)"),
    DailyActivity(3, "Keep public spaces clean & litter-free", "51A(i)"),
    DailyActivity(4, "Speak respectfully to everyone", "51A(e)")
)

@Composable
fun HomeScreen(
    duties: List<FundamentalDuty>,
    completedIds: Set<Int>,
    savedDutyIds: Set<Int> = emptySet(),
    completedActivityIds: Set<Int>,
    onToggleActivity: (Int) -> Unit,
    onDutyClick: (Int) -> Unit,
    onStartQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<DutyCategory?>(null) }
    var showSavedOnly by remember { mutableStateOf(false) }

    val filteredDuties = remember(duties, searchQuery, selectedCategory, showSavedOnly, savedDutyIds) {
        duties.filter { duty ->
            val matchesSaved = !showSavedOnly || savedDutyIds.contains(duty.id)
            val matchesCategory = selectedCategory == null || duty.category == selectedCategory
            val matchesQuery = searchQuery.isBlank() ||
                duty.title.contains(searchQuery, ignoreCase = true) ||
                duty.clause.contains(searchQuery, ignoreCase = true) ||
                duty.simpleExplanation.contains(searchQuery, ignoreCase = true)
            matchesSaved && matchesCategory && matchesQuery
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ProgressBanner(
                completedCount = completedIds.size,
                totalCount = duties.size
            )
        }

        item {
            Text(
                text = "Quick Actions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val nextDutyId = duties.firstOrNull { !completedIds.contains(it.id) }?.id ?: 1
                FilledTonalButton(
                    onClick = { onDutyClick(nextDutyId) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Bolt, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Next Duty")
                }
                Button(
                    onClick = onStartQuiz,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Take Quiz")
                }
            }
        }

        item {
            Text(
                text = "Daily Activities",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                dailyActivities.forEach { activity ->
                    val done = completedActivityIds.contains(activity.id)
                    Card(
                        modifier = Modifier
                            .width(210.dp)
                            .clickable { onToggleActivity(activity.id) },
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (done) IndiaGreen.copy(alpha = 0.14f)
                            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                        )
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = activity.clause,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Icon(
                                    imageVector = if (done) Icons.Filled.CheckCircle else Icons.Outlined.Circle,
                                    contentDescription = null,
                                    tint = if (done) IndiaGreen else MaterialTheme.colorScheme.outline,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = activity.title,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Learning Topics",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedCategory == null && !showSavedOnly,
                    onClick = {
                        selectedCategory = null
                        showSavedOnly = false
                    },
                    label = { Text("All (11)") }
                )
                FilterChip(
                    selected = showSavedOnly,
                    onClick = { showSavedOnly = !showSavedOnly },
                    label = { Text("Saved (${savedDutyIds.size})") }
                )
                DutyCategory.entries.forEach { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = {
                            selectedCategory = if (selectedCategory == category) null else category
                        },
                        label = { Text(category.label) }
                    )
                }
            }
        }

        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search Article 51A duties...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedCategory == null && !showSavedOnly,
                    onClick = {
                        selectedCategory = null
                        showSavedOnly = false
                    },
                    label = { Text("All (11)") }
                )
                FilterChip(
                    selected = showSavedOnly,
                    onClick = { showSavedOnly = !showSavedOnly },
                    label = { Text("Saved (${savedDutyIds.size})") }
                )
                DutyCategory.entries.forEach { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = {
                            selectedCategory = if (selectedCategory == category) null else category
                        },
                        label = { Text(category.label) }
                    )
                }
            }
        }

        items(filteredDuties, key = { it.id }) { duty ->
            DutyCard(
                duty = duty,
                isCompleted = completedIds.contains(duty.id),
                onClick = { onDutyClick(duty.id) }
            )
        }
    }
}

@Composable
private fun ProgressBanner(completedCount: Int, totalCount: Int) {
    val progress = if (totalCount > 0) completedCount.toFloat() / totalCount else 0f
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Article 51A • Fundamental Duties",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "$completedCount of $totalCount duties learned",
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

@Composable
private fun DutyCard(
    duty: FundamentalDuty,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = duty.clause,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = duty.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = duty.category.label,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.Circle,
                contentDescription = if (isCompleted) "Completed" else "Not completed",
                tint = if (isCompleted) IndiaGreen else MaterialTheme.colorScheme.outline
            )
        }
    }
}
