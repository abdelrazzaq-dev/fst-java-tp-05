package com.fst.tp4;

public abstract class Document {
    private static int compteur = 0; // Compteur pour l'auto-incrémentation
    private final int numEnreg;
    private String titre;
    private int nbExemplaires;

    // Constructeur
    public Document(String titre, int nbExemplaires) {
        this.numEnreg = ++compteur; // Auto-incrémentation
        this.titre = titre;
        this.nbExemplaires = nbExemplaires;
    }

    // Getters
    public int getNumEnreg() {
        return numEnreg;
    }

    public String getTitre() {
        return titre;
    }

    public int getNbExemplaires() {
        return nbExemplaires;
    }

    // Setters
    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setNbExemplaires(int nbExemplaires) {
        this.nbExemplaires = nbExemplaires;
    }

    // Méthode toString redéfinie
    @Override
    public String toString() {
        return "N° Enreg: " + numEnreg +
                ", Titre: " + titre +
                ", Nb Exemplaires: " + nbExemplaires;
    }
}
