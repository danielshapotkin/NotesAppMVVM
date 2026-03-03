package com.example.notesappmvvm.navigation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.notesappmvvm.data.database.Note
import com.example.notesappmvvm.navigation.NavRoute
import com.example.notesappmvvm.navigation.viewmodel.NoteViewModel
import com.example.notesappmvvm.ui.theme.NotesAppMVVMTheme

@Composable
fun AddScreen(navController: NavHostController, viewModel: NoteViewModel) {
    var title by remember { mutableStateOf("") }
    var subtitle by remember { mutableStateOf("") }
    var isButtonEnadbled by remember { mutableStateOf(false) }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Add new Note",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                    isButtonEnadbled = title.isNotEmpty() && subtitle.isNotEmpty()
                },
                isError = title.isEmpty(),
                label = { Text("Titile for note") },
            )

            OutlinedTextField(
                value = subtitle,
                onValueChange = {
                    subtitle = it
                    isButtonEnadbled = title.isNotEmpty() && subtitle.isNotEmpty()
                },
                isError = subtitle.isEmpty(),
                label = { Text("Subtitle for note") },
                modifier = Modifier.fillMaxSize(0.8f)
            )

            Button(
                modifier = Modifier.padding(top = 16.dp),
                enabled = isButtonEnadbled,
                onClick = {
                    navController.navigate(NavRoute.Main.route)
                    viewModel.addNote(
                        Note(title = title, subtitle = subtitle),
                        onSucces = { navController.navigate(NavRoute.Main.route) }
                    )
                }
            ) {
                Text("Add note")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PrevAddScreen() {
    NotesAppMVVMTheme {
        val context = LocalContext.current
        val viewModel: NoteViewModel = viewModel()

        AddScreen(navController = rememberNavController(), viewModel)
    }
}