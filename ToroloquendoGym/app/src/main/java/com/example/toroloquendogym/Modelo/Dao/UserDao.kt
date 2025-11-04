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
                listaUsers.add(GeneralDao().parseUser(userDoc.id, userDoc))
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
            "izena" to userBerria.izena,
            "abizena" to userBerria.abizena,
            "erabiltzailea" to userBerria.erabiltzailea,
            "email" to userBerria.email,
            "pasahitza" to userBerria.pasahitza,
            "jaioteData" to userBerria.jaioteData,
            "erabiltzaileMaila" to userBerria.erabiltzaileMaila,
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
