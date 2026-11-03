import java.util.Scanner;

// ERRO INTENCIONAL (Guia 17): menu sem try/catch. A primeira entrada inválida derruba o programa.
void main() {
    Scanner teclado = new Scanner("1\nabc\n0\n");
    int opcao;
    do {
        System.out.print("Opção: ");
        String linha = teclado.nextLine();
        System.out.println(linha);
        opcao = Integer.parseInt(linha);                  // NumberFormatException na segunda linha
        System.out.println("-> escolheu " + opcao);
    } while (opcao != 0);
}
