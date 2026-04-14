// 2 //
import java.util.Scanner;
public class CalFumante{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ha quantos anos voce fuma?");
        double ano = 365 * (sc.nextDouble());
        System.out.println("numero de cigarros que voce fuma por dia");
        double vezes = ano * (sc.nextDouble());
        System.out.print("quanto voce custa o maço de 20 cigarros: ");
        double preco = sc.nextDouble();
        double resultado = vezes * (preco / 20);
        System.out.println("voce ja gastou R$: "+ resultado);
        sc.close();
    }
}

