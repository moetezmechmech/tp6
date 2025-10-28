package tp6;

public class article extends document {
	private String nomAuteur;

	public String getNomAuteur() {
		return nomAuteur;
	}

	public void setNomAuteur(String nomAuteur) {
		this.nomAuteur = nomAuteur;
	}
	
	public article() {};
	public article(String t,int id,int nb,String na) {
		super(t,id,nb);
		this.nomAuteur=na;
	}
	public String getType() {
		return "article";
	}

}
