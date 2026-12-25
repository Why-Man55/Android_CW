package com.example.classwork

import android.content.Context
import androidx.core.content.edit

object PrefsConfig {
    const val PREFS_NAME = "classwork_prefs"
    const val KEY_IS_FIRST_LAUNCH = "is_first_launch"
    const val KEY_SORT_TYPE = "sort_type"
    val DEFAULT_SORT_TYPE = SortType.ALPHABET
}

class PrefsStorage(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(
        PrefsConfig.PREFS_NAME,
        Context.MODE_PRIVATE
    )

    fun isFirstLaunch(): Boolean {
        return prefs.getBoolean(PrefsConfig.KEY_IS_FIRST_LAUNCH, true)
    }

    fun completeOnboarding() {
        prefs.edit {
            putBoolean(PrefsConfig.KEY_IS_FIRST_LAUNCH, false)
        }
    }

    fun getSortType(): SortType {
        val savedName = prefs.getString(
            PrefsConfig.KEY_SORT_TYPE,
            PrefsConfig.DEFAULT_SORT_TYPE.name
        )
        return SortType.entries.find { it.name == savedName }
            ?: PrefsConfig.DEFAULT_SORT_TYPE
    }

    fun saveSortType(sortType: SortType) {
        prefs.edit {
            putString(PrefsConfig.KEY_SORT_TYPE, sortType.name)
        }
    }

    fun resetOnboarding() {
        prefs.edit {
            putBoolean(PrefsConfig.KEY_IS_FIRST_LAUNCH, true)
        }
    }
}
