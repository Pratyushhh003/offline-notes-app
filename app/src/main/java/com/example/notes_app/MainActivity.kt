package com.example.notes_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.notes_app.ui.screens.NoteEditorScreen
import com.example.notes_app.ui.screens.NotesListScreen
import com.example.notes_app.ui.theme.NOTES_APPTheme
import com.example.notes_app.ui.viewmodel.NotesViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NOTES_APPTheme {
                val navController = rememberNavController()
                val notesViewModel: NotesViewModel = viewModel()

                NavHost(navController = navController, startDestination = "list") {
                    composable("list") {
                        NotesListScreen(
                            viewModel = notesViewModel,
                            onNoteClick = { id -> navController.navigate("editor/$id") },
                            onAddClick = { navController.navigate("editor/-1") }
                        )
                    }
                    composable(
                        route = "editor/{noteId}",
                        arguments = listOf(navArgument("noteId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val noteId = backStackEntry.arguments?.getInt("noteId") ?: -1
                        NoteEditorScreen(
                            viewModel = notesViewModel,
                            noteId = noteId,
                            onBack = { navController.popBackStack("list", inclusive = false) }
                        )
                    }
                }
            }
        }
    }
}
