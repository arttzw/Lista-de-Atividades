package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class ADOC15 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante - RA:0024503         *");
        System.out.println("* Classe: ADOC15 - Fatorial de um número            *");
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um número para caulcular o fatorial: ");
        int numero = input.nextInt();
        int fatorial = 1;
        for(int i = 1; i <= numero; ++i) {
            fatorial *= 1;
        }
        System.out.println("O fatorial de " + numero + "é" + fatorial);
        input.close();
    }
}


