import java.util.Scanner;

public class Exer7lista1{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Quantos carros o vendedor vendeu? ");
        int carros = input.nextInt();

        System.out.println("Informe o valor das vendas efetuadas pelo vendedor: ");
        double vendas = input.nextDouble();

        System.out.println("Informe o salário mensal do vendedor: ");
        double salario = input.nextDouble();

        System.out.println("Informe qual valor o vendedor recebe por carro vendido: ");
        double comissao = input.nextDouble();

        double percentual = 0.05;
        double comissaoCarros = carros * comissao;
        double comissaoVendas = vendas * percentual;
        double salarioFinal = salario + comissaoCarros + comissaoVendas;

        System.out.println("O salário do vendedor será R$ " + salarioFinal);










    }
}
