// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
void main() {
    for (int n = 1; n <= 10; n++) {
        if (n % 2 == 0) continue;     // pula os pares
        if (n > 7) break;             // para depois do 7
        System.out.print(n + " ");
    }
    System.out.println();

    externo:
    for (int a = 1; a <= 3; a++) {
        for (int b = 1; b <= 3; b++) {
            if (a * b == 4) break externo;
            System.out.print(a * b + " ");
        }
    }
    System.out.println();
}
