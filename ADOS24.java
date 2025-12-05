package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class ADOS24 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante  - RA:0024503    *");
        System.out.println("* Classe: ADOS24 - Verificar se um número é pisitivo*");
        Scanner entrada = new Scanner(System.in);

        int numero;
        do {
            System.out.println("Digite um número: ");
            numero = entrada.nextInt();
            if (numero <= 0) {
                System.out.println("Número não é positivo. Tente novamente.");
            }
        } while(numero <= 0);

        System.out.println("Número positivo digitado: " + numero);
        entrada.close();
    }
}
