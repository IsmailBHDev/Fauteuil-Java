package ex1;

public class FauteuilsElec extends FauteuilsClassic{

	private MoteurElec moteur;
	
	public FauteuilsElec(double prix, String tissu, String metal, RoueAvant roueAvant1, RoueAvant roueAvant2, RoueArrier roueArrier1, RoueArrier roueArrier2, MoteurElec moteur) {
		super(prix,tissu,metal, roueAvant1, roueAvant2, roueArrier1, roueArrier2);
		this.moteur=moteur;
	}	

}
