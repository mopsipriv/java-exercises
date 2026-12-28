package viikko1;
import java.util.Scanner;

public class Tehtava1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String myName = sc.nextLine();
        System.out.println("Hello " + myName + ", welcome to Java programming!");
        sc.close();
    }
}