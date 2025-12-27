package com.fst.tp2;

public class MammiFere extends Animal {
    private String couleurFourrure;

    public MammiFere(String nom, int age, String couleurFourrure) {
        super(nom, age);
        this.couleurFourrure = couleurFourrure;
    }

    public void allaiter() {
        System.out.println(nom + " allaite ses petits.");
    }

    @Override
    public String toString() {
        return super.toString() +
                " {Mammifere, fourrure=" + couleurFourrure + "}";
    }
}
