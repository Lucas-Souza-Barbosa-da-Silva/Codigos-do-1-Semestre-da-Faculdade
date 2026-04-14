//Sortear um numero de 1 a 10, e dizer para o usuario 
//advinhar até ele acertar
import java.util.Random;
import java.util.Scanner;
public class Advinha10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int sorteio = random.nextInt(10) + 1;
        System.out.print("advinhe um numero de 1 a 10: ");
        int chute = sc.nextInt();
        while (chute != sorteio) {
            System.out.print("Tente novamente: ");
            chute = sc.nextInt();
        }
    System.out.println("Voce acertou!!!");
    sc.close();
    }
}