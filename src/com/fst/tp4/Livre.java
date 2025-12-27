package com.fst.tp4;

public class Livre extends Document {
    private String auteur;

    // Constructeur
    public Livre(String titre, int nbExemplaires, String auteur) {
        super(titre, nbExemplaires);
        this.auteur = auteur;
    }

    // Getter
    public String getAuteur() {
        return auteur;
    }

    // Setter
    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    // Méthode toString redéfinie
    @Override
    public String toString() {
        return "Livre [" + super.toString() +
                ", Auteur: " + auteur +
                "]";
    }
}
