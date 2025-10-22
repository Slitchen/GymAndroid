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
import com.example.toroloquendogym.Modelo.Dao.MainDao
import com.example.toroloquendogym.Modelo.Pojos.FirebaseSingleton
import com.example.toroloquendogym.R
import com.example.toroloquendogym.databinding.ActivityMainBinding
import kotlinx.coroutines.launch
import kotlin.math.log

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //setContentView(R.layout.activity_main)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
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
            if (binding.etEmail.text.isNotEmpty() && binding.etPassword.text.isNotEmpty()){
                auth.signInWithEmailAndPassword(binding.etEmail.text.toString(), binding.etPassword.text.toString())
                    .addOnSuccessListener {
                        //pasar por parametro el usertype del usuario!!
                        val intent = Intent(this, WorkoutActivity::class.java)
                        lifecycleScope.launch {
                            val users = MainDao().findWhere(binding.etEmail.text.toString())
                            Log.i("UserExtraido", users.toString())
                        }
                        startActivity(intent)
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
