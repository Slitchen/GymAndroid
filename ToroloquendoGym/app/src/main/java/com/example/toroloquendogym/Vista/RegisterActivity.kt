package com.example.toroloquendogym.Vista

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.RadioButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.toroloquendogym.Modelo.Dao.UserDao
import com.example.toroloquendogym.Modelo.Pojos.FirebaseSingleton
import com.example.toroloquendogym.Modelo.Pojos.Kontroladorea
import com.example.toroloquendogym.Modelo.Pojos.User
import com.example.toroloquendogym.Modelo.Pojos.Usertype
import com.example.toroloquendogym.R
import com.example.toroloquendogym.databinding.ActivityRegisterBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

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
                    .addOnSuccessListener {

                        val izena =  binding.etName.text.toString()
                        val abizena = binding.etLastname.text.toString()
                        val email = binding.etEmail.text.toString()
                        val user = binding.etUser.text.toString()
                        val pasahitza = binding.etPassWord.text.toString()

                        val jaiotEgunaStr = binding.etBithDate.text.toString()
                        val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

                        val jaiotEguna: Date? = try {
                            formato.parse(jaiotEgunaStr)
                        } catch (e: Exception) {
                            e.printStackTrace()
                            null
                        }

                        var erabiltzaileMaila = 0;
                        var userType: Usertype
                        val selectedId = binding.rgUserType.checkedRadioButtonId
                        val selectedRadioButton: RadioButton = binding.rgUserType.findViewById(selectedId)
                        val idCategoria: Int = when(selectedRadioButton.text){
                            getString(R.string.User) -> 1
                            getString(R.string.Trainer) -> 2
                            else -> 1
                        }
                        if(idCategoria == 1){
                            userType = Usertype.user
                        }else{
                            userType = Usertype.trainer
                        }
                        if(idCategoria == 2){
                            erabiltzaileMaila = 2;
                        }

                        val userBerria = User("null", izena, abizena, user, email, pasahitza, jaiotEguna, userType, erabiltzaileMaila, null)
                        val kontroladorea = Kontroladorea(users = mutableListOf(userBerria))

                        Log.i("Usertype", userBerria.toString())
                        Log.i("Kontroladorea", kontroladorea.toString())

                        UserDao().registerUser(userBerria)


                        val intent = Intent(this, MainActivity::class.java)
                        startActivity(intent)

                    }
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