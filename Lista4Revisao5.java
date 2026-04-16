package Lista4;
//*Intervalo Numérico: Verifique se um número está entre 100 e 200. Se não
//estiver, informe se é menor ou maior que o intervalo.*//
import java.util.Scanner;

public class Lista4Revisao5 {
    public static void main(String[] args) {
        Scanner ler= new Scanner(System.in);
        int n1;
        System.out.println("Digite um numero?");
        n1= ler.nextInt();
        if(n1>=100&&n1<=200) {
            System.out.println("este numero esta entre 100 e 200");
        }
        else if (n1<100){
            System.out.println("Este numero é menor.");
        }
        else{
            System.out.println("Este numero é maior.");
        }



    }
}
