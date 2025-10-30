package ex1;

public class Fauteuil {
	private double prix;
	private String tissu;
	private String metal;
	
	public Fauteuil (double prix, String tissu, String metal) {
		this.prix=prix;
		this.tissu=tissu;
		this.metal=metal;
	}

	
	public double getPrix() {
		return prix;
	}


	public void setPrix(double prix) {
		this.prix = prix;
	}


	public String getTissu() {
		return tissu;
	}


	public void setTissu(String tissu) {
		this.tissu = tissu;
	}


	public String getMetal() {
		return metal;
	}


	public void setMetal(String metal) {
		this.metal = metal;
	}


	@Override
	public String toString() {
		return "Fauteuil [prix=" + prix + ", tissu=" + tissu + ", metal=" + metal + "]";
	}
	
	
}
