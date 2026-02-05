package com.example.samplecompose.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SampleViewModel: ViewModel() {

    var sampleName by mutableStateOf("test")
        private set

    fun changeName(name: String) {
        sampleName = name
    }
}