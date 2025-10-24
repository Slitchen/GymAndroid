package com.example.toroloquendogym.Modelo.Dao

import android.util.Log
import com.example.toroloquendogym.Modelo.Pojos.*
import com.example.toroloquendogym.databinding.ActivityMainBinding
import com.example.toroloquendogym.databinding.ActivityRegisterBinding
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentSnapshot
import kotlinx.coroutines.tasks.await
import java.util.Date

class WorkoutDao {

    var db = FirebaseSingleton.db


    // Devuelve todos los usuarios
    suspend fun findAll(): List<Workout> {
        val listaWorkouts = mutableListOf<Workout>()

        try {
            val workoutSnapshot = db.collection("workouts").get().await()

            for (workoutDoc in workoutSnapshot.documents) {
                listaWorkouts.add(GeneralDao().parseWorkout(workoutDoc.id, workoutDoc))
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return listaWorkouts
    }

    // Devuelve los usuarios filtrando por email
    suspend fun findWhere(filtro: String, campo: String): List<User> {
        val listaUsers = mutableListOf<User>()

        try {
            val userSnapshot = db.collection("users").whereEqualTo(campo, filtro).get().await()

            for (userDoc in userSnapshot.documents) {
                listaUsers.add(GeneralDao().parseUser(userDoc.id, userDoc))
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return listaUsers
    }

    //Metodo para registrar el usuario en la bd
    public fun registerUser(userBerria: User) {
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
                Log.i("UserInsertBD", "Error: $e")
            }
    }


}

