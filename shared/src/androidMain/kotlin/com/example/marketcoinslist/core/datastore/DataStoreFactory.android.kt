package com.example.marketcoinslist.core.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

class AndroidDataStoreFactory(private val context: Context) {
    fun create(): DataStore<Preferences> {
        return createDataStore {
            context.filesDir.resolve(DATASTORE_FILE_NAME).absolutePath
        }
    }
}