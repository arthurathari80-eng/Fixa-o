package Mestre.entities;

import java.util.Date;

public class UsedProduct extends product{

    private String manufactureDate;

    public UsedProduct(String name, Double price, String manufactureDate) {
        super(name, price);
        this.manufactureDate = manufactureDate;
    }

    public String getManufactureDate() {
        return manufactureDate;
    }

    public void setManufactureDate(String manufactureDate) {
        this.manufactureDate = manufactureDate;
    }
    @Override
    public String priceTag(){
        return (name +" $ "+ price + "(Manufacture: "+manufactureDate+ ")");
    }
}
