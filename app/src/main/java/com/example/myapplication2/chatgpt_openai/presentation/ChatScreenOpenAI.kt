package com.example.myapplication2.chatgpt_openai.presentation



import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ChatScreenOpenAI(
    viewModel: ChatViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    var question by remember {
        mutableStateOf("")
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedTextField(
            value = question,
            onValueChange = {
                question = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text("Ask ChatGPT")
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.askQuestion(question)
            },
            enabled = question.isNotBlank() && !uiState.isLoading
        ) {
            Text("Send")
        }

        Spacer(modifier = Modifier.height(20.dp))
        if (uiState.isLoading) {
            CircularProgressIndicator()
        }
        uiState.error?.let {

            Text(
                text = it,
                color = Color.Red
            )
        }

        Text(
            text = uiState.answer,
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}