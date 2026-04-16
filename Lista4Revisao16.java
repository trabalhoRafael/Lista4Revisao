package Lista4;

import java.util.Scanner;

public class Lista4Revisao16 {
    public static void main(String[] args) {
        // Declarar Inteiro n1
        int n1;
        Scanner leitor = new Scanner(System.in);

        // Escrever "digite um numero : "
        System.out.print("digite um numero : ");
        // Ler n1
        n1 = leitor.nextInt();

        // Se n1%2==0 && n1%3==0 && n1%5==0
        if (n1 % 2 == 0 && n1 % 3 == 0 && n1 % 5 == 0) {
            System.out.println("valor e divisivel por 2 ,3 e 5 simultaneamente ");
        } else {
            System.out.println("valor não e divisivel por 2 ,3 e 5 simultaneamente ");
        }

        leitor.close();

    }
}
