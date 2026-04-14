//ler o valor de uma compra e o numero de parcelas (2, 3, ou 4).
//para 2 parcelas calcular um acrescimo de 5%, para 3%, 10% e 4, 15%
//exibir o acrescimo e o valor final a pagar.

import java.util.Scanner;

public class Compras {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double juros, valorFinal, valorParcela;
        System.out.print("digite o valor da compra: ");
        double valorCompra = scanner.nextDouble();
        System.out.print("digite o numero da parcela (2, 3, ou 4): ");
        int parcelas = scanner.nextInt();
        if (parcelas == 2){
            juros = 5.0/100 * valorCompra;
            valorFinal = valorCompra + juros;
            valorParcela = valorCompra / parcelas;
            System.out.println("Acrescimo = " + juros + "\nValor Final: " + valorFinal + "\nValor de cada parcela= " +
            valorParcela);
        }
        else if (parcelas == 3){
            juros = 10.0/100 * valorCompra;
            valorFinal = valorCompra + juros;
            valorParcela = valorCompra / parcelas;
            System.out.println("Acrescimo = " + juros + "\nValor final: " + valorFinal + "\nValor de cada parcela= " + valorParcela);
        }
        else if (parcelas == 4){
            juros = 15.0/100 * valorCompra;
            valorFinal = valorCompra + juros;
            valorParcela = valorCompra / parcelas;
            System.out.println("Acrescimo = " + juros + "\nValor final: " + valorFinal + "\nValor de cada parcela= " + valorParcela);
        }
        else{
            System.out.print("numero de parcelas ivalido");
    
        }
        scanner.close();
    }
}
