package com.sparko.data

import android.content.Context
import androidx.datastore.core.IOException
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.catalogDataStore by preferencesDataStore(name = "catalog_settings")

class CategoryStore(private val context: Context) {
    private val categoryKey = stringPreferencesKey("catalog_category")

    val category: Flow<String?> = context.catalogDataStore.data
        .catch { e ->
            if (e is IOException) emit(emptyPreferences()) else throw e
        }
        .map { preferences -> preferences[categoryKey] }

    suspend fun saveCatalogCategory(category: String) {
        context.catalogDataStore.edit { it[categoryKey] = category }
    }

    suspend fun clearCatalogCategory() {
        context.catalogDataStore.edit { it.remove(categoryKey) }
    }
}