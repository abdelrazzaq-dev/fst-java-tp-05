package com.fst.tp2;

public class Main {
    public static void main(String[] args) {
        Zoo monZoo = new Zoo();

        // Ajout de 6 animaux pour tester l’agrandissement
        monZoo.ajouterAnimal(new MammiFere("Lion", 5, "Dorée"));
        monZoo.ajouterAnimal(new Oiseau("Aigle", 3, 2.3));
        monZoo.ajouterAnimal(new Reptile("Crocodile", 12, "Épaisse"));
        monZoo.ajouterAnimal(new MammiFere("Girafe", 7, "Tachetée"));
        monZoo.ajouterAnimal(new Oiseau("Perroquet", 2, 0.4));
        monZoo.ajouterAnimal(new Reptile("Serpent", 4, "Lisse"));

        monZoo.afficherTous();
        System.out.println();

        // Actions spécifiques
        Animal a1 = new MammiFere("Éléphant", 10, "Grise");
        monZoo.ajouterAnimal(a1);
        ((MammiFere) a1).allaiter();

        Animal a2 = new Oiseau("Autruche", 6, 1.8);
        monZoo.ajouterAnimal(a2);
        ((Oiseau) a2).voler();
    }
}
