package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class ADOS40 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante - RA:0024503             *");
        System.out.println("* Classe: ADOS40 - Validar número entre 1 e 5             *");
        Scanner input = new Scanner(System.in);

        int numero;
        do {
            System.out.println("Digite um número entre 1 e 5: ");
            numero = input.nextInt();
            if (numero < 1 || numero > 5) {
                System.out.println("Número inválido! Tente novamente.");
            }
        } while(numero < 1 || numero > 5);

        System.out.println("Númro válido digitado: " + numero);
        input.close();
    }
}

