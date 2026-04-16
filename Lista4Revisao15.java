package Lista4;
import java.util.Scanner;
public class Lista4Revisao15 {
    public static void main(String[] args) {

            // Declarar Inteiro dia, mes
            int dia, mes;
            Scanner leitor = new Scanner(System.in);

            // Escrever "digite o dia do ano: "
            System.out.print("digite o dia do ano: ");
            // Ler dia
            dia = leitor.nextInt();

            // Escrever "digite o mes do ano: "
            System.out.print("digite o mes do ano: ");
            // Ler mes
            mes = leitor.nextInt();

            // Se (mes==3 && dia >=21 && dia<=31)||(mes==4 && dia <=19)
            if ((mes == 3 && dia >= 21 && dia <= 31) || (mes == 4 && dia <= 19)) {
                System.out.println("Signo: Áries");
            } else {
                System.out.println("Não é de Áries");
            }

            leitor.close();
        }

}
