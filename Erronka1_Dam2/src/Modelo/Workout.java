package Modelo;

import java.sql.Date;
import java.util.ArrayList;

public class Workout {    

    private String id = "";
    private String izena = "";
    public static enum Nivel { Hasiberria, Tarteko, Aurreratua }
    private Nivel maila;
    private double denbora_tot = 0.00;
    private double tiempo_pre = 0.00;
    private Date data;
    private String ejercicio_comple = "";
    private ArrayList<Works> ejercicios = new ArrayList<>();

    // Constructor con nivel
    public Workout(String id, String izena, Nivel maila, double denbora_tot, double tiempo_pre, Date data, String ejercicio_comple,
                   ArrayList<Works> ejercicios) {

        super();
        this.id = id;
        this.izena = izena;
        this.maila = maila; 
        this.denbora_tot = denbora_tot;
        this.tiempo_pre = tiempo_pre;
        this.data = data;
        this.ejercicio_comple = ejercicio_comple;
        this.ejercicios = ejercicios;
    }

    public Nivel getMaila() {
		return maila;
	}

	public void setMaila(Nivel maila) {
		this.maila = maila;
	}

    public Workout() {
        super();
    }

    // Getters y setters
    public String getId() { 
    	return id; 
    }
    public void setId(String id) { 
    	this.id = id; 
    	}

    public String getIzena() { 
    	return izena; 
    	}
    public void setIzena(String izena) { 
    	this.izena = izena; 
    	}

    public Nivel getNivel() { 
    	return maila; 
    	}
    public void setNivel(Nivel nivel) { 
    	this.maila = nivel; 
    	}

    public double getDenbora_tot() { 
    	return denbora_tot; 
    	}
    public void setDenbora_tot(double denbora_tot) { 
    	this.denbora_tot = denbora_tot; 
    	}

    public double getTiempo_pre() { 
    	return tiempo_pre; 
    }
    public void setTiempo_pre(double tiempo_pre) { 
    	this.tiempo_pre = tiempo_pre; 
    	}

    public Date getData() { 
    	return data; 
    	}
    public void setData(Date data) { 
    	this.data = data; 
    	}

    public String getEjercicio_comple() { return ejercicio_comple; }
    public void setEjercicio_comple(String ejercicio_comple) { 
    	this.ejercicio_comple = ejercicio_comple; 
    	}

    public ArrayList<Works> getEjercicios() {
    	return ejercicios; 
    	}
    public void setEjercicios(ArrayList<Works> ejercicios) { 
    	this.ejercicios = ejercicios; 
    	}

   
}

	
	
	
	

	