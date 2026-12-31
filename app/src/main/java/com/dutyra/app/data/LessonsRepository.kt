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

    val articles: List<LearningArticle> = listOf(
        LearningArticle(
            id = 1,
            title = "How Article 51A Became Part of Our Constitution",
            category = "Constitutional History",
            readTime = "3 min read",
            intro = "When the Constitution of India came into effect in 1950, it listed Fundamental Rights—but not Fundamental Duties.",
            paragraphs = listOf(
                "In 1976, the Swaran Singh Committee recommended adding a dedicated chapter on Fundamental Duties so citizens would remember their responsibilities alongside their rights.",
                "Through the 42nd Constitutional Amendment Act, 1976, Part IVA (Article 51A) was introduced with 10 Fundamental Duties. Later, the 86th Amendment Act, 2002 added the 11th duty on child education."
            )
        ),
        LearningArticle(
            id = 2,
            title = "Why Scientific Temper Matters in Everyday Life",
            category = "Critical Thinking",
            readTime = "3 min read",
            intro = "Article 51A(h) encourages every citizen to develop scientific temper, humanism, and the spirit of inquiry and reform.",
            paragraphs = listOf(
                "Scientific temper does not mean you have to be a scientist. It means asking questions, checking facts before believing rumours, and making decisions based on evidence.",
                "Combined with humanism, it teaches us to use knowledge with empathy—improving public health, education, and social harmony."
            )
        )
    )
}

data class LearningArticle(
    val id: Int,
    val title: String,
    val category: String,
    val readTime: String,
    val intro: String,
    val paragraphs: List<String>
)
