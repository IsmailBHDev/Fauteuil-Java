package ex1;

public class MoteurElec {
	private int puissance;
	
	public MoteurElec(int puissance) {
		this.puissance=puissance;
	}

	public int getPuissance() {
		return puissance;
	}

	public void setPuissance(int puissance) {
		this.puissance = puissance;
	}

	@Override
	public String toString() {
		return "MoteurElec [puissance=" + puissance + "]";
	}

}
