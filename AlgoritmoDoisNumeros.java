import java.util.Scanner;

public class AlgoritmoDoisNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Digite o priemiro número: ");
        int primeiro = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int segundo = sc.nextInt();
        System.out.print("Escolha um símbolo de operação (+ , - , * , / , ^)");
        String opcao =sc.next();
        opcao = opcao.trim();
        
        if (opcao.equalsIgnoreCase("+")) {
            int soma = primeiro + segundo;
            System.out.println("A soma dos números é: " + soma);
       
        } else if (opcao.equalsIgnoreCase("-")){
            if (primeiro > segundo) {
                int subtracao = primeiro - segundo;
                System.out.println("A subtração dos números é: " + subtracao);
            } else if (segundo > primeiro) {
                int subtracao = segundo - primeiro;
                System.out.println("A subtração dos números é: " + subtracao);
            }
        } else if (opcao.equals("*")) {
            int multiplicacao = primeiro * segundo;
            System.out.println("A multiplicação dos números é: " + multiplicacao);

        } else if (opcao.equalsIgnoreCase("/")) {
            if (primeiro > segundo) {
                double divisao = primeiro / segundo;
                System.out.println("A divisão dos números é: " + divisao);
            } if (segundo > primeiro) {
                double div = segundo / primeiro;
                System.out.println("A divisão dos números é: " + div);
            } else {
                double dividir = primeiro / segundo;
                System.out.println("A divisão dos números é: " + dividir);
            }

            } else if (opcao.equalsIgnoreCase("^")) {
                double elevado = Math.pow(primeiro, segundo);
                System.out.println("A potência dos números é: " + elevado);
            } 
            
            else {
                System.out.print("ERRO. \nSímbolo informado é inválido.");
            }
            sc.close();
    }
}
