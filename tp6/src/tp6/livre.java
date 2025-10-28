package tp6;

public class livre extends article{
	private String nomEditeur;

	public String getNomEditeur() {
		return nomEditeur;
	}

	public void setNomEditeur(String nomEditeur) {
		this.nomEditeur = nomEditeur;
	}
	public livre() {};
	public livre(String t,int id,int nb,String na,String tt) {
		super(t,id,nb,na);
		this.nomEditeur=tt;
		
	};
	public String getType() {
		return "Livre";
	}
	

}
