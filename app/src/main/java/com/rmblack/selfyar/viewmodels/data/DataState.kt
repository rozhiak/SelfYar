package com.rmblack.selfyar.viewmodels.data

sealed class DataState<T> {
    class Success<T>(val data: T): DataState<T>()
    class Loading<T>: DataState<T>()
}