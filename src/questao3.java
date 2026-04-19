
import java.util.Scanner;

public class questao3 {

    public static void main(String[] args) {
        System.out.println("\nPrograma para controle de qualidade de linha de produção:");

        Scanner input = new Scanner(System.in);

        int contador = 0;
        int nota;
        int aprovadas = 0;
        int defeituosas = 0;

        while (contador < 15) {
            System.out.print("\nDigite a nota da peça (de 0 a 100): ");
            nota = input.nextInt();

            if (nota < 70) {
                defeituosas++;
            } else {
                aprovadas++;
            }

            contador++;
        }

        double porcentagem = (aprovadas / 15.0) * 100;

        System.out.println("\nResultado do lote:");
        System.out.println("Peças aprovadas: " + aprovadas);
        System.out.println("Peças defeituosas: " + defeituosas);
        System.out.println("Porcentagem de aprovação: " + porcentagem + "%");

        input.close();
    }
}
