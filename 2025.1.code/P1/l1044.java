//ler dois numero inteiros e verificar se o primeiro é mutiplo do segundo
import java.util.Scanner;
public class l1044{
    public static void main (String[] args){
        Scanner scanner = new Scanner (System.in);
        int numero1 = scanner.nextInt();
        int numero2 = scanner.nextInt();
        if (numero1 % numero2 == 0){
            System.out.println("Sao Multiplos");
        }
        else {
            System.out.println("Nao sao Multiplos");
        } 
        scanner.close();
    }   
}
