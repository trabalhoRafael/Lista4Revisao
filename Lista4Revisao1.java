package Lista4;
import java.util.Scanner;

public class Lista4Revisao1 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n1, n2, n3;

        System.out.println("--- Verificador de Maior Número ---");

        System.out.println("Digite o primeiro número: ");
        n1 = leitor.nextInt();

        System.out.println("Digite o segundo número: ");
        n2 = leitor.nextInt();

        System.out.println("Digite o terceiro número: ");
        n3 = leitor.nextInt();

        /* Correção lógica: usando >= para considerar números iguais
        if (n1 >= n2 && n1 >= n3) {
            System.out.println("O maior número é: " + n1);
        } else if (n2 >= n1 && n2 >= n3) {
            System.out.println("O maior número é: " + n2);
        } else {
            System.out.println("O maior número é: " + n3);
        }*/
        String str=(n1 >= n2 && n1 >= n3)?"O maior número é: " + n1:(n2 >= n1 && n2 >= n3)?"O maior número é: " + n2:"O maior número é: " + n3;
        System.out.println(str);
        leitor.close();
    }

}
