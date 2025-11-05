package com.example.toroloquendogym.Vista

import android.content.Context
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatActivity
import androidx.datastore.preferences.core.booleanPreferencesKey
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import java.util.Locale

open class BaseActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {
        val hizkuntzaKey = booleanPreferencesKey("hizkuntza")

        // Bloqueo para obtener el valor de idioma desde DataStore
        val hizkuntza = runBlocking {
            newBase.settingsDataStore.data.map { prefs ->
                prefs[hizkuntzaKey] ?: false
            }.first()
        }

        val locale = if (hizkuntza) Locale("eu") else Locale("es")
        super.attachBaseContext(updateLocale(newBase, locale))
    }

    private fun updateLocale(context: Context, locale: Locale): Context {
        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        return context.createConfigurationContext(config)
    }
}