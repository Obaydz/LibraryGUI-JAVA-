package model;

import java.util.ArrayList;
import java.util.List;

public class bibleotheque {
    private ouvrage[] lesOuvrages;
    private ouvrage[] OuvragesEmpruntes;
    private int nb = 0;
    private int nbEmpruntes = 0;
    private final int NMAX = 100;

    public bibleotheque() {
        lesOuvrages = new ouvrage[this.NMAX];
        OuvragesEmpruntes = new ouvrage[this.NMAX];
    }

    public void ajouteOuvrage(String titre, String auteur) {
        if (nb < NMAX) {
            lesOuvrages[nb] = new ouvrage(titre, auteur);
            nb++;
        } else {
            System.out.println("Bibliothèque pleine");
        }
    }

    public void afficheTous() {
        if (nb == 0) {
            System.out.println("Aucun ouvrage dans la bibliothèque");
        } else {
            for (int i = 0; i < this.nb; i++) {
                lesOuvrages[i].afficher();
            }
        }
    }

    public void afficheEmpruntes() {
        if (nbEmpruntes == 0) {
            System.out.println("Aucun ouvrage emprunté");
        } else {
            for (int i = 0; i < this.nbEmpruntes; i++) {
                OuvragesEmpruntes[i].afficher();
            }
        }
    }

    public ouvrage get(String code) {
        for (int i = 0; i < this.nb; i++) {
            if (lesOuvrages[i].getCode().equals(code)) {
                return lesOuvrages[i];
            }
        }
        return null;
    }

    public ouvrage[] getOuvrages() {
        return lesOuvrages;
    }

    // Helper for JavaFX table
    public List<ouvrage> getOuvragesList() {
        List<ouvrage> list = new ArrayList<>();
        for (int i = 0; i < nb; i++) {
            list.add(lesOuvrages[i]);
        }
        return list;
    }

    public boolean estEmprunte(ouvrage o) {
        for (int i = 0; i < this.nbEmpruntes; i++) {
            if (OuvragesEmpruntes[i].getCode().equals(o.getCode())) {
                return true;
            }
        }
        return false;
    }

    public void emprunte(String code) {
        ouvrage o = this.get(code);
        if (o == null) {
            System.out.println("Ouvrage inexistant");
        } else if (this.estEmprunte(o)) {
            System.out.println("Ouvrage déjà emprunté");
        } else {
            if (nbEmpruntes < NMAX) {
                OuvragesEmpruntes[nbEmpruntes] = o;
                nbEmpruntes++;
                o.setEmprunte(true);
                System.out.println("Ouvrage emprunté avec succès");
            } else {
                System.out.println("Nombre maximum d'emprunts atteint");
            }
        }
    }
}
