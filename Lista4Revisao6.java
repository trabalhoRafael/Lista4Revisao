package Lista4;

import java.util.Scanner;
/*Calculadora Simples: Leia dois números e um caractere (+, -, *, /) e exiba o
resultado da operação.*/

public class Lista4Revisao6 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double n1, n2;
        String operador;

        System.out.println("Digite um numero?");
        n1 = ler.nextDouble();
        System.out.println("Digite um outro numero?");
        n2 = ler.nextDouble();
        System.out.println("Qual a operação voce quer fazer? (+, -, *, /)");
        operador = ler.next();
        if (operador.equals("+")) {
            double resultado = n1 + n2;
            System.out.println(resultado);
        }
        else if (operador.equals("-")) {
            double resultado = n1 - n2;
            System.out.println(resultado);

        }
        else if (operador.equals("*")){
            double resultado = n1 * n2;
            System.out.println(resultado);
        } else if (operador.equals("/")){
            double resultado = n1 / n2;
            System.out.println(resultado);
        }
        else {
            System.out.println("O operador é invalido");
        }

    }
}
