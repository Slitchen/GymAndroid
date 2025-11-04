package com.example.toroloquendogym.Modelo.Dao

import android.util.Log
import com.example.toroloquendogym.Modelo.Pojos.*
import com.example.toroloquendogym.databinding.ActivityMainBinding
import com.example.toroloquendogym.databinding.ActivityRegisterBinding
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentSnapshot
import kotlinx.coroutines.tasks.await
import java.util.Date

class GeneralDao {

    var db = FirebaseSingleton.db

    //Funcion para que se pueda reciclar la obtención de datos
    public suspend fun parseUser(userId: String, userDoc: DocumentSnapshot): User {
        val name = userDoc.getString("izena") ?: ""
        val lastName = userDoc.getString("abizena") ?: ""
        val userName = userDoc.getString("erabiltzailea") ?: ""
        val email = userDoc.getString("email") ?: ""
        val password = userDoc.getString("pasahitza") ?: ""
        val timestamp = userDoc.get("jaioteData") as? Timestamp
        val erabiltzaileMaila = userDoc.getLong("erabiltzaileMaila")?.toInt() ?: 0
        val birthDate = timestamp?.toDate() ?: Date()
        val userTypeString: String = userDoc.getString("userType") ?: ""
        val userType: Usertype =
            runCatching { Usertype.valueOf(userTypeString.lowercase()) }.getOrElse { Usertype.user }

        // Workouts
        val workoutSnapshot =
            db.collection("users").document(userId).collection("workouts").get().await()

        val workoutList = workoutSnapshot.documents.map { workoutDoc ->
            val workoutId = workoutDoc.id
            val workoutName = workoutDoc.getString("izena") ?: ""
            val levelString: String = workoutDoc.getString("level") ?: ""
            val level: Level =
                runCatching { Level.valueOf(levelString.lowercase()) }.getOrElse { Level.hasiberria }
            val denbora_tot = workoutDoc.getDouble("denbora_totala") ?: 0.0
            val urlArgazkia = workoutDoc.getString("urlArgazkia") ?: ""
            val urlBideo = workoutDoc.getString("urlBideo") ?: ""
            val denbora_aurrekusita = workoutDoc.getDouble("denbora_aurreikusita") ?: 0.0
            val timestamp = workoutDoc.get("data") as? Timestamp
            val data = timestamp?.toDate() ?: Date()
            val egindako_ariketaren_portzentai =
                workoutDoc.getLong("egindako_ariketaren_portzentaia")?.toInt() ?: 0


            // Works
            val workSnapshot =
                db.collection("users").document(userId).collection("workouts")
                    .document(workoutId).collection("works").get().await()

            val workList = workSnapshot.documents.map { workDoc ->
                val workId = workDoc.id
                val workName = workDoc.getString("izena") ?: ""
                val denbora = workDoc.getDouble("denbora") ?: 0.0
                val url = workDoc.getString("url") ?: ""
                val deskribapena = workDoc.getString("deskribapena") ?: ""
                val errepikamenak = workDoc.getLong("errepikamenak")?.toInt() ?: 0
                val serieak = workDoc.getLong("serieak")?.toInt() ?: 0
                val deskantsua = workDoc.getLong("deskantsua")?.toInt() ?: 0

                Work(
                    workId,
                    workName,
                    denbora,
                    url,
                    deskribapena,
                    errepikamenak,
                    serieak,
                    deskantsua
                )
            }

            Workout(
                workoutId,
                workoutName,
                level,
                denbora_tot,
                denbora_aurrekusita,
                urlArgazkia,
                urlBideo,
                data,
                egindako_ariketaren_portzentai,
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
            erabiltzaileMaila,
            workoutList.toMutableList()
        )
    }

    public suspend fun parseWorkout(workoutId: String, workoutDoc: DocumentSnapshot): Workout {
        val workoutName = workoutDoc.getString("izena") ?: ""
        val levelString: String = workoutDoc.getString("level") ?: ""
        val level: Level =
            runCatching { Level.valueOf(levelString.lowercase()) }.getOrElse { Level.hasiberria }
        val denbora_tot = workoutDoc.getDouble("denbora_totala") ?: 0.0
        val urlArgazkia = workoutDoc.getString("urlArgazkia") ?: ""
        val urlBideo = workoutDoc.getString("urlBideo") ?: ""
        val denbora_aurrekusita = workoutDoc.getDouble("denbora_aurreikusita") ?: 0.0
        val timestamp = workoutDoc.get("data") as? Timestamp
        val data = timestamp?.toDate() ?: Date()
        val egindako_ariketaren_portzentai =
            workoutDoc.getLong("egindako_ariketaren_portzentaia")?.toInt() ?: 0

        // Work
        val workSnapshot =
            db.collection("workouts").document(workoutId).collection("works").get().await()

        val workList = workSnapshot.documents.map { workDoc ->
            val workId = workDoc.id
            val workName = workDoc.getString("izena") ?: ""
            val denbora = workDoc.getDouble("denbora") ?: 0.0
            val url = workDoc.getString("url") ?: ""
            val deskribapena = workDoc.getString("deskribapena") ?: ""
            val errepikamenak = workDoc.getLong("errepikamenak")?.toInt() ?: 0
            val serieak = workDoc.getLong("serieak")?.toInt() ?: 0
            val deskantsua = workDoc.getLong("deskantsua")?.toInt() ?: 0

            Work(
                workId,
                workName,
                denbora,
                url,
                deskribapena,
                errepikamenak,
                serieak,
                deskantsua
            )
        }
        return Workout(
            workoutId,
            workoutName,
            level,
            denbora_tot,
            denbora_aurrekusita,
            urlArgazkia,
            urlBideo,
            data,
            egindako_ariketaren_portzentai,
            workList.toMutableList()
        )
    }

    public suspend fun igoUser(userBerria: User){
        // Creamos una copia del artista sin la lista de canciones para guardar solo los datos básicos
        val userParaGuardar = hashMapOf(
            "izena" to userBerria.izena,
            "abizena" to userBerria.abizena,
            "erabiltzailea" to userBerria.erabiltzailea,
            "email" to userBerria.email,
            "pasahitza" to userBerria.pasahitza,
            "jaioteData" to userBerria.jaioteData,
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
