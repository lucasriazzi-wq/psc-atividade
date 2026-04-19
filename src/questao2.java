
import java.util.Scanner;

public class questao2 {

    public static void main(String[] args) {

        System.out.println("\nPrograma de bilheteria automática\n");
        Scanner input = new Scanner(System.in);

        int valorIngresso = 40;
        int idade;

        System.out.print("\nPor favor, informe sua idade: ");
        idade = input.nextInt();

        if (idade < 12) {
            System.out.println("\nValor do Ingresso: " + (valorIngresso / 4) + " reais");
        } else if (idade >= 60) {
            System.out.println("\nValor do Ingresso: " + (valorIngresso / 2) + " reais");
        } else {
            System.out.println("\nValor do Ingresso:  " + valorIngresso + " reais");

        }
        input.close();

    }

}
