package Lista4;
/*Classificação de IMC: Leia peso e altura, calcule o IMC e informe se está
abaixo do peso, no peso ideal ou acima*/


import java.util.Scanner;
public class Lista4Revisao8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double peso, altura, resultado;

        System.out.print("Digite seu peso: ");
        peso = input.nextDouble();

        System.out.print("Digite sua altura: ");
        altura = input.nextDouble();

        resultado = peso / (altura * altura);

        if (resultado <= 18.5) {
            System.out.println("Usuário abaixo do peso");
        } else if (resultado <= 24.99) {
            System.out.println("Usuário Eutrófico (Normal)");
        } else if (resultado <= 29.9) {
            System.out.println("Usuário com excesso de peso");
        } else if (resultado < 30.1) { // Ajuste para o valor exato de 30
            System.out.println("Usuário obeso");
        } else if (resultado <= 34.9) {
            System.out.println("Usuário obeso classe 1");
        } else if (resultado <= 39.9) {
            System.out.println("Usuário obeso classe 2");
        } else {
            System.out.println("Usuário obeso mórbido");
        }

        input.close();
    }
}




