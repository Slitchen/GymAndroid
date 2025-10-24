package com.example.toroloquendogym.Vista

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.toroloquendogym.Modelo.Pojos.User
import com.example.toroloquendogym.Modelo.Pojos.Usertype
import com.example.toroloquendogym.R
import com.example.toroloquendogym.Vista.rvHistoriala.HistorialAdapter
import com.example.toroloquendogym.databinding.ActivityWorkoutBinding

//poner esto cuando la base de datos esté guardando los usuario (val userType: Usertype)
class WorkoutActivity() : AppCompatActivity() {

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
        initListeners( usertype, user)

    }

    private fun initUI(user : User?) {
        //crear el CategoriasAdapter, pasarle la lista y enlazar ese Adapter al ReclyclerView del layout
        historialAdapter = HistorialAdapter(user?.workouts ?: mutableListOf())
        binding.rvHistorial.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvHistorial.adapter = historialAdapter
    }
        private fun initListeners(usertype: Usertype, user : User?) {

        if(usertype == Usertype.trainer){
            binding.fabAddTask.visibility = View.VISIBLE
        }

        binding.btnLogOut.setOnClickListener {
            showConfirmationDialog()
        }

        binding.btnUser.setOnClickListener {

            val intent = Intent(this, SettingsActivity::class.java)
            intent.putExtra("UserLogged", user)
            startActivity(intent)
        }
    }

    private fun showConfirmationDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Confirmación")
        builder.setMessage("¿Estás seguro de hacer esto?")

        // Botón "Sí"
        builder.setPositiveButton("Sí") { dialog, _ ->
            dialog.dismiss()  // primero cerrar el diálogo
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // cerrar la actividad actual de forma limpia
        }

        // Botón "No"
        builder.setNegativeButton("No") { dialog, _ ->
            dialog.dismiss()
        }

        // Mostrar el diálogo
        val dialog = builder.create()
        dialog.show()
    }
}