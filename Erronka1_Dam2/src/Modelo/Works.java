package Modelo;

public class Works {
	private String id ="";
	private String izena ="";
	private double dembora=0.00;
	private String url ="";
	private String deskribapena="";
	private int errepikapenak=0;
	private int seriea =0;
	private double deskantzua=0.00;
	
	
	
	public Works(String id ,String izena, double dembora, String url, String deskribapena, int errepikapenak, int seriea,double deskantzua) {
		super();
		this.id= id;
		this.izena = izena;
		this.dembora = dembora;
		this.url = url;
		this.deskribapena = deskribapena;
		this.errepikapenak = errepikapenak;
		this.seriea = seriea;
		this.deskantzua = deskantzua;
	}
	


	public Works() {
		super();
		this.id= id;
		this.izena = izena;
		this.dembora = dembora;
		this.url = url;
		this.deskribapena = deskribapena;
		this.errepikapenak = errepikapenak;
		this.seriea = seriea;
		this.deskantzua = deskantzua;
	}
	public double getDeskantzua() {
		return deskantzua;
	}



	public void setDeskantzua(double deskantzua) {
		this.deskantzua = deskantzua;
	}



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
	public double getDembora() {
		return dembora;
	}
	public void setDembora(double dembora) {
		this.dembora = dembora;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getDeskribapena() {
		return deskribapena;
	}
	public void setDeskribapena(String deskribapena) {
		this.deskribapena = deskribapena;
	}
	public int getErrepikapenak() {
		return errepikapenak;
	}
	public void setErrepikapenak(int errepikapenak) {
		this.errepikapenak = errepikapenak;
	}
	public int getSeriea() {
		return seriea;
	}
	public void setSeriea(int seriea) {
		this.seriea = seriea;
	}

	@Override
	public String toString() {
		return "Works [izena=" + izena + ", dembora=" + dembora + ", url=" + url + ", deskribapena=" + deskribapena
				+ ", errepikapenak=" + errepikapenak + ", seriea=" + seriea + "]";
	}
	
	
}
