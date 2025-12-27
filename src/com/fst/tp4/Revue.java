package com.fst.tp4;

public class Revue extends Document {
    private int mois;
    private int annee;

    // Constructeur
    public Revue(String titre, int nbExemplaires, int mois, int annee) {
        super(titre, nbExemplaires);
        this.mois = mois;
        this.annee = annee;
    }

    // Getters
    public int getMois() {
        return mois;
    }

    public int getAnnee() {
        return annee;
    }

    // Setters
    public void setMois(int mois) {
        this.mois = mois;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    // Méthode toString redéfinie
    @Override
    public String toString() {
        return "Revue [" + super.toString() +
                ", Parution: " + mois + "/" + annee +
                "]";
    }
}
