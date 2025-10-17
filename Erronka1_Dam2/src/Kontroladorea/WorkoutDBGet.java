package Kontroladorea;

import Modelo.Workout;
import Modelo.Works;

import java.sql.Date;
import java.util.ArrayList;

public class WorkoutDBGet {

    public ArrayList<Workout> obtenerDatosSimulados() {
        ArrayList<Workout> lista = new ArrayList<>();

        // Crear tres objetos Workout
        Workout w1 = new Workout(
                "1",
                "Cardio 1",
                Workout.Nivel.Hasiberria,
                30.0,
                25.0,
                Date.valueOf("2025-10-16"),
                "80%",
                obtenerDatosworks()
        );

        Workout w2 = new Workout(
                "2",
                "Fuerza 2",
                Workout.Nivel.Tarteko,
                45.0,
                40.0,
                Date.valueOf("2025-10-17"),
                "70%",
                obtenerDatosworks()
        );

        Workout w3 = new Workout(
                "3",
                "Yoga 3",
                Workout.Nivel.Aurreratua,
                60.0,
                60.0,
                Date.valueOf("2025-10-18"),
                "100%",
                obtenerDatosworks()
        );

        // Agregar al ArrayList
        lista.add(w1);
        lista.add(w2);
        lista.add(w3);

        return lista;
    }
    
    
    public ArrayList<Works> obtenerDatosworks() {
        ArrayList<Works> lista = new ArrayList<>();
 // Creación de tres ejercicios (Works)
    Works ejercicio1 = new Works(
        "E1",
        "Flexiones",
        5.0, // minutos
        "https://www.youtube.com/watch?v=IODxDxX7oi4",
        "Ejercicio básico de pecho, hombros y tríceps. Mantén la espalda recta.",
        15, // repeticiones
        3,   // series
        2.00
    );

    Works ejercicio2 = new Works(
        "E2",
        "Sentadillas",
        7.0,
        "https://www.youtube.com/watch?v=aclHkVaku9U",
        "Trabaja piernas y glúteos. Cuida la postura bajando sin arquear la espalda.",
        20,
        4,
        2.00
    );

    Works ejercicio3 = new Works(
        "E3",
        "Plancha abdominal",
        3.0,
        "https://www.youtube.com/watch?v=pSHjTRCQxIw",
        "Fortalece el core manteniendo el cuerpo alineado. No hundas la cadera.",
        1, // 1 repetición (por tiempo)
        3,
        2.00
    );
    lista.add(ejercicio1);
    lista.add(ejercicio2);
    lista.add(ejercicio3);

    return lista;
    }
}
