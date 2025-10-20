package com.example.toroloquendogym.Vista

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.toroloquendogym.Modelo.FirebaseSingleton
import com.example.toroloquendogym.R
import com.example.toroloquendogym.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //setContentView(R.layout.activity_register)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.registerLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initListeners()
    }

    private fun initListeners() {
        binding.tvLogIn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        binding.btnAcept.setOnClickListener {
            val auth = FirebaseSingleton.auth
            if (binding.etEmail.text.isNotEmpty() && binding.etPassWord.text.isNotEmpty() && binding.etName.text.isNotEmpty() && binding.etUser.text.isNotEmpty() && binding.etLastname.text.isNotEmpty() && binding.etBithDate.text.isNotEmpty()){
                auth.createUserWithEmailAndPassword(binding.etEmail.text.toString(), binding.etPassWord.text.toString())
                    .addOnSuccessListener {val intent = Intent(this, MainActivity::class.java)
                        startActivity(intent) }
                    .addOnFailureListener {
                        if(binding.etPassWord.text.length < 6) {
                            binding.tvErrorLogin.text = getString(R.string.RegisterFailure3)
                            binding.tvErrorLogin.visibility = View.VISIBLE
                            binding.btnAcept.setBackgroundColor(
                                ContextCompat.getColor(this, android.R.color.holo_red_light)
                            )
                            binding.etPassWord.setText("")
                        }else{
                            binding.tvErrorLogin.text = getString(R.string.RegisterFailure)
                            binding.tvErrorLogin.visibility = View.VISIBLE
                            binding.btnAcept.setBackgroundColor(ContextCompat.getColor(this,android.R.color.holo_red_light))
                            binding.etEmail.setText("")
                        }
                    }
            }else{
                binding.tvErrorLogin.text = getString(R.string.RegisterFailure2)
                binding.tvErrorLogin.visibility = View.VISIBLE
                binding.btnAcept.setBackgroundColor(ContextCompat.getColor(this,android.R.color.holo_red_light))
                binding.etEmail.setText("")
            }
        }
    }
}