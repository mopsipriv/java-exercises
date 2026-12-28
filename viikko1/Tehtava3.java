package viikko1;
import java.util.Scanner;

public class Tehtava3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter width:");
        int width = sc.nextInt();
        System.out.println("Enter height:");
        int height = sc.nextInt();
        int area = width * height;
        System.out.println("Area: " + area);
        sc.close();
    }
}