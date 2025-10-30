package com.example.raidenapp.features.socialproof

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.raidenapp.data.model.Partner
import com.example.raidenapp.data.model.Testimonial
import com.example.raidenapp.data.repository.AppRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SocialProofUiState(
    val isLoading: Boolean = true,
    val error: String? = null,
    val partners: List<Partner> = emptyList(),
    val testimonials: List<Testimonial> = emptyList()
)

class SocialProofViewModel(
    private val repository: AppRepository = AppRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(SocialProofUiState())
    val uiState: StateFlow<SocialProofUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val result = repository.getSocialProofData()

            result.fold(
                onSuccess = { data ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            partners = data.partners,
                            testimonials = data.testimonials
                        )
                    }
                },
                onFailure = { throwable ->
                    _uiState.update {
                        it.copy(isLoading = false, error = throwable.message)
                    }
                }
            )
        }
    }
}