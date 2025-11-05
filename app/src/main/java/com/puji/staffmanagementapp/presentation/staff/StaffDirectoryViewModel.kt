package com.puji.staffmanagementapp.presentation.staff

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.puji.staffmanagementapp.core.util.ResultState
import com.puji.staffmanagementapp.domain.model.StaffPage
import com.puji.staffmanagementapp.domain.usecase.GetStaffPageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Handles staff directory pagination and state management.
 */
@HiltViewModel
class StaffDirectoryViewModel @Inject constructor(
    private val getStaffPageUseCase: GetStaffPageUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(StaffDirectoryUiState())
    val uiState: StateFlow<StaffDirectoryUiState> = _uiState.asStateFlow()

    private val token: String = checkNotNull(
        savedStateHandle["token"]
    ) { "Token is required to open staff directory." }

    init {
        _uiState.update { it.copy(token = token) }
        loadInitial()
    }

    fun loadInitial() {
        if (_uiState.value.staffList.isNotEmpty()) return
        fetchStaff(page = 1, append = false)
    }

    fun loadNextPage() {
        val state = _uiState.value
        if (state.currentPage >= state.totalPages || state.isLoading) return
        fetchStaff(page = state.currentPage + 1, append = true)
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    private fun fetchStaff(page: Int, append: Boolean) {
        viewModelScope.launch {
            getStaffPageUseCase(page).collect { result ->
                when (result) {
                    ResultState.Loading -> setLoadingState(append)
                    is ResultState.Success -> updateWithResult(result.data, append)
                    is ResultState.Error -> setErrorState(result.message)
                }
            }
        }
    }

    private fun setLoadingState(append: Boolean) {
        if (append) {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    isInitialLoading = true,
                    errorMessage = null
                )
            }
        }
    }

    private fun updateWithResult(
        staffPage: StaffPage,
        append: Boolean
    ) {
        _uiState.update { state ->
            val updatedList = if (append) {
                state.staffList + staffPage.members
            } else {
                staffPage.members
            }
            state.copy(
                staffList = updatedList,
                currentPage = staffPage.page,
                totalPages = staffPage.totalPages,
                isInitialLoading = false,
                isLoading = false,
                errorMessage = null
            )
        }
    }

    private fun setErrorState(message: String) {
        _uiState.update {
            it.copy(
                isInitialLoading = false,
                isLoading = false,
                errorMessage = message.ifBlank { "Unable to load staff members." }
            )
        }
    }
}
