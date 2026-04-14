//ler dois numero inteiros e verificar se o primeiro é mutiplo do segundo
import java.util.Scanner;
public class Divisor{
    public static void main (String[] args){
        Scanner scanner = new Scanner (System.in);
        System.out.print("digite um inteiro: ");
        int numero1 = scanner.nextInt();
        System.out.print("digite outro inteiro: ");
        int numero2 = scanner.nextInt();
        if (numero1 % numero2 == 0){
            System.out.println(numero1 + " e mutiplo de " + numero2);
        }
        else {
            System.out.println(numero1 + " nao e mutiplo de " + numero2);
        } 
        scanner.close();
    }   
}
