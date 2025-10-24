package com.example.toroloquendogym.Vista

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.toroloquendogym.Modelo.Pojos.SettingsValues
import com.example.toroloquendogym.Modelo.Pojos.User
import com.example.toroloquendogym.R
import com.example.toroloquendogym.databinding.ActivitySettingsBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")


class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding
    private var user: User? = null
    private var firstTime: Boolean = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //setContentView(R.layout.activity_register)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        CoroutineScope(Dispatchers.IO).launch {
            getSettings().collect {
                if (firstTime) {
                    if (it != null) {

                        runOnUiThread {
                            binding.switchDarkMode.isChecked = it.darkMode
                            firstTime = !firstTime
                        }

                    }
                }

            }
        }

        @Suppress("DEPRECATION")
        user = intent.getParcelableExtra("UserLogged")

        user?.let {
            Log.i("UsuarioRecibido", user.toString())
        }

        val userIzena = user?.name.toString()
        val userAbizena = user?.lastName.toString()
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val jaioteData = user?.birthDate?.let { dateFormat.format(it) } ?: ""
        val email = user?.email.toString()
        val usertype = user?.userType.toString()

        initListeners(userIzena, userAbizena, jaioteData, email, usertype)

    }

    private fun initListeners(userIzena: String, userAbizena: String, jaioteData: String, email: String, usertype: String) {

        binding.tvIzena.text = userIzena
        binding.tvAbizena.text = userAbizena
        binding.tvJaioteDate.text = jaioteData
        binding.tvEmail.text = email
        binding.tvUserType.text = usertype

        binding.switchDarkMode.setOnCheckedChangeListener { buttonView, isChecked ->
            if(isChecked){
                enableDarkMode()
            }else{
                disableDarkMode()
            }
            CoroutineScope(Dispatchers.IO).launch {
                saveSwitcher("darkMode", isChecked)
            }
        }



    }

    private suspend fun saveSwitcher(name: String, value: Boolean){
        dataStore.edit {
            it[booleanPreferencesKey(name)] = value
        }
    }

    private fun getSettings(): Flow<SettingsValues> {
        return dataStore.data.map{
            SettingsValues(
                it[booleanPreferencesKey("darkMode")] ?: false
            )
        }
    }

    private fun enableDarkMode(){
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        delegate.applyDayNight()
    }

    private fun disableDarkMode(){
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        delegate.applyDayNight()
    }


}