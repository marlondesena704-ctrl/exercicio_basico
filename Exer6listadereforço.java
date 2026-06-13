import java.util.Scanner;

public class Exer6listadereforço {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("O preço de custo do Corolla 2026 GLI 2.0 Hybrid Flex é de ");
        double pCusto = input.nextDouble();

        double pFinal = (pCusto)+(pCusto*35/100)+(pCusto*25/100);
        System.out.println("O valor final do Corolla 2026 será R$ " + pFinal);
    }
}
