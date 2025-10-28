package tp6;

public class Periodique extends document {
    private String frequence;

    public Periodique(String titre, int numIdentification, int nbPages, String frequence) {
        super(titre, numIdentification, nbPages);
        this.frequence = frequence;
    }

    public String getFrequence() { return frequence; }

    public String getType() {
        return "Périodique";
    }

}


