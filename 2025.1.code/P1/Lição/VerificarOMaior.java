import java.util.Scanner;
public class VerificarOMaior {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("coloque o primeiro numero");
        Double num1 = sc.nextDouble();
        System.out.println("coloque o segundo numero");
        Double num2 = sc.nextDouble();
        System.out.println("coloque o terceiro numero");
        Double num3 = sc.nextDouble();
        if(num1 > (num2 + num3)) {
            System.out.println("o primeiro numero e maior");
        }
        else{
            System.out.println("a soma dos dois numeros e maior");
        }
    sc.close();
    }
}
