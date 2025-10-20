package model;

import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;


public class ouvrage {
    private static int compteur = 0;

    private final SimpleStringProperty titre;
    private final SimpleStringProperty auteur;
    private final SimpleStringProperty code;
    private final SimpleBooleanProperty emprunte;

    public ouvrage(String titre, String auteur) {
        this.titre = new SimpleStringProperty(titre);
        this.auteur = new SimpleStringProperty(auteur);
        this.code = new SimpleStringProperty(genererCode(auteur));
        this.emprunte = new SimpleBooleanProperty(false);
    }

    private String genererCode(String auteur) {
        compteur++;
        String suffix;
        if (auteur == null || auteur.isEmpty()) {
            suffix = "?";
        } else if (auteur.length() < 3) {
            suffix = auteur;
        } else {
            suffix = auteur.substring(0, 3);
        }
        return compteur + suffix;
    }

    public String getTitre() { return titre.get(); }
    public String getAuteur() { return auteur.get(); }
    public String getCode() { return code.get(); }
    public boolean isEmprunte() { return emprunte.get(); }

    public void setEmprunte(boolean e) { emprunte.set(e); }

    // For TableView binding
    public SimpleBooleanProperty emprunteProperty() { return emprunte; }
    public SimpleStringProperty titreProperty() { return titre; }
    public SimpleStringProperty auteurProperty() { return auteur; }
    public SimpleStringProperty codeProperty() { return code; }

    public void afficher() {
        System.out.println("Titre : " + getTitre());
        System.out.println("Auteur : " + getAuteur());
        System.out.println("Code : " + getCode());
        System.out.println("Emprunté : " + (isEmprunte() ? "Oui" : "Non"));
        System.out.println("--------------------");
    }
}
