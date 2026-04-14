import java.util.Scanner;
public class Media2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("digite a primeira nota: ");
        double nota1 = scanner.nextDouble();
        System.out.print("agora digite a segunda nota: ");
        double nota2 = scanner.nextDouble();
        System.out.print("por fim, coloque a ultima nota: ");
        double nota3 = scanner.nextDouble();
        double media = (nota1 + nota2 + nota3)/ 3;
        if (media <= 2 ) {
            System.out.println("voce foi reprovado");
        }
        else if (media <= 6 ){
            System.out.println("vai fazer prova");
        

        }
        else if ( 6 > media ){
            System.err.println("aprovado ");
        }
        scanner.close();
    }
}
