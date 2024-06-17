package com.rmblack.selfyar.viewmodels.data

sealed class DataState<T> {
    class Success<T>(val data: T) : DataState<T>()
    class Loading<T> : DataState<T>()
}

sealed class SpinnerDataState<T> {
    class Success<T>(val data: T) : SpinnerDataState<T>()
    class Loading<T> : SpinnerDataState<T>()
    class NotDefined<T> : SpinnerDataState<T>()
}

sealed class ButtonState(val text: String) {
    class Enabled(text: String) : ButtonState(text)
    class Loading(text: String) : ButtonState(text)
}