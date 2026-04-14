// 1a //
import java.util.Scanner;
public class MediaProvaInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("coloca a primeira nota: ");
        int nota1 = sc.nextInt();
        System.out.print("agora a segunda nota: ");
        int nota2 = sc.nextInt();
        System.out.print("e a terceira nota: ");
        int nota3 = sc.nextInt();
        int media = (nota1 + nota2 + nota3) / 3;
        System.out.println("a media é "+ media);
        sc.close();

    }
}
