package viikko2.task06.sub;

import viikko2.task06.model.Vehicle;

public class SportsCar extends Vehicle{

    public SportsCar(String brand){
        super(brand);
    }

    @Override
    public String toString(){
        return "SportsCar{brand='" + brand + "'}";
    }

    public static void main(String[] args) throws Exception{
        Vehicle[] cars = {
            new SportsCar("Porsche")
        };
        for (Vehicle c : cars) {
            System.out.println(c);
        }
        SportsCar sc = new SportsCar("Ferrari");
        System.out.println(sc.getBrand());
    }

}

// ERROR: sc.mileage = 100;
// Ei toimi, koska mileage on package-private (ei näkyvyysmodifikaattoria),
// joten se näkyy vain samassa paketissa (viikko2.task06.model),
// eikä eri paketissa olevassa aliluokassa (viikko2.task06.sub).