package viikko1;
import java.util.Scanner;

public class Tehtava5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter temperature:");
        int temperature = sc.nextInt();
        if(temperature < 0){
            System.out.println("Pue talvitakki.");
        }
        else if(temperature >= 0 && temperature <= 20){
            System.out.println("Kevyt takki riittää.");
        }
        else{
            System.out.println("T-paitakeli!");
        }
        sc.close();
    }
}