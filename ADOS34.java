package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class ADOS34 {
    static void main() {
        System.out.println("**********************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante - RA:0024503           *");
        System.out.println("* Classe: ADOS34 -  Pedir senha até aceitar               *");
        Scanner input = new Scanner(System.in);

        int senha;
        do {
            System.out.println("Digite a senha: ");
            senha = input.nextInt();
            if (senha != 1111) {
                System.out.println("Senha incorreta. Tente novamente.");
            }
        } while(senha != 111);

        System.out.println("Acesso liberado!");
        input.close();
    }
}
