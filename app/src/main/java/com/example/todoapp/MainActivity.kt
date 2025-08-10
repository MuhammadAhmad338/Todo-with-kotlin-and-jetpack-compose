package com.example.todoapp

import android.os.Bundle
import androidx.activity.viewModels
import androidx.activity.enableEdgeToEdge
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.todoapp.ui.theme.TodoappTheme
import com.example.todoapp.views.StylishTodoScreen
import com.example.todoapp.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: TodoViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // No need to set font manually — Poppins Regular is now default
            TodoappTheme { // ⬅ Apply your custom theme globally
              StylishTodoScreen(viewModel)
            }
        }
    }
}
