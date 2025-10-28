package dspoo2122;

public class Film {
	public String titre;
	public String realisateur;
	public String PaysOrigine;
	public double duree;
	private int NbPlacesReservees;
	public int getNbPlacesReservees() {
		return NbPlacesReservees;
	}
	public void setNbPlacesReservees(int nbplacesreservees) {
		this.NbPlacesReservees = nbplacesreservees;
	}
	public Film (String titre, String r, String pays, int d) {
		this.titre=titre;
		this.realisateur=r;
		this.PaysOrigine=pays;
		this.duree=d;
	}
	
	public String toString() {
		return this.titre+" de "+this.realisateur+" ("+this.PaysOrigine+") - "+this.duree+"min.";
	}
	
	public float totalVenteBillets(int nbEtudiants) {
	    // Vérification de la contrainte
	    if (nbEtudiants > NbPlacesReservees) 
	        nbEtudiants = NbPlacesReservees;

	    int nbPublic = NbPlacesReservees - nbEtudiants;

	    float total = nbEtudiants * 2 + nbPublic * 3;
	    return total;
	}

}
