package com.example.notesappmvvm

import NoteViewModelFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.notesappmvvm.data.repository.NoteRepository
import com.example.notesappmvvm.navigation.NotesNavHost
import com.example.notesappmvvm.navigation.screens.NoteScreen
import com.example.notesappmvvm.navigation.viewmodel.NoteViewModel
import com.example.notesappmvvm.ui.theme.NotesAppMVVMTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val database = DatabaseProvider.getDatabase(applicationContext)
        val repository = NoteRepository(database.noteDao())
        val factory = NoteViewModelFactory(repository)


        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val database = DatabaseProvider.getDatabase(LocalContext.current)
            val repository = NoteRepository(database.noteDao())
            val factory = NoteViewModelFactory(repository)
            val viewModel: NoteViewModel = viewModel(factory = factory)

            NotesAppMVVMTheme {
        val context = LocalContext.current
                val viewModel: NoteViewModel = viewModel(factory = factory)
                NoteScreen(NavHostController(context),  viewModel)
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {
                                Text(text = "Notes App")
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = Color.Blue,
                                titleContentColor = Color.White
                            )
                        )
                    }
                ) { paddingValues ->
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        color = Color.White
                    ) {
                        NotesNavHost(viewModel)
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    NotesAppMVVMTheme {

    }
}