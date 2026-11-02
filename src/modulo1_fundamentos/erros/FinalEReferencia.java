// ERRO INTENCIONAL: este arquivo NÃO compila. Exemplo do Guia 3 (Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)), mostrado para ver a mensagem do compilador.
void main() {
    final int[] v = {1, 2};
    v[0] = 9;                      // permitido: altera o conteúdo
    System.out.println(Arrays.toString(v));       // [9, 2]
    v = new int[3];                // erro: cannot assign a value to final variable v
}
