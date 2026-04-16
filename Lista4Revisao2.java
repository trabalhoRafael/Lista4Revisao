package Lista4;

import java.util.Scanner;

public class Lista4Revisao2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n1, n2, n3;

        System.out.println("--- Validação de Triângulo ---");

        System.out.print("Lado a: ");
        n1 = leitor.nextInt();

        System.out.print("Lado b: ");
        n2 = leitor.nextInt();

        System.out.print("Lado c: ");
        n3 = leitor.nextInt();

        /* Verifica a condição de existência de um triângulo
        if (n1 + n2 > n3 && n1 + n3 > n2 && n3 + n2 > n1) {
            System.out.println("Os valores " + n1 + " " + n2 + " " + n3 + " formam um triângulo");
        } else {
            System.out.println("Os valores " + n1 + " " + n2 + " " + n3 + " não formam um triângulo");
        }
        */
         String str=(n1 + n2 > n3 && n1 + n3 > n2 && n3 + n2 > n1)?"Os valores " + n1 + " " + n2 + " " + n3 + " formam um triângulo":
                 "Os valores " + n1 + " " + n2 + " " + n3 + " não formam um triângulo";
        System.out.println(str);

        leitor.close();
    }


}
