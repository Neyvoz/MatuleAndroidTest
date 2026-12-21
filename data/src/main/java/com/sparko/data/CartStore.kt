package com.sparko.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json

private val Context.cartDataStore: DataStore<Preferences> by preferencesDataStore(name = "cart")
private val CART_KEY = stringPreferencesKey("cart_items")
private val json = Json { ignoreUnknownKeys = true }

class CartStore(private val context: Context) {
    val items: Flow<List<CartItemStored>> = context.cartDataStore.data.map { prefs ->
        prefs[CART_KEY]?.let { json.decodeFromString(ListSerializer(CartItemStored.serializer()), it) }
            ?: emptyList()
    }

    suspend fun save(items: List<CartItemStored>) {
        context.cartDataStore.edit { prefs ->
            prefs[CART_KEY] = json.encodeToString(ListSerializer(CartItemStored.serializer()), items)
        }
    }
}