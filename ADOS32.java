package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class ADOS32 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante  - RA:0024503         *");
        System.out.println("* Classe: ADOS32 - Tabuada                               *");
        Scanner entrada = new Scanner(System.in);
        int i = 1;
        System.out.println("Digite um número para ver a tabuada: ");
        int numero = entrada.nextInt();
        System.out.println("\nTabuada do " + numero + " : ");

        while(i <= 10) {
            System.out.println(numero + " x " + i + " = " + numero * i);
            ++i;
        }

        entrada.close();
    }
}
