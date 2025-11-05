package com.example.toroloquendogym.Vista

import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.RadioButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.toroloquendogym.Modelo.Dao.WorkoutDao
import com.example.toroloquendogym.Modelo.Pojos.FirebaseSingleton.auth
import com.example.toroloquendogym.Modelo.Pojos.Level
import com.example.toroloquendogym.Modelo.Pojos.User
import com.example.toroloquendogym.Modelo.Pojos.Usertype
import com.example.toroloquendogym.Modelo.Pojos.Workout
import com.example.toroloquendogym.R
import com.example.toroloquendogym.Vista.rvHistoriala.HistorialAdapter
import com.example.toroloquendogym.databinding.ActivityDialogWorkoutBinding
import com.example.toroloquendogym.databinding.ActivityWorkoutBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.launch

//poner esto cuando la base de datos esté guardando los usuario (val userType: Usertype)
class WorkoutActivity() : BaseActivity() {

    private lateinit var binding: ActivityWorkoutBinding

    private lateinit var historialAdapter: HistorialAdapter
    private var user: User? = null

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //setContentView(R.layout.activity_register)
        binding = ActivityWorkoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        @Suppress("DEPRECATION")
        user = intent.getParcelableExtra("UserLogged")

        user?.let {
            Log.i("UsuarioRecibido", user.toString())
        }

        val usertype = user?.userType ?: Usertype.user
        initUI(user)
        initListeners(usertype, user)

    }

    private fun initUI(user: User?) {
        //crear el historialAdapter, pasarle la lista y enlazar ese Adapter al ReclyclerView del layout
        historialAdapter = HistorialAdapter(user?.workouts?.toMutableList() ?: mutableListOf())
        binding.rvHistorial.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvHistorial.adapter = historialAdapter
    }

    private fun initListeners(usertype: Usertype, user: User?) {

        if (usertype == Usertype.trainer) {
            binding.fabAddTask.visibility = View.VISIBLE

            binding.fabAddTask.setOnClickListener {
                showDialogScreen()
            }
        }

        binding.tvMaila.text = getString(R.string.Maila) + " " + user?.erabiltzaileMaila.toString()

        val mailakWorkout: List<String> =
            listOf("-") + (user?.workouts?.map { it.level.name }?.distinct() ?: emptyList())

        val spinnerAdapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_item, mailakWorkout
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spLevel.adapter = spinnerAdapter

        binding.btnLogOut.setOnClickListener {
            showConfirmationDialog()
        }

        binding.btnUser.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            intent.putExtra("UserLogged", user)
            startActivity(intent)
        }


        //
        binding.spLevel.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedLevel = parent.getItemAtPosition(position) as String
                filterRecyclerView(user, selectedLevel)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

    }

    //############# Historial Rv filtro metodoa #############

    private fun filterRecyclerView(user: User?, level: String) {
        val filteredList = if (level == "-") {
            user?.workouts ?: emptyList() // mostrar todos
        } else {
            user?.workouts?.filter { it.level.name == level } ?: emptyList()
        }

        historialAdapter.updateData(filteredList)
    }

    //############# Workout sorrera DialogScreen #############

    private fun WorkoutActivity.showDialogScreen() {
        val binding2 = ActivityDialogWorkoutBinding.inflate(layoutInflater) // inflar binding
        val dialog = Dialog(this)
        dialog.setContentView(binding2.root) // asignar root del binding
        dialog.show()

        binding2.btnAddTask.setOnClickListener {
            if (binding2.etIzena.text.isNotEmpty() && binding2.etData.text.isNotEmpty() && binding2.etDenboraTotala.text.isNotEmpty() && binding2.etDenboraAurrekusita.text.isNotEmpty()) {


                val izena = binding2.etIzena.text.toString()


                val dataStr = binding2.etData.text.toString()
                val formatua = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

                val data: Date? = try {
                    formatua.parse(dataStr)
                } catch (e: Exception) {
                    e.printStackTrace()
                    null
                }

                //Aldagaiak betetzea

                val denboraTotala: Double = binding2.etDenboraTotala.text.toString().toDouble()
                val denboraAurrekusita: Double =
                    binding2.etDenboraAurrekusita.text.toString().toDouble()
                val level: Level
                val urlArgazkia = binding2.etUrlArgazkia.text.toString()
                val urlBideo = binding2.etUrlBideo.text.toString()
                val selectedId = binding2.rgLevel.checkedRadioButtonId
                val selectedRadioButton: RadioButton = binding2.rgLevel.findViewById(selectedId)
                val idHistorial: Int = when (selectedRadioButton.text) {
                    getString(R.string.dialog_category_hasiberria) -> 1
                    getString(R.string.dialog_category_tarteko) -> 2
                    getString(R.string.dialog_category_aurreratua) -> 3
                    else -> 3
                }
                if (idHistorial == 1) {
                    level = Level.hasiberria
                } else if (idHistorial == 2) {
                    level = Level.tarteko
                } else {
                    level = Level.aurreratua
                }

                val workoutBerria =
                    Workout(
                        "null",
                        izena,
                        level,
                        denboraTotala,
                        denboraAurrekusita,
                        urlArgazkia,
                        urlBideo,
                        data,
                        0,
                        null
                    )

                WorkoutDao().registerWorkout(workoutBerria)
            }
            dialog.dismiss()
        }
    }

    //############# Log out botoia #############

    private fun showConfirmationDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Baieztapena")
        builder.setMessage("¿Ziur zaude?")

        // Botón "Sí"
        builder.setPositiveButton("Bai") { dialog, _ ->
            dialog.dismiss()  // primero cerrar el diálogo

            lifecycleScope.launch {
                settingsDataStore.edit { prefs ->
                    prefs[booleanPreferencesKey("rememberUser")] = false
                }
                auth.signOut()
            }

            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // cerrar la actividad actual de forma limpia
        }

        // Botón "No"
        builder.setNegativeButton("Ez") { dialog, _ ->
            dialog.dismiss()
        }

        // Mostrar el diálogo
        val dialog = builder.create()
        dialog.show()
    }
}