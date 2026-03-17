package org.final_projet.controleur;

import java.util.ArrayList;
import java.util.List;
import org.final_projet.dao.EmployeDAO;
import org.final_projet.entites.Employe;
import java.util.Scanner;
import org.final_projet.view.EmployeView;

public class Controleur {

    public static boolean moC(String mo) {
        for (int i = 0; i < mo.length(); i++) {
            char c = mo.charAt(i);
            if (c >= '0' && c <= '9') {
                return true;
            }
        }
        return false;
    }

    public static int choix() {
        while (true) {
            try {
                System.out.println("Entrez 1 pour recherche par id!\n Entrez 2 pour recherche par nom!");
                int choix = verifInt();
                return choix;
            } catch (Exception e) {
                System.out.println("Veillez rentrer un chifie selon le menu!");
                max.nextLine();
            }
        }
    }

    static Scanner max = new Scanner(System.in);

    public static int verifInt() {
        while (true) {
            try {
                int choix = max.nextInt();
                max.nextLine();
                return choix;
            } catch (Exception e) {
                System.out.println("Veillez rentrer un chifie selon le menu!");
                max.nextLine();
            }
        }
    }

    public static void Menue() {
        boolean v = false;
        System.out.println("======BIENVENUE A OLYMAX======");
        while (v == false) {
            System.out.println("======MENUE====== ");
            System.out.println("1) Ajout d'employe.");
            System.out.println("2) Liste  des employeS.");
            System.out.println("3) Recherche d'employe.");
            System.out.println("4) Modification d'employe.");
            System.out.println("5) Suppresion d'employe.");
            System.out.println("0) Quitter!");
            int choix = verifInt();
            switch (choix) {
                case 1 ->
                    EmployeView.AjouterEmp();
                case 2 ->
                    EmployeView.AfficherAllEmp();
                case 3 ->
                    EmployeView.AfficherUn();
                case 4 ->
                    EmployeView.ModiffieEmp();
                case 5 ->
                    EmployeView.SupprimeEmp();
                case 6 -> {
                    v = true;
                    System.out.println("Aurevoir!");
                }
            }
        }
    }

    public static void AjouterEmployer(String nom, String prenom, String poste, double salaire) {
        Employe e = new Employe(nom, prenom, poste, salaire);
        EmployeDAO.Ajoute(e);
    }

    public static Employe AfficherId(int id) {
        return EmployeDAO.AfficheId(id);
    }

    public static Employe AfficherNom(String nom) {
        return EmployeDAO.AfficheNom(nom);
    }

    public static List<Employe> AfficheEmploye() {
        return EmployeDAO.AfficheAll();
    }

    public static void ModiffieEmploye(Employe e) {
        EmployeDAO.Modifie(e);
    }

    public static void SupprimeEmploye(int id) {
        EmployeDAO.Suprime(id);
    }

}
