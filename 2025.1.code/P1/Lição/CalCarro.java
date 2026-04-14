// 4 //
import java.util.Scanner;
public class CalCarro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("coloque o valor do carro, R$: ");
        Double carro = sc.nextDouble();
        Double impostos = carro * 0.45;
        Double lucroDis = carro * 0.12;
        Double soCarro = carro -(impostos + lucroDis);
        System.out.println("do valor do carro, R$: " + carro);
        System.out.printf("R$: %.2f são dos impostos\n", impostos);
        System.out.printf("R$: %.2f são dos lucros da distribuicao\n", lucroDis);
        System.out.printf("e so R$: %.2f e do carro\n", soCarro);
        sc.close();
    }
}
