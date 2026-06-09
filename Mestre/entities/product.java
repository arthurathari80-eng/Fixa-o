package Mestre.entities;

import java.util.ArrayList;

public class product {

    protected String name;
    protected Double price;

    public product(String name, Double price){
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String priceTag(){
        return (name +" $ "+ price);
    }
}
