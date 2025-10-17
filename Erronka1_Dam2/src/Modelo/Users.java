package Modelo;

import java.sql.Date;
import java.util.ArrayList;

import Modelo.Workout.Nivel;

public class Users {
	private String id ="";
	private String name ="";
    public static enum usertipe { Administrator, Trainer, User }
    private usertipe erabiltzailemota ;
	private String username ="";
	private String lastname ="";
	private String email="";
	private String pasahitza="";
	private Date jaiotze_data;
	private  ArrayList<Workout> workout = new ArrayList<>();
	
	public Users(String id , String username , String name, usertipe erabiltzailemota,  String lastname, String email, String pasahitza, Date jaiotze_data,
			ArrayList<Workout> workout) {
		super();
		this.username = username;
		this.name = name;
		this.erabiltzailemota =erabiltzailemota;
		this.lastname = lastname;
		this.email = email;
		this.pasahitza = pasahitza;
		this.jaiotze_data = jaiotze_data;
		this.workout = workout;
	}
	
	public Users() {
		super();
		this.id= id;
		this.name=name;
		this.erabiltzailemota = erabiltzailemota;
		this.username = username;
		this.lastname = lastname;
		this.email = email;
		this.pasahitza = pasahitza;
		this.jaiotze_data = jaiotze_data;
		this.workout = workout;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public usertipe getErabiltzailemota() {
		return erabiltzailemota;
	}

	public void setErabiltzailemota(usertipe erabiltzailemota) {
		this.erabiltzailemota = erabiltzailemota;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPasahitza() {
		return pasahitza;
	}
	public void setPasahitza(String pasahitza) {
		this.pasahitza = pasahitza;
	}
	public Date getJaiotze_data() {
		return jaiotze_data;
	}
	public void setJaiotze_data(Date jaiotze_data) {
		this.jaiotze_data = jaiotze_data;
	}
	public ArrayList<Workout> getWorkout() {
		return workout;
	}
	public void setWorkout(ArrayList<Workout> workout) {
		this.workout = workout;
	}
	
	@Override
	public String toString() {
		return "Users [username=" + username + ", lastname=" + lastname + ", email=" + email + ", pasahitza="
				+ pasahitza + ", jaiotze_data=" + jaiotze_data + ", workout=" + workout + "]";
	}
	
	
}
