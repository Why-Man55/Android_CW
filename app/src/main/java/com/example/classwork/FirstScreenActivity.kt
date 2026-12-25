package com.example.classwork

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class FirstScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val prefsStorage = PrefsStorage(this)

        prefsStorage.resetOnboarding()

        setContent {
            var isFirstLaunch by remember {
                mutableStateOf(prefsStorage.isFirstLaunch())
            }
            var sortType by remember {
                mutableStateOf(prefsStorage.getSortType())
            }
            val sortedMovies = remember(sortType) {
                sortMovies(topMovies, sortType)
            }

            if (isFirstLaunch) {
                DrawOnboarding(
                    onFinish = {
                        prefsStorage.completeOnboarding()
                        isFirstLaunch = false
                    }
                )
            } else {
                Movies(
                    movies = sortedMovies,
                    onSortSelected = { selectedSort ->
                        sortType = selectedSort
                        prefsStorage.saveSortType(selectedSort)
                    }
                )
            }
        }
    }
}
