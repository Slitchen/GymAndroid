package com.example.toroloquendogym.Modelo.Dao

import android.util.Log
import com.example.toroloquendogym.Modelo.Pojos.FirebaseSingleton
import com.example.toroloquendogym.Modelo.Pojos.Kontroladorea
import com.example.toroloquendogym.Modelo.Pojos.User
import com.example.toroloquendogym.Modelo.Pojos.Usertype
import com.example.toroloquendogym.Modelo.Pojos.Workout
import com.example.toroloquendogym.databinding.ActivityRegisterBinding
import java.util.Date
import kotlin.String
import kotlin.random.Random


class registerDao {

    private lateinit var binding: ActivityRegisterBinding

    public fun insertarUser(userBerria: User) {
        val db = FirebaseSingleton.db

        // Creamos una copia del artista sin la lista de canciones para guardar solo los datos básicos
        val userParaGuardar = hashMapOf(
            "name" to userBerria.name,
            "lastname" to userBerria.lastName,
            "username" to userBerria.userName,
            "email" to userBerria.email,
            "password" to userBerria.password,
            "birthDate" to userBerria.birthDate,
            "userType" to userBerria.userType,
        )

        db.collection("users")
            .add(userParaGuardar)
            .addOnSuccessListener { usersDocRef ->
                Log.i("UserInsertBD", "users $usersDocRef insertado")
            }
            .addOnFailureListener { e ->
                Log.i("UserInsertBD","Error: $e")
            }
    }
}
