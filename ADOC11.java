package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class ADOC11 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante - RA:0024503        *");
        System.out.println("* Classe: ADOC11 - Ano bissexto                     *");
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um ano: ");
        int ano = input.nextInt();

        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            System.out.println(ano + " é um ano bissexto.");
        } else {
            System.out.println(ano + " não é um ano bissexto.");
        }

        input.close();
    }
}
