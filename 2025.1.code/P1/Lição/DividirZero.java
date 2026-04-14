// 11 //
import java.util.Scanner;
public class DividirZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("coloque o primeiro numero: ");
        int num1 = sc.nextInt();
        System.out.print("coloque o segundo numero");
        int num2 = sc.nextInt();
        if(num2 > 0 || num2 < 0){
            int resutado = num1 / num2;
            System.out.println("o resultado e: " + resutado);
        }
        else{
            System.out.println("DIVICÃO POR ZERO");
        }
    sc.close();
    }
}
