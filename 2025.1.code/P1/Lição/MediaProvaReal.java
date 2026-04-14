// 1b //
import java.util.Scanner;
public class MediaProvaReal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("coloca a primeira nota: ");
        Double nota1 = sc.nextDouble();
        System.out.print("agora a segunda nota: ");
        Double nota2 = sc.nextDouble();
        System.out.print("e a terceira nota: ");
        Double nota3 = sc.nextDouble();
        Double media = (nota1 + nota2 + nota3) / 3;
        System.out.println("a media é "+ media);
        sc.close();

    }
}
