import java.util.Scanner;

public class TresNumeros {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);

        System.out.print("Digite o primeiro número: ");
        Double n1 = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        Double n2 = sc.nextDouble();

        System.out.print("Digite o terceiro número: ");
        Double n3 = sc.nextDouble();

        double maior = n1;
        if (n2 > maior) {
            maior = n2;
        }

        if (n3 > maior) {
            maior = n3;
        }

        double menor = n1;
        if (n2 < menor) {
            menor = n2;
        }

        if (n3 < menor) {
            menor = n3;
        }

        double media = (n1 + n2 + n3) / 3;

        System.out.println("O maior número é: " + maior);
        System.out.println("O menor número é: " + menor);
        System.out.println("A média aritmética é: " + media);

        sc.close();
    }
}
