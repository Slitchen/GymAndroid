package com.example.toroloquendogym.Modelo.Dao

import com.example.toroloquendogym.Modelo.Pojos.*
import com.example.toroloquendogym.databinding.ActivityMainBinding
import kotlinx.coroutines.tasks.await
import java.util.Date

class MainDao {

    private lateinit var binding: ActivityMainBinding

    // Devuelve todos los usuarios
    suspend fun findAll(): List<User> {
        val db = FirebaseSingleton.db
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
    suspend fun findWhere(email: String): List<User> {
        val db = FirebaseSingleton.db
        val listaUsers = mutableListOf<User>()

        try {
            val userSnapshot = db.collection("users")
                .whereEqualTo("email", email)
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

    // Función auxiliar para convertir un DocumentSnapshot en User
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
        val db = FirebaseSingleton.db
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
}
