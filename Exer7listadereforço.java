import java.util.Scanner;

public class Exer7listadereforço {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Informe o total das vendas de um vendedor de eletrônicos ");

        double vendas = input.nextDouble();
        double salarioFinal = 1200+(vendas*10/100);

        System.out.println("O salário final do vendedor, mais comissões, será de " + salarioFinal);

    }
}
