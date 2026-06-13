import java.util.Scanner;

public class Exer8lista1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Quantos graus Fahrenheit está nesta noite? ");
        double F = input.nextDouble();

        double C = (5.0/9.0)*(F-32);

        System.out.println("Agora, em Celsius, está " + (C) + " graus Celsius");

    }
}
