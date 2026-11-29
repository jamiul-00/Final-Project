package com.example.group_project_autumn_26;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class CustomerDashboardController
{
    @javafx.fxml.FXML
    private TableColumn<Customer,Float> priceTC;
    @javafx.fxml.FXML
    private ComboBox<String> genderCB;
    @javafx.fxml.FXML
    private TableColumn<Customer,String> genderTC;
    @javafx.fxml.FXML
    private TextField searchShoesTF;
    @javafx.fxml.FXML
    private TableColumn<Customer,String> categoryTC;
    @javafx.fxml.FXML
    private Label customerDashboardLabel;
    @javafx.fxml.FXML
    private TableColumn<Customer,Integer> idTC;
    @javafx.fxml.FXML
    private TableView<Customer> shoesTableView;
    @javafx.fxml.FXML
    private TextField quantityTF;
    @javafx.fxml.FXML
    private ComboBox<Integer> sizeCB;
    @javafx.fxml.FXML
    private ComboBox<String> categoryCB;
    @javafx.fxml.FXML
    private TableColumn<Customer,String> shoeNameTC;

    ArrayList<Customer> shoeList= new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {


        categoryCB.getItems().addAll("All", "Formal", "Sneakers", "Casual", "Sandals");

        genderCB.getItems().addAll("All", "Men", "Women", "Kids", "Unisex");
        sizeCB.getItems().addAll(6, 7, 8, 9, 10, 11);

        // 2. Connect table columns to getters in Customer.java
        idTC.setCellValueFactory(new PropertyValueFactory<>("id"));
        shoeNameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        genderTC.setCellValueFactory(new PropertyValueFactory<>("gender"));
        priceTC.setCellValueFactory(new PropertyValueFactory<>("price"));



        // 3. Load shoes into the table

    }

    @javafx.fxml.FXML
    public void returnAndReviewButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void logoutButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void myCartButtonOA(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("CustomerCart.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void myOrdersButtonOA(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("CustomerOrders.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void addToCartButtonOA(ActionEvent actionEvent) {
        Customer selected = shoesTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }

        int qty = Integer.parseInt(quantityTF.getText());
        int size = sizeCB.getValue();

        CarEntry entry = new CarEntry(
                selected.getId(),
                selected.getName(),
                selected.getCategory(),
                size,
                qty,
                selected.getPrice() * qty
        );
        //cartList.add(entry);
        try {

            File customerFile = new File("Customer.bin");
            FileOutputStream fis = new FileOutputStream(customerFile);


            ObjectOutputStream oos = new ObjectOutputStream(fis);
            oos.writeObject(entry);
            oos.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void searchFilterButtonOA(ActionEvent actionEvent) {

    }
}