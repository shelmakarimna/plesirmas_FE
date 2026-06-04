package com.banyumas.tourism.datastore

import android.content.Context
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private const val PREFERENCE_NAME =
    "banyumas_tourism_prefs"

private val Context.dataStore by
preferencesDataStore(
    name = PREFERENCE_NAME
)

class SessionManager(
    private val context: Context
) {

    companion object {

        private val IS_LOGGED_IN =
            booleanPreferencesKey(
                "is_logged_in"
            )

        private val USER_EMAIL =
            stringPreferencesKey(
                "user_email"
            )

        private val USER_NAME =
            stringPreferencesKey(
                "user_name"
            )

        private val FAVORITE_WISATA_IDS =
            stringPreferencesKey(
                "favorite_wisata_ids"
            )
    }

    // LOGIN STATUS
    val isLoggedInFlow:
            Flow<Boolean> =
        context.dataStore.data.map {
                preferences ->

            preferences[IS_LOGGED_IN]
                ?: false
        }

    // USER EMAIL
    val userEmailFlow:
            Flow<String?> =
        context.dataStore.data.map {
                preferences ->

            preferences[USER_EMAIL]
        }

    // USER NAME
    val userNameFlow:
            Flow<String?> =
        context.dataStore.data.map {
                preferences ->

            preferences[USER_NAME]
        }

    // FAVORITE IDS
    val favoriteWisataIdsFlow:
            Flow<List<Int>> =
        context.dataStore.data.map {
                preferences ->

            val idsString =
                preferences[FAVORITE_WISATA_IDS]
                    ?: ""

            if (idsString.isEmpty()) {

                emptyList()

            } else {

                idsString
                    .split(",")
                    .mapNotNull {
                        it.toIntOrNull()
                    }
            }
        }

    // LOGIN
    suspend fun login(
        email: String,
        name: String
    ) {

        context.dataStore.edit {
                preferences ->

            preferences[IS_LOGGED_IN] =
                true

            preferences[USER_EMAIL] =
                email

            preferences[USER_NAME] =
                name
        }
    }

    // REGISTER
    suspend fun register(
        name: String,
        email: String
    ) {

        context.dataStore.edit {
                preferences ->

            preferences[IS_LOGGED_IN] =
                true

            preferences[USER_EMAIL] =
                email

            preferences[USER_NAME] =
                name
        }
    }

    // LOGOUT
    suspend fun logout() {

        context.dataStore.edit {
                preferences ->

            preferences[IS_LOGGED_IN] =
                false

            preferences[USER_EMAIL] =
                ""

            preferences[USER_NAME] =
                ""

            preferences[FAVORITE_WISATA_IDS] =
                ""
        }
    }

    // ADD FAVORITE
    suspend fun addFavorite(
        wisataId: Int
    ) {

        context.dataStore.edit {
                preferences ->

            val currentIds =
                preferences[FAVORITE_WISATA_IDS]
                    ?.split(",")
                    ?.mapNotNull {
                        it.toIntOrNull()
                    }
                    ?.toMutableList()
                    ?: mutableListOf()

            if (!currentIds.contains(wisataId)) {

                currentIds.add(wisataId)

                preferences[FAVORITE_WISATA_IDS] =
                    currentIds.joinToString(",")
            }
        }
    }

    // REMOVE FAVORITE
    suspend fun removeFavorite(
        wisataId: Int
    ) {

        context.dataStore.edit {
                preferences ->

            val currentIds =
                preferences[FAVORITE_WISATA_IDS]
                    ?.split(",")
                    ?.mapNotNull {
                        it.toIntOrNull()
                    }
                    ?.toMutableList()
                    ?: mutableListOf()

            currentIds.remove(wisataId)

            preferences[FAVORITE_WISATA_IDS] =
                currentIds.joinToString(",")
        }
    }

    // CHECK FAVORITE
    suspend fun isFavorite(
        wisataId: Int
    ): Boolean {

        val favorites =
            favoriteWisataIdsFlow.first()

        return favorites.contains(
            wisataId
        )
    }
}

// EXTENSION
suspend fun <T> Context.editDataStore(
    block: suspend (MutablePreferences) -> T
) {

    this.dataStore.edit {
        block(it)
    }
}