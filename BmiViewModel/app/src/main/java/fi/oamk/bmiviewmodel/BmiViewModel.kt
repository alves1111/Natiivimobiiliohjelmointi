package fi.oamk.bmiviewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
        private set
    var weightInput by mutableStateOf("")
        private set

    val bmi: Float
        get() {
            val height = heightInput.replace(',', '.').toFloatOrNull() ?: 0f
            val weight = weightInput.replace(',', '.').toFloatOrNull() ?: 0f
            return if (height > 0f && weight > 0f) weight / (height * height) else 0f
        }

    fun changeHeightInput(value: String) {
        heightInput = value
    }

    fun changeWeightInput(value: String) {
        weightInput = value
    }
}
