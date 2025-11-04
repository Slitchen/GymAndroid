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
        } catch (e: Exception)  {
            e.printStackTrace()
        }

        return listaWorkouts
    }

    //Metodo para registrar el workout en la bd
    public fun registerWorkout(workoutBerria: Workout) {
        // Creamos una copia del artista sin la lista de canciones para guardar solo los datos básicos
        val workoutParaGuardar = hashMapOf(
            "izena" to workoutBerria.izena,
            "level" to workoutBerria.level,
            "data" to workoutBerria.data,
            "urlArgazkia" to workoutBerria.urlArgazkia,
            "urlBideo" to workoutBerria.urlBideo,
            "egindako_ariketaren_portzentaia" to workoutBerria.egindako_ariketaren_portzentai,
            "denbora_totala" to workoutBerria.denbora_tot,
            "denbora_aurreikusita" to workoutBerria.denbora_aurrekusita,
        )

        db.collection("workouts")
            .add(workoutParaGuardar)
            .addOnSuccessListener { workoutDocRef ->
                Log.i("workoutInsertBD", "workout $workoutDocRef insertado")
            }
            .addOnFailureListener { e ->
                Log.i("workoutInsertBD", "Error: $e")
            }
    }


}

