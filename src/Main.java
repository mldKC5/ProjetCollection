import metier.Employe;

import java.util.ArrayList;
import java.util.List;
import metier.Service;

public class Main {
    public static void main(String[] args) {
        List<Employe> lesEmployes = chargerListe();

        //1.1.2
        //for (Employe e : lesEmployes) {
          //  System.out.println(e.getNom() + " " + e.getPrenom()+ " " + e.getService().getLibelle());
        //}

        //1.1.4
        //System.out.println("Parcours de la liste des employés"+ "\n");
        //parcourirListe(lesEmployes);
        //System.out.println();

        //1.1.5
        //System.out.println("");
        //chercherEmployeWhile();



    }

    private static void chercherEmployeWhile(String nom, List<Employe> lesEmployes) {
        boolean sortie = false;
        int nbEmploye = lesEmployes.size();
        int cpt = 0;
        while ((cpt < nbEmploye) && (!sortie)) {
            if (lesEmployes.get(cpt).getNom().equals(nom)) {
                sortie = true;
            } else {
                cpt++;
            }
        }
        if (sortie) {
            Employe unEmploye = lesEmployes.get(cpt);
            System.out.println(unEmploye.getPrenom() + " " + unEmploye.getNom() + ", Service : " + unEmploye.getService().getLibelle());
        } else {
            System.out.println("L'employé : " + nom + " n'existe pas !");
        }
    }

    private static void parcourirListe(List<Employe> lesEmployes){
        for (Employe unEmploye: lesEmployes){
            System.out.println(unEmploye.getPrenom()+ " "+
                    unEmploye.getNom()+ ", Service :  "+
                    unEmploye.getService().getLibelle());
        }
    }


    private static List<Employe> chargerListe() {
        List<Employe> mesEmployes = new ArrayList<>();

        Service comptabilite = new Service("Comptabilité");
        Service commercial = new Service("Commercial");

        Employe unEmploye = new Employe("Paul", "Auchon", comptabilite );
        mesEmployes.add(unEmploye);

        Employe unEmploye2 = new Employe("Ali", "Gathor", commercial);
        mesEmployes.add(unEmploye2);

        Employe unEmploye3 = new Employe("Annie", "Zhette" , comptabilite);
        mesEmployes.add(unEmploye3);

        Employe unEmploye4 = new Employe("Vincent", "Pourcent", commercial);
        mesEmployes.add(unEmploye4);

        return mesEmployes;
    }
}