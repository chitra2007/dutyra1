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

    fun getCompletedChecklistIds(): Set<Int> {
        val raw = prefs.getStringSet("daily_checklist", emptySet()) ?: emptySet()
        return raw.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun toggleChecklistItem(itemId: Int): Set<Int> {
        val current = getCompletedChecklistIds().toMutableSet()
        if (current.contains(itemId)) {
            current.remove(itemId)
        } else {
            current.add(itemId)
        }
        prefs.edit().putStringSet("daily_checklist", current.map { it.toString() }.toSet()).apply()
        return current
    }

    fun resetChecklist(): Set<Int> {
        prefs.edit().putStringSet("daily_checklist", emptySet()).apply()
        return emptySet()
    }

    fun getCompletedActivityIds(): Set<Int> {
        val raw = prefs.getStringSet("daily_activities", emptySet()) ?: emptySet()
        return raw.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun toggleActivityItem(activityId: Int): Set<Int> {
        val current = getCompletedActivityIds().toMutableSet()
        if (current.contains(activityId)) {
            current.remove(activityId)
        } else {
            current.add(activityId)
        }
        prefs.edit().putStringSet("daily_activities", current.map { it.toString() }.toSet()).apply()
        return current
    }

    fun getCompletedLessonIds(): Set<Int> {
        val raw = prefs.getStringSet("completed_lessons", emptySet()) ?: emptySet()
        return raw.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun toggleLessonCompleted(lessonId: Int): Set<Int> {
        val current = getCompletedLessonIds().toMutableSet()
        if (current.contains(lessonId)) {
            current.remove(lessonId)
        } else {
            current.add(lessonId)
        }
        prefs.edit().putStringSet("completed_lessons", current.map { it.toString() }.toSet()).apply()
        return current
    }

    fun getSavedDutyIds(): Set<Int> {
        val raw = prefs.getStringSet("saved_duties", emptySet()) ?: emptySet()
        return raw.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun toggleSavedDuty(dutyId: Int): Set<Int> {
        val current = getSavedDutyIds().toMutableSet()
        if (current.contains(dutyId)) {
            current.remove(dutyId)
        } else {
            current.add(dutyId)
        }
        prefs.edit().putStringSet("saved_duties", current.map { it.toString() }.toSet()).apply()
        return current
    }
}
