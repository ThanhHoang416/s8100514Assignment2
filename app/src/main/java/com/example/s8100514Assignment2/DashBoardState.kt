package com.example.s8100514Assignment2

sealed class DashBoardState{
    object Idle: DashBoardState()
    object Loading: DashBoardState()
    data class Success(val data: List<Entity>): DashBoardState()
    data class Error(val message: String?): DashBoardState()
}
