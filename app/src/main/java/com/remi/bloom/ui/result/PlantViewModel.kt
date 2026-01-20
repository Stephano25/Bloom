package com.remi.bloom.ui.result

import PlantRepository
import androidx.lifecycle.ViewModel

@HiltViewModel
class PlantViewModel @Inject constructor(
    private val plantRepository: PlantRepository
) : ViewModel() {

    fun savePlant(userId: String, plant: Plant) {
        plantRepository.savePlant(userId, plant)
    }
}