package tp6;

public class TestBibliotheque {
    public static void main(String[] args) {
        bibliotheque biblio = new bibliotheque(10);

       
        biblio.ajoutDoc(new document("Algorithmes et Structures", 3, 120));
        biblio.ajoutDoc(new article("Programmation en C", 1, 15, "Dr. Hamed"));
        biblio.ajoutDoc(new livre("Programmation Orientée Objet", 2, 400, "Sami Ben Amor", "ENI"));
        biblio.ajoutDoc(new Periodique("Science & Vie", 4, 30, "Mensuel"));
 

    
        biblio.inventaireDoc();

        // Listes spécialisées
        System.out.println("\n=== Liste des livres ===");
        biblio.listeLivres().inventaireDoc();

        System.out.println("\n=== Liste des articles ===");
        biblio.listeArticles().inventaireDoc();

        System.out.println("\n=== Liste des périodiques ===");
        biblio.listePeriodiques().inventaireDoc();

        System.out.println("\n=== Suppression du document numéro 2 ===");
        biblio.supprimDoc(2);
        biblio.inventaireDoc();
    }
}

