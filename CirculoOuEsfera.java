import java.util.Scanner;

public class CirculoOuEsfera {
    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);
        
        System.out.print("Informe qual operação deseja fazer: \n1- Perímetro do círculo. \n2- Área do círculo \n3- Volume da esfera. \n");
        String escolhaOperacao = sc.nextLine();
        System.out.print("Informe o valor do raio: ");
        Double r = sc.nextDouble();

        if (escolhaOperacao.equalsIgnoreCase("1")) {
            double perimetro = 2 * r * 3.141592;
            System.out.println("O perímetro do círculo: " + perimetro);
        } if (escolhaOperacao.equalsIgnoreCase ("2")) {
            double area = 3.141592 * (r * r);
            System.out.print("A área do círculo: " + area);
        }  if (escolhaOperacao.equalsIgnoreCase("3")) {
            double volume = 4 / 3 * 3.141592 * (r*r*r);
            System.out.print("O volume da esfera: " + volume);
        }
        sc.close();
}

}
