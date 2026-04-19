
import java.util.Scanner;

public class questao1 {

    public static void main(String[] args) {

        System.out.println("\nPrograma para monitorar o consumo de água");

        double volumeDeAgua;

        Scanner input = new Scanner(System.in);
        System.out.print("\nDigite o número de volume de água gasto no dia (em litros): ");
        volumeDeAgua = input.nextDouble();

        int pessoas;
        System.out.print("\nDigite o número de pessoas que residem na casa: ");
        pessoas = input.nextInt();

        double media = volumeDeAgua / pessoas;
        System.out.println("\nA média de consumo de água nessa casa é de: " + media);

        if (media > 110) {
            System.out.println("Consumo elevado: Reduza o tempo de banho");
        } else {
            System.out.println("Parabéns: Consumo consciente");
        }
        input.close();

    }
}
