// 5 //
import java.util.Scanner;
public class Latao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("quandos kilos voce quer fazer de latao?");
        double quantidade = sc.nextDouble();
        double cobre = quantidade * 0.70;
        double zinco = quantidade * 0.30;
        System.out.printf("voce precisar de %f de cobre e %f zinco\n", cobre, zinco);
        sc.close();
    }
}
