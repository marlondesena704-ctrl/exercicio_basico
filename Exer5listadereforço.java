import java.util.Scanner;

public class Exer5listadereforço {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("No Wallmart, o valor de uma televisão de 50 polegadas é de U$D");
        double televisao = input.nextDouble();


        System.out.println("Devido à crescente escassez de chips e placas, a televisão sofreu um aumento de " + "%");
        double perAumento = input.nextDouble(); // dividir por 100 = 30%. Se não, 0.3

        double aumento = (televisao*perAumento/100); // ou valorFinal= televisao*(1+perAumento/100) - forma mais direta.
        double valorFinal = televisao+aumento;
        System.out.println("O valor final da televisão passará a ser " + valorFinal + " U$D" + " e entrará em vigor na próxima semana.");

    }
}
