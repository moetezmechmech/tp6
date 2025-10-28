package dspoo2122;

public class Documentaire extends Film {
    private String sujet;
    private static float tarif = 2.0f; // même tarif pour tous les documentaires

    // Constructeur
    public Documentaire(String titre, String r, String pays, int d, String sujet) {
        super(titre, r, pays, d);
        this.sujet = sujet;
    }

    // Redéfinition de toString()
    @Override
    public String toString() {
        return super.toString() + " Sujet : " + sujet;
    }

    // Redéfinition de totalVenteBillets()
    @Override
    public float totalVenteBillets(int nv) {
        return nv * tarif;
    }
}
