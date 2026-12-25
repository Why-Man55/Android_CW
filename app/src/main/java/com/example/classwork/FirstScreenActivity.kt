package com.example.classwork

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import androidx.core.content.edit

object PrefsConfig {
    const val PREFS_NAME = "classwork_prefs"
    const val KEY_IS_FIRST_LAUNCH = "is_first_launch"
    const val KEY_SORT_TYPE = "sort_type"
    val DEFAULT_SORT_TYPE = SortType.ALPHABET
}

private val topMovies = listOf(
    Movie(1, "Побег из Шоушенка", LocalDate.of(1994, 9, 23)),
    Movie(2, "Крестный отец", LocalDate.of(1972, 3, 24)),
    Movie(3, "Темный рыцарь", LocalDate.of(2008, 7, 18)),
    Movie(4, "Крестный отец 2", LocalDate.of(1974, 12, 20)),
    Movie(5, "12 разгневанных мужчин", LocalDate.of(1957, 4, 10)),
    Movie(6, "Список Шиндлера", LocalDate.of(1993, 12, 15)),
    Movie(7, "Властелин колец: Возвращение короля", LocalDate.of(2003, 12, 17)),
    Movie(8, "Криминальное чтиво", LocalDate.of(1994, 10, 14)),
    Movie(9, "Властелин колец: Братство Кольца", LocalDate.of(2001, 12, 19)),
    Movie(10, "Хороший, плохой, злой", LocalDate.of(1966, 12, 23)),
    Movie(11, "Форрест Гамп", LocalDate.of(1994, 7, 6)),
    Movie(12, "Бойцовский клуб", LocalDate.of(1999, 10, 15)),
    Movie(13, "Властелин колец: Две крепости", LocalDate.of(2002, 12, 18)),
    Movie(14, "Начало", LocalDate.of(2010, 7, 16)),
    Movie(15, "Звездные войны: Империя наносит ответный удар", LocalDate.of(1980, 5, 21)),
    Movie(16, "Матрица", LocalDate.of(1999, 3, 31)),
    Movie(17, "Славные парни", LocalDate.of(1990, 9, 19)),
    Movie(18, "Интерстеллар", LocalDate.of(2014, 11, 7)),
    Movie(19, "Пролетая над гнездом кукушки", LocalDate.of(1975, 11, 19)),
    Movie(20, "Семь", LocalDate.of(1995, 9, 22))
)

class FirstScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DrawOnboarding()
        }
    }
}

@Composable
fun DrawOnboarding() {
    val context = LocalContext.current
    val prefs = remember {
        context.getSharedPreferences(PrefsConfig.PREFS_NAME, Context.MODE_PRIVATE)
    }
    var isFirstLaunch by remember {
        mutableStateOf(prefs.getBoolean(PrefsConfig.KEY_IS_FIRST_LAUNCH, true))
    }

    val images = listOf(
        R.drawable.onboarding_1,
        R.drawable.onboarding_2,
        R.drawable.onboarding_3
    )

    var currentPage by remember { mutableIntStateOf(0) }
    val isFirstPage = currentPage == 0
    val isLastPage = currentPage == images.lastIndex

    if (isFirstLaunch) {
        Column {
            AnimatedContent(
                targetState = currentPage,
                transitionSpec = {
                    if (targetState > initialState) {
                        slideInHorizontally { width -> width } togetherWith
                                slideOutHorizontally { width -> -width }
                    } else {
                        slideInHorizontally { width -> -width } togetherWith
                                slideOutHorizontally { width -> width }
                    }
                },
                label = "onboarding_slide"
            ) { page ->
                Image(
                    painter = painterResource(id = images[page]),
                    contentDescription = null
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(images.size) { index ->
                    val isSelected = index == currentPage
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(
                                if (isSelected) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.outlineVariant
                            )
                    )
                }
            }

            Row {
                Button(
                    onClick = { currentPage-- },
                    enabled = !isFirstPage
                ) {
                    Text("Назад")
                }
                Button(
                    onClick = {
                        if (isLastPage) {
                            prefs.edit {
                                putBoolean(PrefsConfig.KEY_IS_FIRST_LAUNCH, false)
                            }
                            isFirstLaunch = false
                        } else {
                            currentPage++
                        }
                    }
                ) {
                    Text(if (isLastPage) "Завершить" else "Вперед")
                }
            }
        }
    } else {
        Movies()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Movies() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences(PrefsConfig.PREFS_NAME, Context.MODE_PRIVATE) }

    var sortType by remember {
        val savedName = prefs.getString(
            PrefsConfig.KEY_SORT_TYPE,
            PrefsConfig.DEFAULT_SORT_TYPE.name
        )
        val initial = SortType.entries.find { it.name == savedName }
            ?: PrefsConfig.DEFAULT_SORT_TYPE
        mutableStateOf(initial)
    }
    var showSortSheet by remember { mutableStateOf(false) }

    val sortedMovies = remember(sortType) {
        when (sortType) {
            SortType.ALPHABET -> topMovies.sortedBy { it.title }
            SortType.ID -> topMovies.sortedBy { it.id }
            SortType.DATE_DESC -> topMovies.sortedByDescending { it.releaseDate }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(sortedMovies, key = { it.id }) { movie ->
                Text("${movie.id}. ${movie.title} (${movie.releaseDate})")
            }
        }

        FloatingActionButton(
            onClick = { showSortSheet = true },
            modifier = Modifier.align(Alignment.BottomEnd)
        ) {
            Text("Сорт")
        }
    }

    if (showSortSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSortSheet = false }
        ) {
            Column {
                SortType.entries.forEach { option ->
                    val label = when (option) {
                        SortType.ALPHABET -> "По алфавиту"
                        SortType.ID -> "По id"
                        SortType.DATE_DESC -> "По дате (от новых к старым)"
                    }
                    Text(
                        text = label,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                sortType = option
                                prefs.edit { putString(PrefsConfig.KEY_SORT_TYPE, option.name) }
                                showSortSheet = false
                            }
                    )
                }
            }
        }
    }
}
