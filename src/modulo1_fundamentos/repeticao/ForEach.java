// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
void main() {
    int[] notas = {7, 8, 5};
    int soma = 0;
    for (int nota : notas) {
        soma += nota;
    }
    System.out.println(soma + " " + (double) soma / notas.length);
}
