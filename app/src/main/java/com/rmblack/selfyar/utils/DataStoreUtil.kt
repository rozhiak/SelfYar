package com.rmblack.selfyar.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "my_data_store")

object PreferencesKeys {
    val ACCESS_TOKEN_KEY = stringPreferencesKey("ACCESS_TOKEN_KEY")
    val REFRESH_TOKEN_KEY = stringPreferencesKey("REFRESH_TOKEN_KEY")
}