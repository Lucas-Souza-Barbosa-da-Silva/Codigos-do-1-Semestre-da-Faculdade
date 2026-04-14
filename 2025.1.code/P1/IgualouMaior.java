import java.util.Scanner;
public class IgualouMaior{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("digite o primeiro numero: ");
        double num1 = scanner.nextDouble();
        System.out.print("coloque o segundo numero: ");
        double num2 = scanner.nextDouble();
        if (num1 == num2 ) {
            System.out.print("os numeros são iguais");
        }
        else if (num1 > num2) {
            System.out.println("o numero " + num1 + " e maior do que " + num2);
        }
        else {  
            System.out.println("o numero " + num2 + " e maior do que " + num1);
        }
        scanner.close();
    }
}
    