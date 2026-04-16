package Lista4;
import java.util.Scanner;
public class Lista4Revisao12 {
    public static void main(String[] args) {
        // Declarar Real produto, n, vfinal
        double produto, n, vfinal;
        Scanner leitor = new Scanner(System.in);

        // Escrever "digite o valor do produto: "
        System.out.print("digite o valor do produto: ");
        // Ler produto
        produto = leitor.nextDouble();

        // Escrever "selecione a forma de pagamento: "
        System.out.println("selecione a forma de pagamento: ");
        // Escrever "1-à vista +10% de desconto " & "2-Cartão 5% desc" & "3-2x preço normal"
        System.out.println("1-à vista +10% de desconto  \n 2-Cartão 5% desc \n 3-2x preço normal");

        // Ler n
        n = leitor.nextDouble();

        // Se n==1
        if (n == 1) {
            // Atribuir vfinal <- produto-(produto*10/100)
            vfinal = produto - (produto * 10 / 100);
            // Escrever "valor total a pagar: " & vfinal
            System.out.println("valor total a pagar: " + vfinal);
        }
        else {
            // Senão Se n==2
            if (n == 2) {
                // Atribuir vfinal <- produto-(produto*5/100)
                vfinal = produto - (produto * 5 / 100);
                // Escrever "valor total a pagar: " & vfinal
                System.out.println("valor total a pagar: " + vfinal);
            } else {
                // Senão Se n==3
                if (n == 3) {
                    // Atribuir vfinal <- produto
                    vfinal = produto;
                    // Escrever "valor total a pagar: " & vfinal
                    System.out.println("valor total a pagar: " + vfinal);
                }
                else {
                    // Senão Escrever "opção invalida "
                    System.out.println("opção invalida ");
                }
            }
        }

        leitor.close();
    }
}





