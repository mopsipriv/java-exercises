package viikko2.task06.model;

public class Vehicle {
    protected String brand;
    int mileage;

    public Vehicle(String brand){
        this.brand = brand;
    }

    public String getBrand(){
        return brand;
    }

    @Override
    public String toString(){
        return "Vehicle{brand='" + brand + "', mileage=" + mileage + "}";
    } 
}
