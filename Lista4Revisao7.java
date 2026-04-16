package Lista4;
/*Múltiplos Combinados: Verifique se um número é múltiplo de 7 ou
múltiplo de 11.*/

import java.util.Scanner;

public class Lista4Revisao7 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double n1;
        System.out.println("Digite um numero?");
        n1= ler .nextDouble();
        if (n1 %7==0){
            System.out.println("Este numero é multiplo de 7");
        }
        else if (n1 %11==0) {
            System.out.println("Este numero é multiplo de 11");
        }
        else {
            System.out.println("Este numero não é multiplo por 7 e 11");
        }


    }
}
