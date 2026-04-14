// 7 //
import java.util.Scanner;
public class DividirMostrar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("colocar o primeiro numero");
        int num1 = sc.nextInt();
        System.out.println("e o segundo numero");
        int num2 = sc.nextInt();
        int dividir = num1 / num2;
        int resto = num1 % num2;
        System.out.printf("o resultado e %f e o resto %f", dividir, resto);
        sc.close();
    }
}
