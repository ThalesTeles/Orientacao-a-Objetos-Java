// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
void main() {
    int soma = 0;
    for (int k = 1; k <= 5; k++) {
        soma += 2 * k - 1;
        System.out.print(soma + " ");
    }
    System.out.println();

    int N = 50_000;
    int somaInt = 0;
    long somaLong = 0;
    for (int k = 1; k <= N; k++) {
        somaInt += 2 * k - 1;
        somaLong += 2L * k - 1;
    }
    System.out.println(somaInt + " " + somaLong + " " + (long) N * N);
}
