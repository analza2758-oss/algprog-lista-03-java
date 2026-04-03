import java.util.Scanner;

public class EquacaoSegundGrau {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Digite o valor de a: ");
        int ValorA = sc.nextInt();
        System.out.print("Digite o valor de b: ");
        int ValorB = sc.nextInt();
        System.out.print("Digite o valor de c: ");
        int ValorC = sc.nextInt();

        if (ValorA == 0 && ValorB == 0 && ValorC != 0) {
            System.out.print("Coeficientes informados incorretamente.");
        } else if (ValorA == 0 && ValorB != 0) {
            double x = -ValorC / ValorB;
            System.out.println("Essa é uma equação de primeiro grau.");
            System.out.println("Raiz: " + x);
        } else {
            double delta = (ValorB * ValorB) - (4*ValorA*ValorC);
        if (delta < 0) {
            System.out.println("Esta equação não possui raízes reais.");
        } if (delta == 0) {
            System.out.println("Está equação possui duas raízes iguais.");
        } if (delta > 0) {
            System.out.println("Esta equação possui duas raízes reais diferentes.");
        }
        }
        sc.close();
    }
}
