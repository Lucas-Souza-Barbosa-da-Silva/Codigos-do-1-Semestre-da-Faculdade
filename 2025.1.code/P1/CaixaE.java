import java.util.Scanner;
public class CaixaE {
    public static void main (String[] args){ 
        //declaração da variáveis
        Scanner scanner = new Scanner(System.in);
        int saque, notas50, notas20, notas10, resto;
        
        //entrada de dados 
        System.out.println("digite o valor do saque: ");
        saque = scanner.nextInt();
        scanner.close();
        
        //processamento
        notas50 = saque / 50;
        resto = saque % 50;

        notas20 = resto / 20;
        resto = resto / 20;

        notas10 = resto / 10;

        System.out.println("Você recebera: ");
        System.out.println(notas50 + "notas de 50");
        System.out.println(notas20 + "notas de 20");
        System.out.println(notas10 + "notas de 10");
    }

}
