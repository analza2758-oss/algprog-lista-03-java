import java.util.Scanner;

public class MaquinaVenda {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);

        System.out.print("Digite o valor total da compra: R$ ");
        int ValorTotal = sc.nextInt();
        System.out.print("Digite o valor pago: R$  ");
        int ValorPago = sc.nextInt();

        if (ValorPago < ValorTotal) {
            System.out.println("Quantia insuficiente para realização da compra.");
        }

        int troco = ValorPago - ValorTotal;
        System.out.println("Valor do troco: " + troco + " R$");

        int [] Notas = {50,20,10,5,2,1};

        for (int Nota : Notas) {
            int QuantidadeNotas  = troco / Nota;

             if (QuantidadeNotas > 0) {
            System.out.println(QuantidadeNotas + "nota(s) de R$" + Nota);
            troco = troco % Nota;
        }

        }
   sc.close();
}
}
