package com.example.toroloquendogym.Vista

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import com.example.toroloquendogym.Modelo.Pojos.SettingsValues
import com.example.toroloquendogym.Modelo.Pojos.User
import com.example.toroloquendogym.R
import com.example.toroloquendogym.databinding.ActivitySettingsBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Locale

class SettingsActivity : BaseActivity() {

    private lateinit var binding: ActivitySettingsBinding
    private var user: User? = null
    private var firstTime: Boolean = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        CoroutineScope(Dispatchers.IO).launch { loadSettings() }

        //Pillar usuario pasado por params

        @Suppress("DEPRECATION")
        user = intent.getParcelableExtra("UserLogged")
        user?.let { Log.i("UsuarioRecibido", it.toString()) }

        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

        //Inicio de los listeners

        initListeners(
            userIzena = user?.izena.orEmpty(),
            userAbizena = user?.abizena.orEmpty(),
            jaioteData = user?.jaioteData?.let { dateFormat.format(it) }.orEmpty(),
            email = user?.email.orEmpty(),
            usertype = user?.userType.toString()
        )
    }

    private fun initListeners(
        userIzena: String,
        userAbizena: String,
        jaioteData: String,
        email: String,
        usertype: String
    ) {

        //Valores de el Usuario

        binding.tvIzena.text = userIzena
        binding.tvAbizena.text = userAbizena
        binding.tvJaioteDate.text = jaioteData
        binding.tvEmail.text = email
        binding.tvUserType.text = usertype

        //Switch para cambia el modo (Oscuro o claro)

        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) enableDarkMode() else disableDarkMode()
            CoroutineScope(Dispatchers.IO).launch { saveSwitcher("darkMode", isChecked) }
        }

        //Switch para cambio de idioma

        binding.switchHizkuntza.setOnCheckedChangeListener { _, isChecked ->
            CoroutineScope(Dispatchers.IO).launch {
                saveSwitcher("hizkuntza", isChecked) // Guarda el valor en DataStore

                withContext(Dispatchers.Main) {
                    val locale = if (isChecked) Locale("eu") else Locale("es")
                    updateLocaleIfNeeded(locale)
                }
            }
        }

        //boton Hecho para ir a workout

        binding.btnEginda.setOnClickListener {
            val intent = Intent(this, WorkoutActivity::class.java)
            intent.putExtra("UserLogged", user)
            startActivity(intent)
        }
    }

    private suspend fun loadSettings() {
        getSettings().collect { settings ->
            if (firstTime && settings != null) {
                runOnUiThread {
                    binding.switchDarkMode.isChecked = settings.darkMode
                    binding.switchHizkuntza.isChecked = settings.hizkuntza
                    firstTime = false
                }
            }
        }
    }

    private suspend fun saveSwitcher(name: String, value: Boolean) {
        settingsDataStore.edit {
            it[booleanPreferencesKey(name)] = value
        }
    }

    private fun getSettings(): Flow<SettingsValues> {
        return settingsDataStore.data.map {
            SettingsValues(
                it[booleanPreferencesKey("darkMode")] ?: false,
                it[booleanPreferencesKey("hizkuntza")] ?: false
            )
        }
    }

    private fun updateLocaleIfNeeded(newLocale: Locale) {
        val currentLocale = resources.configuration.locales[0]
        if (currentLocale.language != newLocale.language) {
            Locale.setDefault(newLocale)
            val config = resources.configuration
            config.setLocale(newLocale)
            config.setLayoutDirection(newLocale)
            resources.updateConfiguration(config, resources.displayMetrics)
            restartActivity()
        }
    }

    private fun enableDarkMode() {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        delegate.applyDayNight()
    }

    private fun restartActivity() {
        val intent = intent
        finish()
        startActivity(intent)
    }

    private fun disableDarkMode() {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        delegate.applyDayNight()
    }

}
