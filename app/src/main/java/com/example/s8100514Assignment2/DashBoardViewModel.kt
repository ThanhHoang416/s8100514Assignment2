package com.example.s8100514Assignment2

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import kotlinx.coroutines.flow.asStateFlow

import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import retrofit2.Response


import kotlinx.coroutines.launch
import com.example.s8100514Assignment2.DashBoardState
import kotlin.collections.emptyList


@HiltViewModel
class DashBoardViewModel @Inject constructor(
    private val repository: Repository
): ViewModel() {
    private val _dashBoardState = MutableStateFlow<DashBoardState>(DashBoardState.Loading)
    val dashBoardState: StateFlow<DashBoardState> = _dashBoardState.asStateFlow()

    init {
        fetchEntities()
    }
    fun fetchEntities() {
        viewModelScope.launch {

            //Log.d("DashboardVM", "fetchEntities() called")



            _dashBoardState.value = DashBoardState.Loading

            try {

                val response = repository.receiveData()
                //Log.d("DashboardVM", "Response success: ${response.isSuccessful}, size: ${response.body()?.entities?.size}")
                if (response.isSuccessful) {
                    val rawList = response.body()?.entities ?: emptyList()
                    _dashBoardState.value = DashBoardState.Success(rawList)

                } else {
                    val errorMessage = response.errorBody()?.toString() ?: "unknown error"
                    _dashBoardState.value = DashBoardState.Error(errorMessage)
                }
            } catch (e: Exception) {
                _dashBoardState.value = DashBoardState.Error(e.message)
            }
        }
    }
}










