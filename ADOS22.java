package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class ADOS22 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante - RA:0024503       *");
        System.out.println("* Classe: ADOS22 - Soma de números até zero         *");
        Scanner entrada = new Scanner(System.in);
        int soma = 0;

        int numero;
        do {
            System.out.println("Digite um número:  (0 para sair) ");
            numero = entrada.nextInt();
            soma += numero;
        } while(numero != 0);

        System.out.println("A soma dos números é: " + soma);
        entrada.close();
    }
}
