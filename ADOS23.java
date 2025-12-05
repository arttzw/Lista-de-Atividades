package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class ADOS23 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante  - RA:0024503       *");
        System.out.println("* Classe: ADOS23 - Senha correta                    *");
        Scanner entrada = new Scanner(System.in);
        String senhaCorreta = "0023827";

        String senhaDigitada;
        do {
            System.out.println("Digite a senha: ");
            senhaDigitada = entrada.nextLine();
            if (!senhaDigitada.equals(senhaCorreta)) {
                System.out.println("Senha incorreta! Tente novamente.");
            }
        } while(!senhaDigitada.equals(senhaCorreta));

        System.out.println("Acesso permitido!");
        entrada.close();
    }
}