import java.util.Scanner;

public class MediaInforma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("coloca a primeira nota: ");
        Double nota1 = sc.nextDouble();
        System.out.print("agora a segunda nota: ");
        Double nota2 = sc.nextDouble();
        System.out.print("e a terceira nota: ");
        Double nota3 = sc.nextDouble();
        Double media = (nota1 + nota2 + nota3) / 3;
        if ( media >= 7) {
            System.out.println("Aprovado");
        }
        else if (3 <= media && media < 7){
            System.out.println("Recuperacao");
        }
        else {
            System.out.println("Reprovado");
        }
        sc.close();
    }
}
