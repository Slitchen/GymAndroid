package com.example.toroloquendogym.Vista

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.toroloquendogym.Modelo.Dao.GeneralDao
import com.example.toroloquendogym.Modelo.Dao.UserDao
import com.example.toroloquendogym.Modelo.Dao.WorkoutDao
import com.example.toroloquendogym.Modelo.Pojos.FirebaseSingleton
import com.example.toroloquendogym.Modelo.Pojos.User
import com.example.toroloquendogym.R
import com.example.toroloquendogym.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Insets para la barra de estado y navegación
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initListeners()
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
                        //pasar por parametro el usertype del usuario!!
                        lifecycleScope.launch {
                            val intent = Intent(this@MainActivity, WorkoutActivity::class.java)
                            val users = UserDao().findWhere(email, "email")
                            Log.i("UserLogged", users.toString())
                            intent.putExtra("UserLogged", users[0])
                            startActivity(intent)
                        }

                    }
                    .addOnFailureListener {
                        binding.tvErrorLogin.text = getString(R.string.LogInFailure)
                        binding.tvErrorLogin.visibility = View.VISIBLE
                        binding.btnLogIn.setBackgroundColor(ContextCompat.getColor(this,android.R.color.holo_red_light))
                        binding.etPassword.setText("")
                    }
            }else{
                binding.tvErrorLogin.text = getString(R.string.introduceNombre)
                binding.tvErrorLogin.visibility = View.VISIBLE
                binding.btnLogIn.setBackgroundColor(ContextCompat.getColor(this,android.R.color.holo_red_light))
                binding.etPassword.setText("")
            }
        }
    }
}
