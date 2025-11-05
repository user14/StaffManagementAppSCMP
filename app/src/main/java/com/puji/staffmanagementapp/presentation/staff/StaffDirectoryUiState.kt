package com.puji.staffmanagementapp.presentation.staff

import com.puji.staffmanagementapp.domain.model.StaffMember

/**
 * Immutable UI state for the staff directory screen.
 */
data class StaffDirectoryUiState(
    val token: String = "",
    val staffList: List<StaffMember> = emptyList(),
    val currentPage: Int = 0,
    val totalPages: Int = 1,
    val isInitialLoading: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
