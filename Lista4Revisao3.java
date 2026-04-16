package Lista4;

import java.util.Scanner;

public class Lista4Revisao3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int n1, n2, n3;

        System.out.println("validação de triângulo");

        System.out.print("lado a: ");
        n1 = leitor.nextInt();

        System.out.print("lado b: ");
        n2 = leitor.nextInt();

        System.out.print("lado c: ");
        n3 = leitor.nextInt();

        /* Verifica se os lados formam um triângulo
        if (n1 + n2 > n3 && n1 + n3 > n2 && n3 + n2 > n1) {
            System.out.println("os valores " + n1 + " " + n2 + " " + n3 + " formam um triangulo");

            // Classificação do triângulo
            if (n1 == n2 && n1 == n3) {
                System.out.println("se trata de um triangulo equilatero");
            } else if ((n1 == n2 && n1 != n3) || (n1 == n3 && n1 != n2) || (n2 == n3 && n3 != n1)) {
                System.out.println("se trata de um triangulo isoceles");
            } else {
                System.out.println("se trata de um triangulo escaleno");
            }
        }
        else {
            System.out.println("os valores " + n1 + " " + n2 + " " + n3 + " não formam um triangulo");
        }*/
        String str=(n1 + n2 > n3 && n1 + n3 > n2 && n3 + n2 > n1)?"os valores " + n1 + " " + n2 + " " + n3 + " formam um triangulo":
        (n1 == n2 && n1 == n3)?"se trata de um triangulo equilatero":((n1 == n2 && n1 != n3) || (n1 == n3 && n1 != n2) ||
                (n2 == n3 && n3 != n1))?"se trata de um triangulo isoceles":"se trata de um triangulo escaleno";
        System.out.println(str);



        leitor.close();

    }
}
