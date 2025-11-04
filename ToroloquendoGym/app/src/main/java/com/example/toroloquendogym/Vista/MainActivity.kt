package com.example.toroloquendogym.Vista

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.lifecycleScope
import com.example.toroloquendogym.Modelo.Dao.UserDao
import com.example.toroloquendogym.Modelo.Pojos.FirebaseSingleton
import com.example.toroloquendogym.R
import com.example.toroloquendogym.databinding.ActivityMainBinding
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.toroloquendogym.Modelo.Pojos.FirebaseSingleton.auth
import android.text.InputType


val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class MainActivity : BaseActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState) // attachBaseContext ya aplica el idioma

        // Aplicar dark mode
        lifecycleScope.launch {
            val isDarkMode = settingsDataStore.data
                .map { it[booleanPreferencesKey("darkMode")] ?: false }
                .first()
            if (isDarkMode) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        // Auto-login si "rememberUser" está activo
        lifecycleScope.launch {
            val remember = settingsDataStore.data
                .map { it[booleanPreferencesKey("rememberUser")] ?: false }
                .first()

            val currentUser = FirebaseSingleton.auth.currentUser
            if (remember && currentUser != null) {
                val users = UserDao().findWhere(currentUser.email ?: "", "email")
                if (users.isNotEmpty()) {
                    val intent = Intent(this@MainActivity, WorkoutActivity::class.java)
                    intent.putExtra("UserLogged", users[0])
                    startActivity(intent)
                    finish()
                }
            }

            enableEdgeToEdge()
            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)

            // Insets para barra de estado y navegación
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }

            initListeners()
        }
    }

    private fun initListeners() {
        binding.tvSingUp.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        binding.btnLogIn.setOnClickListener {
            val auth = FirebaseSingleton.auth
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                auth.signInWithEmailAndPassword(email, password)
                    .addOnSuccessListener {
                        val currentUser = auth.currentUser
                        lifecycleScope.launch {
                            val intent = Intent(this@MainActivity, WorkoutActivity::class.java)
                            val users = UserDao().findWhere(currentUser?.email ?: "", "email")
                            intent.putExtra("UserLogged", users[0])
                            startActivity(intent)
                            finish()
                        }
                    }.addOnFailureListener {
                        binding.tvErrorLogin.text = getString(R.string.LogInFailure)
                        binding.tvErrorLogin.visibility = View.VISIBLE
                        binding.btnLogIn.setBackgroundColor(
                            ContextCompat.getColor(
                                this, android.R.color.holo_red_light
                            )
                        )
                        binding.etPassword.setText("")
                    }
            } else {
                binding.tvErrorLogin.text = getString(R.string.introduceNombre)
                binding.tvErrorLogin.visibility = View.VISIBLE
                binding.btnLogIn.setBackgroundColor(
                    ContextCompat.getColor(
                        this, android.R.color.holo_red_light
                    )
                )
                binding.etPassword.setText("")
            }
        }

        binding.cbGogoratu.setOnCheckedChangeListener { _, isChecked ->
            lifecycleScope.launch(Dispatchers.IO) {
                settingsDataStore.edit { prefs ->
                    prefs[booleanPreferencesKey("rememberUser")] = isChecked
                }
            }
        }

        binding.cbIkusiPasahitza.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                binding.etPassword.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            } else {
                binding.etPassword.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            }
        }
    }
}
/*
    // Guarda email, password y si el checkbox está marcado
    private suspend fun saveLoginData(email: String, password: String, remember: Boolean) {
        userDataStore.edit { prefs ->
            prefs[stringPreferencesKey("email")] = email
            prefs[stringPreferencesKey("password")] = password
            prefs[booleanPreferencesKey("remember")] = remember
        }
    }

    /*
    Flow es un stream de datos asíncrono de Kotlin.
    Cada vez que los datos en DataStore cambian, emite un nuevo valor.
    Triple<String?, String?, Boolean> significa que devuelve tres valores juntos:
    String? → el email guardado (puede ser null).
    String? → la contraseña guardada (puede ser null).
    Boolean → si el usuario quiere que se recuerde su sesión (remember).
     */

    // Obtiene los valores guardados
    private fun getLoginData(): Flow<Triple<String?, String?, Boolean>> {
        return userDataStore.data.map { prefs ->
            Triple(
                prefs[stringPreferencesKey("email")],
                prefs[stringPreferencesKey("password")],
                prefs[booleanPreferencesKey("remember")] ?: false
            )
        }
    }
    */
