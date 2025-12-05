package Arthur de Oliveira Cavalcante;

import java.util.Scanner;

class ADOS20 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante - RA:0024503       *");
        System.out.println("* Classe: ADOS20 - Número de Fibonacci              *");
        Scanner entrada = new Scanner(System.in);
        int primeiro = 0;
        int segundo = 1;
        System.out.println("Digite o número de termos: ");
        int n = entrada.nextInt();
        System.out.println("Sequência de Fibonacci com " + n + "termos: ");

        for(int i = 1; i <= n; ++i) {
            System.out.println(primeiro + " ");
            int proximo = primeiro + segundo;
            primeiro = segundo;
            segundo = proximo;
        }

        entrada.close();
    }
}
