import java.util.Scanner;

public class Exer4listadereforço {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Informe o total de mulheres: ");
        double mulher = input.nextDouble();

        System.out.println("Informe o total de homens: ");
        double homem = input.nextDouble();

        double pessoas=mulher+homem;
        double perHomem=(homem*100)/pessoas;
        double perMulher=(mulher*100)/pessoas;
        System.out.println("Percentual de mulheres é de " + perMulher + " %");
        System.out.println("Percentual de homens é de " + perHomem + " %");
    }
}
