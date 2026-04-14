import java.util.Scanner;

public class ParImpar {
    public static void main(String[] args) {
        System.out.println("##### O numero é par ou impar #####");
        Scanner scanner = new Scanner(System.in);
        System.out.println("o primeiro numero: ");
        int num1 = scanner.nextInt();

        if (num1 % 2 == 0) {
            System.out.println("o numero é par");
        } else {
            System.out.println("o numero é impar");
        }
        scanner.close();
    }
}
