package dspoo2122;

public class Jcc {
    private Film[] competition;
    private int annee;
    private final int NBFMAX = 30;
    private int nbF;

    // Constructeur
    public Jcc(int taille, int annee) {
        competition = new Film[Math.min(taille, NBFMAX)];
        this.annee = annee;
        this.nbF = 0;
    }

    // ajoutFilm()
    public void ajoutFilm(Film f) {
        if (nbF < competition.length) {
            competition[nbF] = f;
            nbF++;
        } else {
            System.out.println("La compétition est au complet !");
        }
    }

    // listeFilmsJCC()
    public void listeFilmsJCC() {
        System.out.println(" Liste des films en compétition JCC " + annee + " :");
        for (int i = 0; i < nbF; i++) {
            System.out.println("- " + competition[i]);
        }
    }

 

   
}

