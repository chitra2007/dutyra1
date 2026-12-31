package com.dutyra.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dutyra.app.data.LearningArticle
import com.dutyra.app.data.LearningLesson
import com.dutyra.app.data.LessonsRepository

private data class RealLifeExampleItem(
    val id: Int,
    val clause: String,
    val situation: String,
    val action: String
)

private val realLifeExamples = listOf(
    RealLifeExampleItem(1, "51A(a)", "At a cinema or public event", "Stand respectfully when the National Anthem plays."),
    RealLifeExampleItem(2, "51A(e)", "In your neighbourhood", "Celebrate diverse festivals and speak out against gender bias."),
    RealLifeExampleItem(3, "51A(g)", "At home & outdoors", "Turn off running taps, segregate waste, and avoid single-use plastic."),
    RealLifeExampleItem(4, "51A(h)", "On social media", "Fact-check forwarded messages before sharing them."),
    RealLifeExampleItem(5, "51A(i)", "While travelling", "Keep public buses, trains, and stations clean and damage-free."),
    RealLifeExampleItem(6, "51A(k)", "In your community", "Encourage and support children aged 6–14 to attend school.")
)

@Composable
fun LessonsScreen(
    lessons: List<LearningLesson>,
    completedLessonIds: Set<Int> = emptySet(),
    onToggleLessonCompleted: (Int) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var expandedId by remember { mutableStateOf<Int?>(lessons.firstOrNull()?.id) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Constitutional Lessons",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Short, focused lessons to help you understand and apply Article 51A.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(lessons, key = { it.id }) { lesson ->
            val isExpanded = expandedId == lesson.id
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        expandedId = if (isExpanded) null else lesson.id
                    },
                shape = RoundedCornerShape(14.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = lesson.duration,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = lesson.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = if (isExpanded) "Collapse" else "Expand"
                        )
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Column(modifier = Modifier.padding(top = 12.dp)) {
                            Text(
                                text = lesson.summary,
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            lesson.keyPoints.forEach { point ->
                                Text(
                                    text = "• $point",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(vertical = 2.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            val lessonDone = completedLessonIds.contains(lesson.id)
                            OutlinedButton(
                                onClick = { onToggleLessonCompleted(lesson.id) },
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(if (lessonDone) "Completed ✓" else "Mark Lesson Complete")
                            }
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Learning Articles",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }

        items(LessonsRepository.articles, key = { "article_${it.id}" }) { article ->
            ArticleCard(article = article)
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Real-Life Examples",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Everyday situations where you can practice Article 51A.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(realLifeExamples, key = { "example_${it.id}" }) { example ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "${example.clause} • ${example.situation}",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = example.action,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun ArticleCard(article: LearningArticle) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "${article.category} • ${article.readTime}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = article.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = article.intro,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                lineHeight = 22.sp
            )
            article.paragraphs.forEach { paragraph ->
                Text(
                    text = paragraph,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 22.sp
                )
            }
        }
    }
}
