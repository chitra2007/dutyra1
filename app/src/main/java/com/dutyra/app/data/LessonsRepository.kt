package com.dutyra.app.data

data class LearningLesson(
    val id: Int,
    val title: String,
    val duration: String,
    val summary: String,
    val keyPoints: List<String>
)

object LessonsRepository {
    val lessons: List<LearningLesson> = listOf(
        LearningLesson(
            id = 1,
            title = "Why Fundamental Duties Matter",
            duration = "3 min read",
            summary = "Fundamental Duties remind every citizen that enjoying constitutional rights comes with shared civic responsibilities.",
            keyPoints = listOf(
                "Added by the 42nd Constitutional Amendment Act, 1976.",
                "Inspired by the recommendation of the Swaran Singh Committee.",
                "Serve as a moral compass for citizens to strengthen democracy."
            )
        ),
        LearningLesson(
            id = 2,
            title = "Rights vs. Duties: Finding the Balance",
            duration = "4 min read",
            summary = "Fundamental Rights (Part III) protect individual liberty, while Fundamental Duties (Part IVA) promote collective harmony.",
            keyPoints = listOf(
                "Rights and duties are complementary—one person's duty protects another's right.",
                "Courts use Article 51A to interpret laws on environment and public order.",
                "Responsible citizenship reduces conflict and builds trust."
            )
        ),
        LearningLesson(
            id = 3,
            title = "The 86th Amendment & Right to Education",
            duration = "3 min read",
            summary = "In 2002, the 11th Fundamental Duty (51A(k)) was added alongside Article 21A to make education a shared duty.",
            keyPoints = listOf(
                "Parents and guardians must provide education to children aged 6 to 14.",
                "Connects family responsibility with the State's duty to provide free schooling.",
                "Empowers future generations to participate fully in society."
            )
        ),
        LearningLesson(
            id = 4,
            title = "Practicing Article 51A in Daily Life",
            duration = "4 min read",
            summary = "Constitutional duties are not just for Republic Day—they are practiced through small, consistent everyday actions.",
            keyPoints = listOf(
                "Conserve water, plant trees, and avoid littering (51A(g)).",
                "Verify information before sharing to nurture scientific temper (51A(h)).",
                "Respect public property and resolve disputes peacefully (51A(i))."
            )
        )
    )
}
