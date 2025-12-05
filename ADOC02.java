package Arthur de Oliveira Cavalcante ;

import java.util.Scanner;

public class ADOC02 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante  - RA:0024503        *");
        System.out.println("* Classe: ADOC02 - Par ou impar                     *");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número inteiro: ");
        int numero = scanner.nextInt();
        if (numero % 2 == 0) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é impar.");
        }

        scanner.close();
    }
}