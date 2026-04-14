// 3 //
import java.lang.Math;
import java.util.Scanner;

public class Cilindro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("qual é o raio da base do cilindro: ");
        double raio = sc.nextDouble();
        System.out.print("qual é a altura: ");
        double altura = sc.nextDouble();
        double volume = Math.PI * Math.pow(raio, 2) * altura;
        double areaBase = Math.PI * Math.pow(raio, 2);
        double areaLateral = 2 * Math.PI * raio * altura;
        double areaTotal = 2 * areaBase + areaLateral;
        System.out.printf("a area = %.2f, e o volume = %.2f\n", areaTotal, volume);
        sc.close();
    }
}
