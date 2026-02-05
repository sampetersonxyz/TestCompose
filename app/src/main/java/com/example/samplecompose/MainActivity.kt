package com.example.samplecompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.samplecompose.ViewModel.SampleViewModel
import com.example.samplecompose.ui.theme.SampleComposeTheme

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<SampleViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SampleComposeTheme {
                Scaffold(modifier = Modifier.fillMaxWidth()) { innerPadding ->
                    Greeting(
                        name = viewModel.sampleName,
                        onNameChange = viewModel::changeName,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, onNameChange: (String) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn {
        items(10) { index ->
            Text(
                text = "Hello $name! $index",
                modifier = modifier
            )
        }
        item {
            TextField(
                value = name,
                onValueChange = onNameChange,
                modifier = modifier.fillMaxSize(),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SampleComposeTheme {
        var name by remember { mutableStateOf("Android") }
        Greeting(name = name, onNameChange = { name = it })
    }
}
