package com.fst.tp4;

import tp5ex4.Bibliotheque;
import tp5ex4.Document;
import tp5ex4.Livre;
import tp5ex4.Revue;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestBibliotheque {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bibliotheque maBibliotheque = null;
        int capacite;

        // 1. Créer une bibliothèque de n documents (lecture au clavier)
        while (maBibliotheque == null) {
            try {
                System.out.print("Veuillez entrer la capacité maximale de la bibliothèque (n) : ");
                capacite = scanner.nextInt();
                if (capacite > 0) {
                    maBibliotheque = new Bibliotheque(capacite);
                } else {
                    System.out.println("La capacité doit être un nombre positif.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erreur: Veuillez entrer un nombre entier valide.");
                scanner.next(); // Consomme l'entrée invalide
            }
        }

        scanner.nextLine(); // Consomme le saut de ligne

        // 2. Initialiser la bibliothèque avec deux documents
        System.out.println("\n--- Initialisation de la bibliothèque ---");
        Document livre1 = new Livre("Le Petit Prince", 5, "Antoine de Saint-Exupéry");
        Document revue1 = new Revue("Sciences & Avenir", 10, 12, 2025);

        maBibliotheque.ajouter(livre1);
        maBibliotheque.ajouter(revue1);

        // 3. Menu pour choisir les opérations
        int choix;
        do {
            System.out.println("\n===== MENU BIBLIOTHÈQUE =====");
            System.out.println("1. Afficher tous les documents");
            System.out.println("2. Ajouter un nouveau document");
            System.out.println("3. Supprimer un document par N° Enreg.");
            System.out.println("4. Rechercher un document par N° Enreg.");
            System.out.println("5. Afficher la liste des auteurs");
            System.out.println("0. Quitter");
            System.out.print("Entrez votre choix : ");

            try {
                choix = scanner.nextInt();
                scanner.nextLine(); // Consomme le saut de ligne

                switch (choix) {
                    case 1:
                        maBibliotheque.afficherDocuments();
                        break;
                    case 2:
                        ajouterDocument(scanner, maBibliotheque);
                        break;
                    case 3:
                        supprimerDocument(scanner, maBibliotheque);
                        break;
                    case 4:
                        rechercherDocument(scanner, maBibliotheque);
                        break;
                    case 5:
                        maBibliotheque.afficherAuteurs();
                        break;
                    case 0:
                        System.out.println("Merci d'avoir utilisé le système de gestion de bibliothèque. Au revoir !");
                        break;
                    default:
                        System.out.println("Choix invalide. Veuillez réessayer.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erreur: Veuillez entrer un nombre pour le choix.");
                scanner.nextLine(); // Consomme l'entrée invalide
                choix = -1;
            }

        } while (choix != 0);

        scanner.close();
    }

    // --- Méthodes utilitaires du Menu ---

    private static void ajouterDocument(Scanner scanner, Bibliotheque biblio) {
        System.out.println("\n--- Ajouter un Document ---");
        System.out.println("Type de document: 1. Livre | 2. Revue");
        System.out.print("Votre choix : ");

        try {
            int type = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Titre : ");
            String titre = scanner.nextLine();
            System.out.print("Nombre d'exemplaires : ");
            int nbExemplaires = scanner.nextInt();
            scanner.nextLine();

            Document nouveauDoc = null;

            if (type == 1) {
                System.out.print("Auteur du livre : ");
                String auteur = scanner.nextLine();
                nouveauDoc = new Livre(titre, nbExemplaires, auteur);
            } else if (type == 2) {
                System.out.print("Mois de parution (1-12) : ");
                int mois = scanner.nextInt();
                System.out.print("Année de parution : ");
                int annee = scanner.nextInt();
                scanner.nextLine();
                nouveauDoc = new Revue(titre, nbExemplaires, mois, annee);
            } else {
                System.out.println("Type de document invalide.");
                return;
            }

            biblio.ajouter(nouveauDoc);

        } catch (InputMismatchException e) {
            System.out
                    .println("Erreur de saisie: Veuillez entrer un nombre entier valide pour les valeurs numériques.");
            scanner.nextLine();
        }
    }

    private static void supprimerDocument(Scanner scanner, Bibliotheque biblio) {
        System.out.println("\n--- Supprimer un Document ---");
        System.out.print("Entrez le N° Enreg. du document à supprimer : ");
        try {
            int num = scanner.nextInt();
            scanner.nextLine();

            Document docASupprimer = biblio.document(num);
            if (docASupprimer != null) {
                biblio.supprimer(docASupprimer);
            } else {
                System.out.println("Document avec N° Enreg. " + num + " non trouvé.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Erreur de saisie: Veuillez entrer un nombre entier valide pour le N° Enreg.");
            scanner.nextLine();
        }
    }

    private static void rechercherDocument(Scanner scanner, Bibliotheque biblio) {
        System.out.println("\n--- Rechercher un Document ---");
        System.out.print("Entrez le N° Enreg. du document à rechercher : ");
        try {
            int num = scanner.nextInt();
            scanner.nextLine();

            Document docTrouve = biblio.document(num);
            if (docTrouve != null) {
                System.out.println("Document trouvé : " + docTrouve);
            } else {
                System.out.println("Document avec N° Enreg. " + num + " non trouvé.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Erreur de saisie: Veuillez entrer un nombre entier valide pour le N° Enreg.");
            scanner.nextLine();
        }
    }
}
