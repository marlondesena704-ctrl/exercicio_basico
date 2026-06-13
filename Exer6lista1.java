import java.util.Scanner;


public class Exer6lista1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o custo de fábrica de um carro: R$ ");
        double custoFabrica = input.nextDouble();

        double distribuidor = 0.28;
        double impostos = 0.45;
        double impoCustofab = impostos * custoFabrica;
        double disCustofab = distribuidor * custoFabrica;
        double custoFinal = custoFabrica + impoCustofab + disCustofab;

        System.out.println("O custo final de um carro novo ao consumidor será de R$ "+ custoFinal );

    }
}

