package com.example.classwork

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Movies(
    movies: List<Movie>,
    onSortSelected: (SortType) -> Unit
) {
    var showSortSheet by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(movies, key = { it.id }) { movie ->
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
                                onSortSelected(option)
                                showSortSheet = false
                            }
                    )
                }
            }
        }
    }
}
