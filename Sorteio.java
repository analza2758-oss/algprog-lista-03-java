import java.util.Random;
import java.util.Scanner;

public class Sorteio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Informe o primeiro número (APENAS NÚMERO INTEIRO): ");
        int n1 = sc.nextInt();
        System.out.print("Informe o segundo número (APENAS NÚMERO INTEIRO): ");
        int n2 = sc.nextInt();

        int minimo = Math.min(n1, n2);
        int maximo = Math.max(n1, n2);

        int sorteado = rand.nextInt(maximo - minimo + 1) + minimo;

        int maior = n1;
        if (n2 > maior) {
            maior = n2;
        }

        int menor = n1;
        if (n2 < menor) {
            menor = n2;
        }

        System.out.println("NÚMERO SORTEADO: " + sorteado);

        if (sorteado % 2 == 0) {
            System.out.println("Número par.");
        } else {
           System.out.println("Número ímpar.");
        }

        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);

        
        


    }
}
