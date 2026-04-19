
import java.util.Scanner;

public class exercicio04 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double temperatura;
        double soma = 0;
        double menor = 0;
        int contador = 0;
        double media;

        System.out.println("\nMonitoramento de Clima\n");
        System.out.println("Digite as temperaturas (999 para parar)\n");

        temperatura = input.nextDouble();

        while (temperatura != 999) {

            if (contador == 0) {
                menor = temperatura;
            }

            if (temperatura < menor) {
                menor = temperatura;
            }

            soma = soma + temperatura;
            contador++;

            temperatura = input.nextDouble();
        }

        if (contador > 0) {
            media = soma / contador;

            System.out.println("\nQuantidade de leituras: " + contador);
            System.out.println("Menor temperatura: " + menor);
            System.out.println("Media das temperaturas: " + media);
        } else {
            System.out.println("Nenhuma temperatura valida foi informada.");
        }

    }
}
