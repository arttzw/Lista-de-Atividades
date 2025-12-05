
package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

public class ADOC01 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno:Arthur de Oliveira Cavalcante - RA:0024503  *");
        System.out.println("* Classe: ADOC01 - Numero positivo ou negativo - if *");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número: ");
        double numero = scanner.nextDouble();
        if (numero > (double)0.0F) {
            System.out.println("O número é positivo.");
        } else if (numero < (double)0.0F) {
            System.out.println("O número é negativo");
        }

        scanner.close();
    }
}
