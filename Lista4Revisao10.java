package Lista4;

import java.util.Scanner;

public class Lista4Revisao10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int inicio, fim, resultado;

        System.out.print("Digite a hora de início do jogo: ");
        inicio = input.nextInt();

        System.out.print("Digite a hora final do jogo: ");
        fim = input.nextInt();

        if (fim < inicio) {
            // Cálculo para jogos que atravessam a meia-noite
            resultado = (24 - inicio) + fim;
        } else if (inicio == fim) {
            // Caso comum em exercícios: se as horas são iguais, durou 24h
            resultado = 24;
        } else {
            resultado = fim - inicio;
        }

        System.out.println("O jogo durou " + resultado + " horas");

        input.close();
    }
}

