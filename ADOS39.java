package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class ADOS39 {
    static void main() {
        System.out.println("***********************************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante - RA:0024503                    *");
        System.out.println("* Classe: ADOS39 - Ler números e mostrar o maior (até digitar negativo)*");
        Scanner input = new Scanner(System.in);

        int numero;
        do {
            System.out.println("Digite um número (negativo para sair) : ");
            numero = input.nextInt();
        } while(numero >= 0);

        System.out.println("Nenhum número positivo foi digitado.");

        input.close();
    }
}