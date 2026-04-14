import java.util.Scanner;
public class Tempo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);  
        System.out.println("digite a hora de inicio: ");
        int horaInt = scanner.nextInt();
        System.out.print("digite o minuto do inicio: ");
        int minIni = scanner.nextInt();
        System.out.println("digite a segundo de inicio: ");
        int segInt = scanner.nextInt();
        System.out.println("digite a hora de fim: ");
        int horaFim = scanner.nextInt();
        System.out.print("digite o minuto do fim: ");
        int minFin = scanner.nextInt();
        System.out.println("digite a segundo do fim: ");
        int segFim = scanner.nextInt();
        // processamento
        int totalIni = horaInt * 3600 + minIni * 60 + segInt;
        int totalFim = horaFim * 3600 + minFin * 60 + segFim;
        int duracao = totalFim - totalIni;

        int horaDur = duracao / 36000;
        int resto = duracao % 36000;

        int minDur = resto / 60;
        int segDur = resto / 60;

        System.out.printf("o evento durou %dh %dm %ds \n", horaDur, minDur, segDur);
        
        scanner.close();
    }
    
}
