package com.vijay.ennotes.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.vijay.ennotes.di.NoteModule
import com.vijay.ennotes.ui.theme.EnNotesTheme

class MainActivity : ComponentActivity() {

    private lateinit var noteViewModel: NoteViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        NoteModule(this).let { noteModule ->
            noteViewModel = ViewModelProvider.create(
                this, NoteViewModelFactory(
                    getNotesUseCase = noteModule.getNotesUseCase,
                    getNoteByIdUseCase = noteModule.getNoteByIdUseCase,
                    insertNoteUseCase = noteModule.insertNoteUseCase,
                    deleteNoteUseCase = noteModule.deleteNoteUseCase
                )
            )[NoteViewModel::class.java]
        }
        setContent {
            EnNotesTheme {
                NoteListScreen(noteViewModel)
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EnNotesTheme {
        Greeting("Android")
    }
}