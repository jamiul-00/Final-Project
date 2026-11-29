package com.example.group_project_autumn_26;

import java.io.Serializable;

public class ProductManager extends User implements Serializable {

    private int shoeId;
    private String shoeName;
    private String shoeCategory;
    private String gender;
    private int price;


    public ProductManager(String id, String password, int shoeId, String shoeName, String shoeCategory, String gender, int price) {
        super(id, password);
        this.shoeId = shoeId;
        this.shoeName = shoeName;
        this.shoeCategory = shoeCategory;
        this.gender = gender;
        this.price = price;
    }

    public int getShoeId() {
        return shoeId;
    }

    public void setShoeId(int shoeId) {
        this.shoeId = shoeId;
    }

    public String getShoeName() {
        return shoeName;
    }

    public void setShoeName(String shoeName) {
        this.shoeName = shoeName;
    }

    public String getShoeCategory() {
        return shoeCategory;
    }

    public void setShoeCategory(String shoeCategory) {
        this.shoeCategory = shoeCategory;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "ProductManager{" +
                "shoeId=" + shoeId +
                ", shoeName='" + shoeName + '\'' +
                ", shoeCategory='" + shoeCategory + '\'' +
                ", gender='" + gender + '\'' +
                ", price=" + price +
                '}';
    }
}
