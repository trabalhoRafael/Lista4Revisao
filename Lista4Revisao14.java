package Lista4;
import java.util.Scanner;
public class Lista4Revisao14 {
    public static void main(String[] args) {
        // Declarar Real salario, imposto
        double salario, imposto;
        Scanner leitor = new Scanner(System.in);

        // Escrever "digite seu salario: "
        System.out.print("digite seu salario: ");
        // Ler salario
        salario = leitor.nextDouble();

        // Se salario<=2000
        if (salario > 1 && salario <= 2000) {
            System.out.println("R$ " + salario + " isento de imposto");
        } else if (salario > 2000 && salario <= 5000) {
            // Senão Se salario >2000 && salario<=5000
            // Atribuir salario <- salario-(salario*10/100)
            salario = salario - (salario * 10 / 100);
            System.out.println("R$ " + salario + " desconto de 10% de imposto");
        } else if (salario > 5000) {
            // Senão (acima de 5000)
            // Atribuir salario <- salario-(salario*20/100)
            salario = salario - (salario * 20 / 100);
            System.out.println("R$ " + salario + " desconto de 20% de imposto");
        }
        else {
            System.out.println("valor invalido");
        }


        leitor.close();
    }
}

