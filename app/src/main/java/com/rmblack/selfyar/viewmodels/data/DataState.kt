package com.rmblack.selfyar.viewmodels.data

sealed class DataState<T> {
    class Success<T>(val data: T) : DataState<T>()
    class Loading<T> : DataState<T>()
    class NotDefined<T> : DataState<T>()
}

sealed class ButtonState(val text: String, val btnProgressColor: Int? = null) {
    class Enabled(text: String) : ButtonState(text)
    class Loading(text: String, btnProgressColor: Int? = null) : ButtonState(text, btnProgressColor)
}