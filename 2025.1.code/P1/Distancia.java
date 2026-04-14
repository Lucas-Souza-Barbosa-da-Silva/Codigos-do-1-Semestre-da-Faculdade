import java.util.Scanner;

public class Distancia {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // System.out.print("Disgite a Distância: ");
        int distância = sc.nextInt();
        System.out.print(distância * 2 + " minutos ");
        sc.close();
    }
}