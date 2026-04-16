package Lista4;

import java.util.Scanner;

public class Lista4Revisao4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int idade;

        System.out.print("digite sua idade: ");
        idade = leitor.nextInt();

        /* Estrutura de classificação por idade
        if (idade >= 5 && idade < 8) {
            System.out.println("usuario infantil");
        } else if (idade >= 8 && idade < 18) {
            System.out.println("usuario juvenil");
        } else if (idade >= 18) {
            System.out.println("usuario senior");
        } else {
            System.out.println("idade fora das categorias permitidas");
        }

         */
        String str=(idade >= 5 && idade < 8)?"usuario infantil":(idade >= 8 && idade < 18)?"usuario juvenil":
                (idade >= 18)?"usuario senior":"idade fora das categorias permitidas";
        System.out.println(str);



        leitor.close();
    }

}
