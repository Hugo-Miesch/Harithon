package com.example.harithon.domain.usecase

import com.example.harithon.domain.repository.RecipeRepository

class GetViewedHistoryUseCase(private val repository: RecipeRepository) {
    operator fun invoke() = repository.getViewedHistory()
}
