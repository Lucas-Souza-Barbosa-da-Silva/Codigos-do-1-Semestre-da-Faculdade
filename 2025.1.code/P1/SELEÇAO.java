import java.util.Scanner;
public class SELEÇAO {

    public static void main(String[] args) {
        int a, b, c, d;
        Scanner scanner = new Scanner(System.in);
        System.out.println("digite os valores a, b, c, d:");
        a = scanner.nextInt();
        b = scanner.nextInt();
        c = scanner.nextInt();
        d = scanner.nextInt();
        if (b > c && d > a && c + d > a + b && c > 0 && d > 0 && a % 2 == 0){ 
            System.out.println ("Valores aceitos");

    }
    else {
        System.out.println ("Valores nao aceitos");
    }
    scanner.close();
    }
}