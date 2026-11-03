import java.util.Scanner;

// Guia 17, etapa 3: um menu que não encerra quando a entrada é inválida.
// O Scanner lê de um texto fixo (e o eco simula a digitação) para a saída ser reproduzível.
int lerOpcao(Scanner teclado) {
    while (true) {
        System.out.print("Opção: ");
        String linha = teclado.nextLine();
        System.out.println(linha);
        try {
            int opcao = Integer.parseInt(linha.trim());
            if (opcao < 0 || opcao > 2) {
                System.out.println("Opção fora do menu: " + opcao);
                continue;
            }
            return opcao;
        } catch (NumberFormatException e) {
            System.out.println("Digite um número inteiro (recebi \"" + linha + "\").");
        }
    }
}

void main() {
    Scanner teclado = new Scanner("abc\n\n7\n 1 \n2\n0\n");
    int opcao;
    do {
        System.out.println("1) listar  2) depositar  0) sair");
        opcao = lerOpcao(teclado);
        System.out.println("-> escolheu " + opcao);
    } while (opcao != 0);
    System.out.println("Programa encerrado.");
}
