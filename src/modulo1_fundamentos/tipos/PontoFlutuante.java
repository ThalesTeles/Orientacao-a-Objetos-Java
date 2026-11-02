// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
@SuppressWarnings("divzero")   // aviso esperado: o exemplo mostra exatamente isso
void main() {
    System.out.println(0.1 + 0.2);        // 0.30000000000000004
    System.out.println(1.0 / 0);          // Infinity
    System.out.println(0.0 / 0);          // NaN
    System.out.println(1 / 0);            // lança ArithmeticException
}
