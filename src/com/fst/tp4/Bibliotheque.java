package com.fst.tp4;

public class Bibliotheque {
    private Document[] documents;
    private int nombreDocuments;

    public Bibliotheque(int capacite) {
        this.documents = new Document[capacite];
        this.nombreDocuments = 0;
    }

    public void afficherDocuments() {
        System.out.println("--- Liste des documents (" + nombreDocuments + " / " + documents.length + ") ---");
        if (nombreDocuments == 0) {
            System.out.println("La bibliothèque est vide.");
            return;
        }

        for (int i = 0; i < nombreDocuments; i++) {
            System.out.println(documents[i]);
        }
        System.out.println("-------------------------------------------------");
    }

    public boolean ajouter(Document doc) {
        if (nombreDocuments < documents.length) {
            documents[nombreDocuments] = doc;
            nombreDocuments++;
            System.out.println("Document ajouté: " + doc.getTitre() + " (N° Enreg: " + doc.getNumEnreg() + ")");
            return true;
        } else {
            System.out.println("Échec de l'ajout: La bibliothèque est pleine.");
            return false;
        }
    }

    public boolean supprimer(Document doc) {
        for (int i = 0; i < nombreDocuments; i++) {
            if (documents[i].equals(doc) || documents[i].getNumEnreg() == doc.getNumEnreg()) {

                for (int j = i; j < nombreDocuments - 1; j++) {
                    documents[j] = documents[j + 1];
                }
                documents[nombreDocuments - 1] = null;
                nombreDocuments--;
                System.out.println("Document supprimé: " + doc.getTitre() + " (N° Enreg: " + doc.getNumEnreg() + ")");
                return true;
            }
        }
        System.out.println("Échec de la suppression: Document non trouvé.");
        return false;
    }

    public Document document(int numEnrg) {
        for (int i = 0; i < nombreDocuments; i++) {
            if (documents[i].getNumEnreg() == numEnrg) {
                return documents[i];
            }
        }
        return null;
    }

    public void afficherAuteurs() {
        System.out.println("--- Liste des Auteurs (Livres) ---");
        boolean auteurTrouve = false;
        for (int i = 0; i < nombreDocuments; i++) {
            if (documents[i] instanceof Livre) {
                Livre livre = (Livre) documents[i];
                System.out.println("- " + livre.getAuteur());
                auteurTrouve = true;
            }
        }
        if (!auteurTrouve) {
            System.out.println("Aucun Livre trouvé dans la bibliothèque.");
        }
        System.out.println("---------------------------------");
    }
}
