package Mestre.entities;

public class ImportedProduct extends product {

    private Double customsFee;

    public Double getCustomsFee() {
        return customsFee;
    }

    public void setCustomsFee(Double customsFee) {
        this.customsFee = customsFee;
    }

    public ImportedProduct(String name, Double price, Double customsFee) {
        super(name, price);
        this.customsFee = customsFee;
    }
    public Double totalPrice(){
        return (price+customsFee);
    }
    @Override
    public String priceTag(){
        return (name +" $ "+ totalPrice() + "(CustomsFee: "+"$"+customsFee+ ")");
    }
}
