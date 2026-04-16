package Lista4;

import java.util.Scanner;

public class Lista4Revisao9 {
    public static void main(String[] args) {

    Scanner input = new Scanner(System.in);
    String letra;

    System.out.print("Digite uma letra: ");
    letra =input.nextLine().toLowerCase();

 // Converte para minúsculo para facilitar a busca

    if(letra.equals("a")||letra.equals("e")||letra.equals("i")||letra.equals("o")||letra.equals("u")){
        System.out.println("A letra é uma vogal");
    } else

    {
        System.out.println("A letra é uma consoante");
    }

        input.close();
}
}

