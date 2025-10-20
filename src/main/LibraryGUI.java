package main;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.beans.binding.Bindings;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.*;
import javafx.collections.*;
import model.bibleotheque;
import model.ouvrage;

public class LibraryGUI extends Application {

    private bibleotheque biblio = new bibleotheque();
    private TableView<ouvrage> table = new TableView<>();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("📚 Bibliothèque - Obayd Edition");

        TextField titreField = new TextField();
        titreField.setPromptText("Titre");

        TextField auteurField = new TextField();
        auteurField.setPromptText("Auteur");

        Button addButton = new Button("Ajouter");
        Button emprunterButton = new Button("Emprunter");
        Button refreshButton = new Button("Actualiser");

        TableColumn<ouvrage, String> codeCol = new TableColumn<>("Code");
        codeCol.setCellValueFactory(c -> c.getValue().codeProperty());

        TableColumn<ouvrage, String> titreCol = new TableColumn<>("Titre");
        titreCol.setCellValueFactory(c -> c.getValue().titreProperty());

        TableColumn<ouvrage, String> auteurCol = new TableColumn<>("Auteur");
        auteurCol.setCellValueFactory(c -> c.getValue().auteurProperty());

        TableColumn<ouvrage, String> emprunteCol = new TableColumn<>("Emprunté");
        emprunteCol.setCellValueFactory(c -> 
            Bindings.createStringBinding(
                () -> c.getValue().isEmprunte() ? "Oui" : "Non",
                c.getValue().emprunteProperty()
            )
        );



        table.getColumns().addAll(codeCol, titreCol, auteurCol, emprunteCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        HBox inputBox = new HBox(10, titreField, auteurField, addButton);
        inputBox.setAlignment(Pos.CENTER);
        inputBox.setPadding(new Insets(10));

        HBox actionsBox = new HBox(10, emprunterButton, refreshButton);
        actionsBox.setAlignment(Pos.CENTER);
        actionsBox.setPadding(new Insets(10));

        VBox root = new VBox(10, inputBox, table, actionsBox);
        root.setPadding(new Insets(15));

        addButton.setOnAction(e -> {
            String titre = titreField.getText();
            String auteur = auteurField.getText();
            if (!titre.isEmpty() && !auteur.isEmpty()) {
                biblio.ajouteOuvrage(titre, auteur);
                titreField.clear();
                auteurField.clear();
                rafraichirTable();
            } else {
                showAlert("Erreur", "Veuillez remplir tous les champs !");
            }
        });

        emprunterButton.setOnAction(e -> {
            ouvrage selection = table.getSelectionModel().getSelectedItem();
            if (selection != null) {
                biblio.emprunte(selection.getCode());
                rafraichirTable();
            } else {
                showAlert("Attention", "Veuillez sélectionner un ouvrage !");
            }
        });

        refreshButton.setOnAction(e -> rafraichirTable());

        rafraichirTable();

        Scene scene = new Scene(root, 750, 450);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void rafraichirTable() {
        ObservableList<ouvrage> data = FXCollections.observableArrayList(biblio.getOuvragesList());
        table.setItems(data);
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
