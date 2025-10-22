package com.example.toroloquendogym.Modelo.Dao

import android.util.Log
import com.example.toroloquendogym.Modelo.Pojos.*
import com.example.toroloquendogym.databinding.ActivityMainBinding
import com.example.toroloquendogym.databinding.ActivityRegisterBinding
import kotlinx.coroutines.tasks.await
import java.util.Date

class UserDao {

    var db = FirebaseSingleton.db

    // Devuelve todos los usuarios
    suspend fun findAll(): List<User> {
        val listaUsers = mutableListOf<User>()

        try {
            val userSnapshot = db.collection("users").get().await()

            for (userDoc in userSnapshot.documents) {
                listaUsers.add(parseUser(userDoc.id, userDoc))
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return listaUsers
    }

    // Devuelve los usuarios filtrando por email
    suspend fun findWhere(filtro: String, campo: String): List<User> {
        val listaUsers = mutableListOf<User>()

        try {
            val userSnapshot = db.collection("users")
                .whereEqualTo(campo, filtro)
                .get()
                .await()

            for (userDoc in userSnapshot.documents) {
                listaUsers.add(parseUser(userDoc.id, userDoc))
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return listaUsers
    }


    //Funcion para que se pueda reciclar la obtención de datos
    private suspend fun parseUser(userId: String, userDoc: com.google.firebase.firestore.DocumentSnapshot): User {
        val name = userDoc.getString("name") ?: ""
        val lastName = userDoc.getString("lastname") ?: ""
        val userName = userDoc.getString("username") ?: ""
        val email = userDoc.getString("email") ?: ""
        val password = userDoc.getString("password") ?: ""
        val timestamp = userDoc.get("birthDate") as? com.google.firebase.Timestamp
        val birthDate = timestamp?.toDate() ?: Date()
        val userTypeString: String = userDoc.getString("userType") ?: ""
        val userType: Usertype =
            runCatching { Usertype.valueOf(userTypeString.lowercase()) }.getOrElse { Usertype.user }

        // Workouts
        val workoutSnapshot = db.collection("users").document(userId).collection("workouts").get().await()

        val workoutList = workoutSnapshot.documents.map { workoutDoc ->
            val workoutId = workoutDoc.id
            val workoutName = workoutDoc.getString("name") ?: ""
            val levelString: String = workoutDoc.getString("level") ?: ""
            val level: Level =
                runCatching { Level.valueOf(levelString.lowercase()) }.getOrElse { Level.hasiberria }
            val denbora_tot = workoutDoc.getDouble("denbora_total") ?: 0.0
            val tiempo_pre = workoutDoc.getDouble("tiempo_previsto") ?: 0.0
            val timestampWorkout = workoutDoc.get("data") as? com.google.firebase.Timestamp
            val date = timestampWorkout?.toDate() ?: Date()
            val ejercicio_comple = workoutDoc.getString("ejercicio_completado") ?: ""

            // Works
            val workSnapshot =
                db.collection("users").document(userId).collection("workouts")
                    .document(workoutId).collection("work").get().await()

            val workList = workSnapshot.documents.map { workDoc ->
                val workId = workDoc.id
                val workName = workDoc.getString("name") ?: ""
                val tiempo = workDoc.getDouble("tiempo") ?: 0.0
                val url = workDoc.getString("url") ?: ""
                val descripcion = workDoc.getString("descripcion") ?: ""
                val repeticiones = workDoc.getLong("repeticiones")?.toInt() ?: 0
                val series = workDoc.getLong("series")?.toInt() ?: 0
                val descanso = workDoc.getLong("descanso")?.toInt() ?: 0

                Work(
                    workId,
                    workName,
                    tiempo,
                    url,
                    descripcion,
                    repeticiones,
                    series,
                    descanso
                )
            }

            Workout(
                workoutId,
                workoutName,
                level,
                denbora_tot,
                tiempo_pre,
                date,
                ejercicio_comple,
                workList.toMutableList()
            )
        }

        return User(
            userId,
            name,
            lastName,
            userName,
            email,
            password,
            birthDate,
            userType,
            workoutList.toMutableList()
        )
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
                Log.i("UserInsertBD","Error: $e")
            }
    }

}
