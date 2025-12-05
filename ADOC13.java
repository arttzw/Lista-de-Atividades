package Arthur de Oliveira Cavalcante;

class ADOC13 {
    static void main() {
        System.out.println("****************************************************");
        System.out.println("* Aluno: Arthur de Oliveira Cavalcante  - RA:0024503     *");
        System.out.println("* Classe: ADOC13 - Calcule a soma de 1 até 100      *");
        int soma = 0;

        for(int i = 1; i <= 100; ++i) {
            soma += i;
        }

        System.out.println("A soma dos 100 primeiros números naturais é: " + soma);
    }
}
