package Lista4;
import java.util.Scanner;
public class Lista4Revisao11 {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int numero;

            System.out.print("Digite um numero: ");
            numero = input.nextInt();

            // Verificação detalhada de categoria
            if (numero % 2 == 0) {
                if (numero <= 100) {
                    System.out.println(numero + " menor igual a 100");
                    System.out.println(numero + " é par");
                } else {
                    System.out.println(numero + " é par");
                    System.out.println("maior que 100");
                }
            } else {
                if (numero <= 100) {
                    System.out.println(numero + " é impar");
                    System.out.println(numero + " menor igual a 100");
                } else {
                    System.out.println("maior que 100");
                    System.out.println(numero + " é impar");
                }
            }

            // Verificação dos critérios específicos (Par < 100 OU Ímpar > 100)
            if ((numero % 2 == 0 && numero < 100) || (numero % 2 != 0 && numero > 100)) {
                System.out.println("O número atende aos critérios.");
            } else {
                System.out.println("O número NÃO atende aos critérios.");
            }

            input.close();
        }
}
