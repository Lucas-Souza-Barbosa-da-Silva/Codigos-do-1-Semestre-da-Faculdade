import java.util.Scanner;
public class Multa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a velocidade maxima da avenida: ");
        double veloMaxima = sc.nextDouble();
        System.out.print("qual e a velocidade do motorista: ");
        double veloMotorista = sc.nextDouble();
        double veloAlem =veloMotorista - veloMaxima;
        if (veloAlem <= 10){
            System.out.println("ele vai pargar 50");
        }
        else if (10 < veloAlem && veloAlem >= 30){
            System.out.println("ele vai pagar 100");
        }
        else if (veloAlem > 31){
            System.out.println("ele vai pagar 200");
        }
        sc.close();
    }
}
