package controlleur;

import implementation.GestionEmployeDB;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import models.*;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class Controller implements Initializable {

    @FXML private TextField txtName;
    @FXML private TextField txtAge;
    @FXML private TextField txtDate;
    @FXML private TextField txtValue;
    @FXML private ComboBox<String> comboTypeEmploye;
    @FXML private CheckBox checkRisque;

    @FXML private TableView<Employe> table;
    @FXML private TableColumn<Employe, Integer> colId;
    @FXML private TableColumn<Employe, String> colName;
    @FXML private TableColumn<Employe, String> colDate;
    @FXML private TableColumn<Employe, Double> colSalary;
    @FXML private TableColumn<Employe, String> colType;

    private final ObservableList<Employe> employeeList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialisation de la ComboBox
        comboTypeEmploye.getItems().addAll(
                "VENDEUR",
                "REPRESENTANT",
                "PRODUCTEUR",
                "MANUTENTIONNAIRE"
        );

        // Configuration des colonnes du TableView
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateEntree"));
        colSalary.setCellValueFactory(param ->
                new SimpleDoubleProperty(param.getValue().calculerSalaire()).asObject()
        );

        // Colonne Type
        colType.setCellValueFactory(param ->
                new SimpleStringProperty(param.getValue().getClass().getSimpleName())
        );

        table.setItems(employeeList);

        // Charger les employés au démarrage
        chargerEmployes();
    }

    @FXML
    private void ajouterAction(ActionEvent event) {
        try {
            if (!validerFormulaire()) {
                return;
            }

            String nom = txtName.getText().trim();
            int age = Integer.parseInt(txtAge.getText().trim());
            String date = txtDate.getText().trim();
            String type = comboTypeEmploye.getValue();
            double valeur = Double.parseDouble(txtValue.getText().trim());
            boolean risque = checkRisque.isSelected();

            // Créer un employé temporaire pour le salaire
            Employe empTemporaire = creerEmployeSelonType(0, nom, age, date, valeur, type, risque);

            // Utiliser GestionEmployeDB pour l'ajout
            GestionEmployeDB.addEmployee(empTemporaire, type, valeur, risque);

            showAlert(Alert.AlertType.INFORMATION, "Employé ajouté avec succès !");
            clearFields();
            chargerEmployes(); // Recharger la liste

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur de format : Vérifiez l'âge et la valeur");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erreur : " + e.getMessage());
        }
    }

    private boolean validerFormulaire() {
        if (txtName.getText().trim().isEmpty() ||
                txtAge.getText().trim().isEmpty() ||
                txtDate.getText().trim().isEmpty() ||
                txtValue.getText().trim().isEmpty() ||
                comboTypeEmploye.getValue() == null) {

            showAlert(Alert.AlertType.WARNING, "Veuillez remplir tous les champs !");
            return false;
        }

        try {
            int age = Integer.parseInt(txtAge.getText().trim());
            if (age < 18 || age > 70) {
                showAlert(Alert.AlertType.WARNING, "L'âge doit être entre 18 et 70 ans");
                return false;
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Âge invalide");
            return false;
        }

        try {
            double valeur = Double.parseDouble(txtValue.getText().trim());
            if (valeur < 0) {
                showAlert(Alert.AlertType.WARNING, "La valeur ne peut pas être négative");
                return false;
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Valeur invalide");
            return false;
        }

        return true;
    }

    private Employe creerEmployeSelonType(int id, String nom, int age, String date, double valeur, String type, boolean risque) {
        int valeurInt = (int) valeur;

        switch (type.toUpperCase()) {
            case "VENDEUR":
                return new Vendeur(id, nom, age, date, valeur);
            case "REPRESENTANT":
                return new Representant(id, nom, age, date, valeur);
            case "PRODUCTEUR":
                if (risque) {
                    return new ProdARisque(id, nom, age, date, valeurInt);
                } else {
                    return new Producteur(id, nom, age, date, valeurInt);
                }
            case "MANUTENTIONNAIRE":
                if (risque) {
                    return new ManutARisque(id, nom, age, date, valeurInt);
                } else {
                    return new Manutentionnaire(id, nom, age, date, valeurInt);
                }
            default:
                return null;
        }
    }

    private void chargerEmployes() {
        // Utiliser GestionEmployeDB pour récupérer les employés
        List<Employe> liste = GestionEmployeDB.getAllEmployees();
        employeeList.setAll(liste);
    }

    @FXML
    private void afficherAction(ActionEvent event) {
        chargerEmployes();
    }

    @FXML
    private void supprimerAction(ActionEvent event) {
        Employe selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Veuillez sélectionner un employé à supprimer");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION,
                "Voulez-vous vraiment supprimer l'employé : " + selected.getNom() + " ?");
        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                GestionEmployeDB.deleteEmployee(selected.getId());
                showAlert(Alert.AlertType.INFORMATION, "Employé supprimé avec succès");
                chargerEmployes();
            }
        });
    }

    @FXML
    private void modifierAction(ActionEvent event) {
        Employe selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Veuillez sélectionner un employé à modifier");
            return;
        }

        // Remplir les champs avec les données sélectionnées
        txtName.setText(selected.getNom());
        txtAge.setText(String.valueOf(selected.getAge()));
        txtDate.setText(selected.getDateEntree());

        if (selected instanceof Vendeur) {
            Vendeur vendeur = (Vendeur) selected;
            txtValue.setText(String.valueOf(vendeur.getChiffreAffaire()));
            comboTypeEmploye.setValue("VENDEUR");
            checkRisque.setSelected(false);
        }
        else if (selected instanceof Representant) {
            Representant rep = (Representant) selected;
            txtValue.setText(String.valueOf(rep.getChiffreAffaire()));
            comboTypeEmploye.setValue("REPRESENTANT");
            checkRisque.setSelected(false);
        }
        else if (selected instanceof Producteur) {
            Producteur producteur = (Producteur) selected;
            txtValue.setText(String.valueOf(producteur.getNombreUnites()));
            comboTypeEmploye.setValue("PRODUCTEUR");
            checkRisque.setSelected(selected instanceof ProdARisque);
        }
        else if (selected instanceof Manutentionnaire) {
            Manutentionnaire manut = (Manutentionnaire) selected;
            txtValue.setText(String.valueOf(manut.getHeuresTravaillees()));
            comboTypeEmploye.setValue("MANUTENTIONNAIRE");
            checkRisque.setSelected(selected instanceof ManutARisque);
        }
    }

    @FXML
    private void salaireMoyenAction(ActionEvent event) {
        double moyenne = GestionEmployeDB.getAverageSalary();
        showAlert(Alert.AlertType.INFORMATION,
                String.format("Salaire moyen : %.2f Dhs", moyenne));
    }

    private void clearFields() {
        txtName.clear();
        txtAge.clear();
        txtDate.clear();
        txtValue.clear();
        comboTypeEmploye.setValue(null);
        checkRisque.setSelected(false);
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type, message);
        alert.showAndWait();
    }
}