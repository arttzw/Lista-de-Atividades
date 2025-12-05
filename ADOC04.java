package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

public class ADOC04 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante - RA:0024503         *");
        System.out.println("* Classe: ADOC04 - Pode votar?                      *");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();
        if (idade >= 18) {
            System.out.println("Você pode votar! =)");
        } else {
            System.out.println("Você ainda não pode votar! =(");
        }

        scanner.close();
    }
}
