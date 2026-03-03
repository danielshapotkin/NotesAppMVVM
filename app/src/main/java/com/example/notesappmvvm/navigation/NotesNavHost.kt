package com.example.notesappmvvm.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.notesappmvvm.navigation.screens.AddScreen
import com.example.notesappmvvm.navigation.screens.MainScreen
import com.example.notesappmvvm.navigation.screens.NoteScreen
import com.example.notesappmvvm.navigation.screens.StartScreen
import com.example.notesappmvvm.navigation.viewmodel.NoteViewModel

sealed class NavRoute(val route: String){
    object Start: NavRoute("start_screen")
    object Main: NavRoute("main_screen")
    object Add: NavRoute("add_screen")

    object Note: NavRoute("note_screen")
}

@Composable
fun NotesNavHost(viewModel: NoteViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = NavRoute.Start.route){
        composable ( NavRoute.Start.route ) { StartScreen(navController = navController, viewModel = viewModel) }
        composable ( NavRoute.Main.route ) { MainScreen(navController = navController, viewModel = viewModel) }
        composable ( NavRoute.Add.route ) { AddScreen(navController = navController, viewModel = viewModel) }
        composable ( NavRoute.Note.route ) { NoteScreen(navController = navController, viewModel = viewModel) }
    }

}