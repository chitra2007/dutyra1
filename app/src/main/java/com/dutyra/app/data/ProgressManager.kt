package com.dutyra.app.data

import android.content.Context
import android.content.SharedPreferences

class ProgressManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("dutyra_progress", Context.MODE_PRIVATE)

    fun getCompletedDutyIds(): Set<Int> {
        val raw = prefs.getStringSet("completed_duties", emptySet()) ?: emptySet()
        return raw.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun toggleDutyCompleted(dutyId: Int): Set<Int> {
        val current = getCompletedDutyIds().toMutableSet()
        if (current.contains(dutyId)) {
            current.remove(dutyId)
        } else {
            current.add(dutyId)
        }
        prefs.edit().putStringSet("completed_duties", current.map { it.toString() }.toSet()).apply()
        return current
    }

    fun getBestQuizScore(): Int = prefs.getInt("best_quiz_score", 0)

    fun saveQuizScore(score: Int) {
        val best = getBestQuizScore()
        if (score > best) {
            prefs.edit().putInt("best_quiz_score", score).apply()
        }
    }
}
