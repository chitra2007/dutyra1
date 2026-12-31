package com.dutyra.app.data

object DutyRepository {

    val duties: List<FundamentalDuty> = listOf(
        FundamentalDuty(
            id = 1,
            clause = "51A(a)",
            title = "Abide by the Constitution & Respect National Symbols",
            constitutionalText = "To abide by the Constitution and respect its ideals and institutions, the National Flag and the National Anthem.",
            simpleExplanation = "Every citizen must honour the Constitution of India, its democratic institutions, the Tiranga (National Flag), and Jana Gana Mana (National Anthem).",
            realLifeExample = "Standing respectfully when the National Anthem is played and following the Flag Code of India when displaying the National Flag.",
            historicalNote = "Added by the 42nd Constitutional Amendment Act, 1976, on the recommendation of the Swaran Singh Committee.",
            category = DutyCategory.PATRIOTISM
        ),
        FundamentalDuty(
            id = 2,
            clause = "51A(b)",
            title = "Cherish the Ideals of the Freedom Struggle",
            constitutionalText = "To cherish and follow the noble ideals which inspired our national struggle for freedom.",
            simpleExplanation = "Remember and practice the values of non-violence, truth, sacrifice, and unity that guided India's independence movement.",
            realLifeExample = "Resolving community disagreements through peaceful dialogue and participating in civic initiatives that strengthen democracy.",
            historicalNote = "Reflects the legacy of Mahatma Gandhi, Sardar Patel, Subhas Chandra Bose, and countless freedom fighters.",
            category = DutyCategory.PATRIOTISM
        ),
        FundamentalDuty(
            id = 3,
            clause = "51A(c)",
            title = "Uphold Sovereignty, Unity & Integrity of India",
            constitutionalText = "To uphold and protect the sovereignty, unity and integrity of India.",
            simpleExplanation = "Stand united as one nation beyond regional, linguistic, or cultural differences and protect India's independence.",
            realLifeExample = "Promoting national integration, rejecting divisive misinformation, and supporting fellow citizens across all states.",
            historicalNote = "Inserted in 1976 to reinforce national solidarity in a diverse federal republic.",
            category = DutyCategory.PATRIOTISM
        ),
        FundamentalDuty(
            id = 4,
            clause = "51A(d)",
            title = "Defend the Country & Render National Service",
            constitutionalText = "To defend the country and render national service when called upon to do so.",
            simpleExplanation = "Be ready to serve and protect the nation during emergencies, disasters, or times of national need.",
            realLifeExample = "Volunteering for disaster relief, blood donation drives, NCC/NSS, or civil defence during natural calamities.",
            historicalNote = "Applies to all citizens, emphasizing civic responsibility alongside the armed forces.",
            category = DutyCategory.PATRIOTISM
        ),
        FundamentalDuty(
            id = 5,
            clause = "51A(e)",
            title = "Promote Harmony & Renounce Practices Derogatory to Women",
            constitutionalText = "To promote harmony and the spirit of common brotherhood amongst all the people of India transcending religious, linguistic and regional or sectional diversities; to renounce practices derogatory to the dignity of women.",
            simpleExplanation = "Treat all people with equal respect regardless of religion, language, or region, and actively oppose any practice that harms or demeans women.",
            realLifeExample = "Celebrating diverse festivals with neighbours, speaking out against gender discrimination, and ensuring safe spaces for women.",
            historicalNote = "Combines communal harmony with gender justice as a core constitutional duty.",
            category = DutyCategory.HARMONY
        ),
        FundamentalDuty(
            id = 6,
            clause = "51A(f)",
            title = "Value & Preserve Composite Culture",
            constitutionalText = "To value and preserve the rich heritage of our composite culture.",
            simpleExplanation = "Protect India's diverse art, architecture, languages, traditions, and historical monuments.",
            realLifeExample = "Not defacing heritage sites, learning about local crafts and folk traditions, and supporting cultural conservation.",
            historicalNote = "Celebrates India's centuries-old synthesis of cultures, languages, and traditions.",
            category = DutyCategory.HARMONY
        ),
        FundamentalDuty(
            id = 7,
            clause = "51A(g)",
            title = "Protect the Natural Environment & Have Compassion for Living Creatures",
            constitutionalText = "To protect and improve the natural environment including forests, lakes, rivers and wild life, and to have compassion for living creatures.",
            simpleExplanation = "Care for nature—trees, water bodies, air, and animals—and work to keep the environment clean and sustainable.",
            realLifeExample = "Planting native trees, reducing single-use plastics, conserving water, and treating animals humanely.",
            historicalNote = "Reinforced by the Supreme Court in environmental jurisprudence alongside Article 48A.",
            category = DutyCategory.ENVIRONMENT
        ),
        FundamentalDuty(
            id = 8,
            clause = "51A(h)",
            title = "Develop Scientific Temper, Humanism & Spirit of Inquiry",
            constitutionalText = "To develop the scientific temper, humanism and the spirit of inquiry and reform.",
            simpleExplanation = "Think critically, ask questions, rely on evidence rather than superstition, and strive for social reform.",
            realLifeExample = "Verifying facts before sharing news online, encouraging curiosity in classrooms, and supporting evidence-based healthcare.",
            historicalNote = "A unique constitutional provision championed to modernize Indian society through reason and compassion.",
            category = DutyCategory.EXCELLENCE
        ),
        FundamentalDuty(
            id = 9,
            clause = "51A(i)",
            title = "Safeguard Public Property & Abjure Violence",
            constitutionalText = "To safeguard public property and to abjure violence.",
            simpleExplanation = "Protect public buses, trains, parks, schools, and government buildings, and never resort to violence during protests.",
            realLifeExample = "Keeping public transport clean, reporting vandalism, and expressing dissent peacefully.",
            historicalNote = "Highlights that public property belongs to all citizens and violence undermines democracy.",
            category = DutyCategory.ENVIRONMENT
        ),
        FundamentalDuty(
            id = 10,
            clause = "51A(j)",
            title = "Strive Towards Excellence in All Spheres",
            constitutionalText = "To strive towards excellence in all spheres of individual and collective activity so that the nation constantly rises to higher levels of endeavour and achievement.",
            simpleExplanation = "Give your best effort in your studies, work, and community life so that India progresses as a whole.",
            realLifeExample = "Practicing integrity at work, mentoring younger students, and innovating to solve local problems.",
            historicalNote = "Connects personal growth and craftsmanship directly to national progress.",
            category = DutyCategory.EXCELLENCE
        ),
        FundamentalDuty(
            id = 11,
            clause = "51A(k)",
            title = "Provide Opportunities for Education to Children (6–14 Years)",
            constitutionalText = "Who is a parent or guardian to provide opportunities for education to his child or, as the case may be, ward between the age of six and fourteen years.",
            simpleExplanation = "Parents and guardians must ensure that every child aged 6 to 14 receives formal education.",
            realLifeExample = "Enrolling children in school, supporting their daily attendance, and encouraging learning at home.",
            historicalNote = "Added later by the 86th Constitutional Amendment Act, 2002, alongside Article 21A (Right to Education).",
            category = DutyCategory.EXCELLENCE
        )
    )

    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = 1,
            dutyId = 1,
            question = "Which Article of the Indian Constitution contains the 11 Fundamental Duties?",
            options = listOf("Article 32", "Article 51A", "Article 21A", "Article 19"),
            correctIndex = 1,
            explanation = "Part IVA of the Constitution contains Article 51A, which lists the 11 Fundamental Duties."
        ),
        QuizQuestion(
            id = 2,
            dutyId = 11,
            question = "Which Constitutional Amendment added the 11th Fundamental Duty (education for children aged 6–14)?",
            options = listOf("42nd Amendment, 1976", "44th Amendment, 1978", "86th Amendment, 2002", "73rd Amendment, 1992"),
            correctIndex = 2,
            explanation = "The 86th Constitutional Amendment Act, 2002 added clause (k) to Article 51A."
        ),
        QuizQuestion(
            id = 3,
            dutyId = 8,
            question = "Which clause of Article 51A asks citizens to develop 'scientific temper, humanism and the spirit of inquiry'?",
            options = listOf("51A(a)", "51A(e)", "51A(h)", "51A(j)"),
            correctIndex = 2,
            explanation = "Article 51A(h) specifically encourages scientific temper, humanism, and the spirit of inquiry and reform."
        ),
        QuizQuestion(
            id = 4,
            dutyId = 5,
            question = "Article 51A(e) requires citizens to renounce practices derogatory to the dignity of:",
            options = listOf("Public officials", "Women", "Tourists", "Corporations"),
            correctIndex = 1,
            explanation = "Article 51A(e) promotes harmony and requires renouncing practices derogatory to the dignity of women."
        ),
        QuizQuestion(
            id = 5,
            dutyId = 7,
            question = "Which of the following is directly covered under Article 51A(g)?",
            options = listOf(
                "Paying income tax on time",
                "Protecting forests, lakes, rivers, and wildlife",
                "Voting in local elections",
                "Serving in the armed forces"
            ),
            correctIndex = 1,
            explanation = "Article 51A(g) obligates citizens to protect and improve the natural environment and have compassion for living creatures."
        ),
        QuizQuestion(
            id = 6,
            dutyId = 9,
            question = "What does Article 51A(i) ask citizens to do?",
            options = listOf(
                "Safeguard public property and abjure violence",
                "Preserve composite culture",
                "Defend the country",
                "Respect the National Flag"
            ),
            correctIndex = 0,
            explanation = "Article 51A(i) states it is the duty of every citizen to safeguard public property and to abjure violence."
        ),
        QuizQuestion(
            id = 7,
            dutyId = 1,
            question = "On whose recommendation were the original 10 Fundamental Duties added in 1976?",
            options = listOf(
                "Sarkaria Commission",
                "Swaran Singh Committee",
                "Mandal Commission",
                "Punchhi Commission"
            ),
            correctIndex = 1,
            explanation = "The Swaran Singh Committee recommended adding Fundamental Duties, implemented via the 42nd Amendment Act, 1976."
        ),
        QuizQuestion(
            id = 8,
            dutyId = 2,
            question = "Article 51A(b) asks citizens to cherish and follow the noble ideals of:",
            options = listOf(
                "Industrialization",
                "Our national struggle for freedom",
                "International trade",
                "Space exploration"
            ),
            correctIndex = 1,
            explanation = "Article 51A(b) inspires citizens to cherish and follow the noble ideals of India's freedom struggle."
        ),
        QuizQuestion(
            id = 9,
            dutyId = 3,
            question = "Which three pillars does Article 51A(c) require citizens to uphold and protect?",
            options = listOf(
                "Wealth, power, and status",
                "Sovereignty, unity, and integrity of India",
                "Trade, commerce, and banking",
                "Roads, bridges, and ports"
            ),
            correctIndex = 1,
            explanation = "Article 51A(c) obligates citizens to uphold and protect the sovereignty, unity, and integrity of India."
        ),
        QuizQuestion(
            id = 10,
            dutyId = 4,
            question = "Under Article 51A(d), when called upon to do so, citizens have a duty to:",
            options = listOf(
                "Defend the country and render national service",
                "Pay additional local taxes",
                "Attend parliamentary sessions",
                "Join a political party"
            ),
            correctIndex = 0,
            explanation = "Article 51A(d) states it is the duty of every citizen to defend the country and render national service when called upon."
        ),
        QuizQuestion(
            id = 11,
            dutyId = 6,
            question = "What does Article 51A(f) ask citizens to value and preserve?",
            options = listOf(
                "Private corporate assets",
                "The rich heritage of our composite culture",
                "Foreign currency reserves",
                "Only regional languages"
            ),
            correctIndex = 1,
            explanation = "Article 51A(f) calls on citizens to value and preserve the rich heritage of India's composite culture."
        ),
        QuizQuestion(
            id = 12,
            dutyId = 10,
            question = "Article 51A(j) encourages citizens to strive towards excellence in:",
            options = listOf(
                "Sports only",
                "All spheres of individual and collective activity",
                "Government service only",
                "Academic exams only"
            ),
            correctIndex = 1,
            explanation = "Article 51A(j) urges citizens to strive towards excellence in all spheres of individual and collective activity."
        )
    )
}
