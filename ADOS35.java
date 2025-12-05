package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class ADOS35 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante - RA:0024503          *");
        System.out.println("* Classe: ADOS35 -  Numero positivo obrigatorio           *");
        Scanner input = new Scanner(System.in);

        int numero;
        do {
            System.out.println("Digite um número positivo: ");
            numero = input.nextInt();
            if (numero <= 0) {
                System.out.println("Número inválido! Tente novamente");
            }
        } while(numero <= 0);

        System.out.println("Número válido digitado: " + numero);
        input.close();
    }
}

