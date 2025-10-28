package dspoo2122;

public class Main {
    public static void main(String[] args) {
        // Création de la compétition JCC 2021 avec capacité 30
        Jcc jcc2021 = new Jcc(30, 2021);

        // Création des films
        Documentaire film1 = new Documentaire("Le dernier refuge", "Ousman", "Mali", 86, "La guerre civile");
        film1.setNbPlacesReservees(30);

        Film film2 = new Film("Insurrection", "Jilani Saadi", "Tunisie", 105);
        film2.setNbPlacesReservees(45);

        // Ajout des films à la compétition
        jcc2021.ajoutFilm(film1);
        jcc2021.ajoutFilm(film2);

        // Affichage de tous les films en compétition
        jcc2021.listeFilmsJCC();

        // Calcul des ventes avec nombres d'étudiants fixés
        int nbEtudiantsFilm1 = 9;
        int nbEtudiantsFilm2 = 17;

        float totalFilm1 = film1.totalVenteBillets(nbEtudiantsFilm1);
        float totalFilm2 = film2.totalVenteBillets(nbEtudiantsFilm2);

        // Affichage des totaux
        System.out.println("\n--- Ventes individuelles ---");
        System.out.println(film1.titre + " : " + totalFilm1 + " DT");
        System.out.println(film2.titre + " : " + totalFilm2 + " DT");

        float totalJCC = totalFilm1 + totalFilm2;
        System.out.println("\nMontant total des ventes pour les JCC 2021 : " + totalJCC + " DT");
    }
}
