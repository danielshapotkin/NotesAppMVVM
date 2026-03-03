package com.example.notesappmvvm.navigation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.notesappmvvm.navigation.viewmodel.NoteViewModel
import com.example.notesappmvvm.ui.theme.NotesAppMVVMTheme
import androidx.compose.foundation.lazy.items

@Composable
fun NoteScreen(navController: NavHostController, viewModel: NoteViewModel) {
    val notes by viewModel.notes.collectAsState(initial = emptyList())
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp)
            ) {
                LazyColumn(
                    modifier = Modifier
                        .padding(vertical = 8.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(notes) { note ->
                        Text(
                            text = note.title,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 32.dp)
                        )
                        Text(
                            text = note.subtitle,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Light,
                            modifier = Modifier.padding(top = 16.dp)

                        )
                    }

                }

            }

        }
    }


}

@Preview(showBackground = true)
@Composable
fun NoteScreenPreview() {
    NotesAppMVVMTheme() {
//        val context = LocalContext.current
//        val repository = NoteRepository(database.noteDao())
//        val factory = NoteViewModelFactory(repository)
//        val viewModel: NoteViewModel = viewModel(factory = factory)
//
//        NoteScreen(navController = rememberNavController(), viewModel)
    }
}
