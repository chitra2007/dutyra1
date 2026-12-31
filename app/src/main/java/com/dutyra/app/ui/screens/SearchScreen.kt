package com.dutyra.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.dutyra.app.data.FundamentalDuty
import com.dutyra.app.data.LearningLesson

private data class EducationalFact(
    val id: Int,
    val title: String,
    val detail: String
)

private val educationalFacts = listOf(
    EducationalFact(
        1,
        "Part IVA • Article 51A",
        "Fundamental Duties are listed in Part IVA of the Constitution of India under Article 51A."
    ),
    EducationalFact(
        2,
        "42nd Constitutional Amendment (1976)",
        "The original 10 Fundamental Duties were added in 1976 on the recommendation of the Swaran Singh Committee."
    ),
    EducationalFact(
        3,
        "86th Constitutional Amendment (2002)",
        "Added the 11th Fundamental Duty, Article 51A(k), requiring parents/guardians to provide education for children aged 6–14."
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    duties: List<FundamentalDuty>,
    lessons: List<LearningLesson>,
    onDutyClick: (Int) -> Unit,
    onBack: () -> Unit
) {
    var query by remember { mutableStateOf("") }

    val matchingDuties = remember(duties, query) {
        if (query.isBlank()) duties
        else duties.filter { duty ->
            duty.title.contains(query, ignoreCase = true) ||
                duty.clause.contains(query, ignoreCase = true) ||
                duty.constitutionalText.contains(query, ignoreCase = true) ||
                duty.simpleExplanation.contains(query, ignoreCase = true) ||
                duty.realLifeExample.contains(query, ignoreCase = true) ||
                duty.category.label.contains(query, ignoreCase = true)
        }
    }

    val matchingLessons = remember(lessons, query) {
        if (query.isBlank()) lessons
        else lessons.filter { lesson ->
            lesson.title.contains(query, ignoreCase = true) ||
                lesson.summary.contains(query, ignoreCase = true) ||
                lesson.keyPoints.any { it.contains(query, ignoreCase = true) }
        }
    }

    val matchingFacts = remember(query) {
        if (query.isBlank()) educationalFacts
        else educationalFacts.filter { fact ->
            fact.title.contains(query, ignoreCase = true) ||
                fact.detail.contains(query, ignoreCase = true)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Search") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Search duties, clauses, or lessons...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Default.Close, contentDescription = "Clear")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )
            }

            if (matchingDuties.isNotEmpty()) {
                item {
                    Text(
                        text = "Fundamental Duties (${matchingDuties.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(matchingDuties, key = { "duty_${it.id}" }) { duty ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onDutyClick(duty.id) },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "${duty.clause} • ${duty.title}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = duty.simpleExplanation,
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            if (matchingLessons.isNotEmpty()) {
                item {
                    Text(
                        text = "Learning Lessons (${matchingLessons.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(matchingLessons, key = { "lesson_${it.id}" }) { lesson ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                        )
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = lesson.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = lesson.summary,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            lesson.keyPoints.firstOrNull()?.let { point ->
                                Text(
                                    text = "• $point",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }

            if (matchingFacts.isNotEmpty()) {
                item {
                    Text(
                        text = "Educational Information (${matchingFacts.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(matchingFacts, key = { "fact_${it.id}" }) { fact ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                        )
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = fact.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = fact.detail,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }
            }

            if (matchingDuties.isEmpty() && matchingLessons.isEmpty() && matchingFacts.isEmpty()) {
                item {
                    Text(
                        text = "No duties or lessons matched \"$query\".",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
