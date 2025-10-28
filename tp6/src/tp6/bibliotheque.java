package tp6;

public class bibliotheque {
    private document[] listDoc;
    private int nbDocuments;
    final int capacite;

    public bibliotheque(int capacite) {
        this.capacite = capacite;
        this.nbDocuments = 0;
        this.listDoc = new document[capacite];
    }

    public int getCapacite() { return capacite; }
    public int getNombreDocuments() { return nbDocuments; }

    public void ajoutDoc(document d) {
        if (nbDocuments >= capacite) {
            System.out.println("Bibliothèque pleine !");
        }
        int i = nbDocuments - 1;
        while (i >= 0 && listDoc[i].id > d.id) {
            listDoc[i + 1] = listDoc[i];
            i--;
        }
        listDoc[i + 1] = d;
        nbDocuments++;
    }

    
    public void supprimDoc(int num) {
        int pos = -1;
        for (int i = 0; i < nbDocuments; i++) {
            if (listDoc[i].id == num) {
                pos = i;
                break;
            }
        }
        if (pos == -1) {
            System.out.println("Document non trouvé !");
            return;
        }
        for (int i = pos; i < nbDocuments - 1; i++) {
            listDoc[i] = listDoc[i + 1];
        }
        nbDocuments--;
        System.out.println("Document supprimé avec succès.");
    }


    public void inventaireDoc() {
        System.out.println("\n--- Inventaire des documents ---");
        for (int i = 0; i < nbDocuments; i++) {
            listDoc[i].Edition();
            System.out.println("-------------------");
        }
    }

    // 🔹 Filtrage : Livres
    public bibliotheque listeLivres() {
        bibliotheque b = new bibliotheque(capacite);
        for (int i = 0; i < nbDocuments; i++)
            if (listDoc[i] instanceof livre)
                b.ajoutDoc(listDoc[i]);
        return b;
    }

    
    public bibliotheque listeArticles() {
        bibliotheque b = new bibliotheque(capacite);
        for (int i = 0; i < nbDocuments; i++)
            if (listDoc[i] instanceof article && !(listDoc[i] instanceof livre))
                b.ajoutDoc(listDoc[i]);
        return b;
    }

    // 🔹 Filtrage : Documents simples
    public bibliotheque listeDocsSimples() {
        bibliotheque b = new bibliotheque(capacite);
        for (int i = 0; i < nbDocuments; i++)
            if (listDoc[i].getClass() == document.class)
                b.ajoutDoc(listDoc[i]);
        return b;
    }

    // 🔹 Filtrage : Périodiques
    public bibliotheque listePeriodiques() {
        bibliotheque b = new bibliotheque(capacite);
        for (int i = 0; i < nbDocuments; i++)
            if (listDoc[i] instanceof Periodique)
                b.ajoutDoc(listDoc[i]);
        return b;
    }
}

