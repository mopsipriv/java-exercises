package viikko1;
import java.util.Scanner;

public class Tehtava2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        Integer firstNumber = sc.nextInt();
        System.out.println("Enter second number:");
        Integer secondNumber = sc.nextInt();
        int summa = firstNumber + secondNumber;
        System.out.println("Sum: " + summa);
        sc.close();
    }
}