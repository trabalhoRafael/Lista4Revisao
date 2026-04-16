package Lista4;

import java.util.Scanner;
public class Lista4Revisao13 {
    public static void main(String[] args) {
        // Declarar Inteiro num, p1, p2, soma, resultado
        int num, p1, p2, soma, resultado;
        Scanner leitor = new Scanner(System.in);

        // Escrever "digite um numero de 4 digitos :"
        System.out.print("digite um numero de 4 digitos : ");
        // Ler num
        num = leitor.nextInt();

        // Se num>=999 && num <=9999 (ajustado para 1000 para garantir 4 dígitos)
        if (num >= 1000 && num <= 9999) {
            // Atribuir p1 <- num/100 (pega os dois primeiros dígitos)
            p1 = num / 100;
            // Atribuir p2 <- num%100 (pega os dois últimos dígitos)
            p2 = num % 100;
            // Atribuir soma <- p1+p2
            soma = p1 + p2;
            // Atribuir resultado <- soma^2
            resultado = (int) Math.pow(soma, 2);

            // Se resultado==num
            if (resultado == num) {
                System.out.println("Este numero é um numero magico");
            } else {
                System.out.println("Este numero não é um numero magico");
            }
        } else {
            System.out.println("valor nao atende os requisitos ");
        }

        leitor.close();
    }
}
