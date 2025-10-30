package ex1;

import java.util.Arrays;

public class FauteuilsClassic extends Fauteuil{

	private RoueAvant[] roueAvant= new RoueAvant[2];
	private RoueArrier[] roueArrier= new RoueArrier[2];
	
	public FauteuilsClassic(double prix, String tissu, String metal, RoueAvant roueAvant1, RoueAvant roueAvant2, RoueArrier roueArrier1, RoueArrier roueArrier2) {
		super(prix, tissu, metal);
		this.roueArrier[0]=roueArrier1;
		this.roueArrier[1]=roueArrier2;

		this.roueAvant[0]=roueAvant1;
		this.roueAvant[1]=roueAvant2;
		
	}



	public RoueAvant[] getRoueAvant() {
		return roueAvant;
	}

	public void setRoueAvant(RoueAvant[] roueAvant) {
		this.roueAvant = roueAvant;
	}

	public RoueArrier[] getRoueArrier() {
		return roueArrier;
	}

	public void setRoueArrier(RoueArrier[] roueArrier) {
		this.roueArrier = roueArrier;
	}

	@Override
	public String toString() {
		return "FauteuilsClassic [roueAvant=" + Arrays.toString(roueAvant) + ", roueArrier="
				+ Arrays.toString(roueArrier) + "]";
	}
	
	


}
