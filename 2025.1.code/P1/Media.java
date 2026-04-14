// ler duas notas, calcular a media e, se media menor que 6,
// exibir reprovado, se não exibir aprovado
import java.util.Scanner;

public class Media {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // entradas dos dados
        System.out.print("digite a primeira nota: ");
        double nota1 = scanner.nextDouble();
        System.out.print("digite o segundo nota: ");
        double nota2 = scanner.nextDouble();
        //processamento
        double media = (nota1 + nota2) / 2;
        System.out.println("media = " + media);
        //decisao
        if(media >= 6) {
            System.out.println("parabens, voce esta aprovado");
        }
        else{
            System.out.println("Ops, nao foi dessa vez");
        }
        scanner.close();
    }
}