package com.example.group_project_autumn_26;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class ProductManagerDashboardController
{
    @javafx.fxml.FXML
    private TableColumn<ProductManager,Integer> priceTC;
    @javafx.fxml.FXML
    private TextField shoeIDTF;
    @javafx.fxml.FXML
    private TextField priceTF;
    @javafx.fxml.FXML
    private TableColumn<ProductManager,String> shoeNameTC;
    @javafx.fxml.FXML
    private ComboBox<String> genderCB;
    @javafx.fxml.FXML
    private TableColumn<ProductManager,String> genderTC;
    @javafx.fxml.FXML
    private TextField shoeNameTF;
    @javafx.fxml.FXML
    private ComboBox<String> shoeCategoryCB;
    @javafx.fxml.FXML
    private TableColumn<ProductManager,Integer> shoeIdTC;
    @javafx.fxml.FXML
    private TableColumn<ProductManager,String> shoeCategoryTC;
    @javafx.fxml.FXML
    private TableView<ProductManager> shoeCatalogTableView;

    ArrayList<ProductManager> shoeList = new ArrayList<>();
    private final String File_Path = "shoes.bin";

    @javafx.fxml.FXML
    public void initialize() {
        genderCB.getItems().addAll("Men", "Women", "Kids", "Unisex");
        shoeCategoryCB.getItems().addAll("Formal", "Sneakers", "Casual", "Sandals", "Boots");

        shoeIdTC.setCellValueFactory(new PropertyValueFactory<>("shoeId"));
        shoeNameTC.setCellValueFactory(new PropertyValueFactory<>("shoeName"));
        shoeCategoryTC.setCellValueFactory(new PropertyValueFactory<>("shoeCategory"));
        genderTC.setCellValueFactory(new PropertyValueFactory<>("gender"));
        priceTC.setCellValueFactory(new PropertyValueFactory<>("price"));
    }

    @javafx.fxml.FXML
    public void addShoeToCatalogButtonOA(ActionEvent actionEvent) {
        try {
            int id = Integer.parseInt(shoeIDTF.getText().trim());
            String name = shoeNameTF.getText().trim();
            String category = shoeCategoryCB.getValue();
            String gender = genderCB.getValue();
            int price = Integer.parseInt(priceTF.getText().trim());

            if (name.isEmpty() || category == null || gender == null) {
                showAlert("Validation Error", "Please fill in all fields.");
                return;
            }

            for (ProductManager shoe : shoeList) {
                if (shoe.getShoeId() == id) {
                    showAlert("Duplicate ID", "A shoe with this ID already exists.");
                    return;
                }
            }

            ProductManager newShoe = new ProductManager("", "", id, name, category, gender, price);
            shoeList.add(newShoe);



        } catch (Exception e) {
            e.printStackTrace();

        }
        File f = new File("shoes.bin");
        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            shoeList = (ArrayList<ProductManager>) ois.readObject();
            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void logoutButtonOA(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("HelloView.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void deleteSelectedShoeButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void updateSelectedButtonOA(ActionEvent actionEvent) {
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    @javafx.fxml.FXML
    public void showCatalogButtonOA(ActionEvent actionEvent) {

        File f = new File("shoes.bin");

        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);

            shoeList = (ArrayList<ProductManager>) ois.readObject();

            ois.close();

            shoeCatalogTableView.getItems().clear();
            shoeCatalogTableView.getItems().addAll(shoeList);


        } catch (Exception e) {
            e.printStackTrace();

        }
    }



    }
