import java.util.Scanner;

public class Exer8listadereforço {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);

        System.out.println("No Brasil, as temperaturas podem chegar a 42 graus Celsius");

        double C = 42;
        double F = (C*9/5)+32;

        System.out.println("Isto é, " + F + "º Fahrenheit");
    }
}
