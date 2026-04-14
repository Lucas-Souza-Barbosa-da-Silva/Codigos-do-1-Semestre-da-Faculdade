import java.util.Scanner;
public class Hora {
    public static void main (String[] args){ 
        //declaração da variáveis
        Scanner scanner = new Scanner(System.in);
        int tempo, horas, minutos, segundos, resto;
        
        //entrada de dados 
        System.out.println("qual é a hora: ");
        tempo = scanner.nextInt();
        scanner.close();
        
        //processamento
        horas = tempo / 3600;
        resto = tempo % 3600;

        minutos = resto / 60;
        segundos = resto % 60;

        System.out.println("o tempo é: ");
        System.out.println(horas + " horas ");
        System.out.println(minutos + " minutos ");
        System.out.println(segundos + " segundos ");
        
        System.out.printf("%d segundos corresponde a %dh %dm %ds \n", horas, minutos,segundos  );
    }

}
