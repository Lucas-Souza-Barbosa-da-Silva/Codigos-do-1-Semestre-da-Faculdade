import java.util.Scanner;
public class MaisOuMenos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("digite um numero: ");
        double num1 = scanner.nextDouble();
        if (num1 > 0) {
            System.out.println("POSITIVO");
        }
        else if (num1 < 0){
            System.out.println("NEGATIVO");
        }
        else {
            System.out.println("NEUTRO");
        }
            scanner.close();
    }    
}
