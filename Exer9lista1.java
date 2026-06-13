import java.util.Scanner;

public class Exer9lista1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("As notas de um aluno são: 2, 3 e 5");

        double n1 = 2;
        double n2 = 3;
        double n3 = 5;
        double mediaFinal = (n1*2)+(n2*3)+(n3*5)/10;

        System.out.println("A média final do aluno será " + mediaFinal);

    }
}
