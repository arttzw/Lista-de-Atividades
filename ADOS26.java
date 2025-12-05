package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class ADOS26 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante - RA:0024503     *");
        System.out.println("* Classe: ADOS26 - Número primo                     *");
        Scanner entrada = new Scanner(System.in);
        int i = 1;
        int divisores = 0;
        System.out.println("Digite um número: ");

        int numero;
        for(numero = entrada.nextInt(); i <= numero; ++i) {
            if (numero % i == 0) {
                ++divisores;
            }
        }

        if (divisores == 2) {
            System.out.println(numero + " é primo.");
        } else {
            System.out.println(numero + " não é primo");
        }

        entrada.close();
    }
}
