// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
@SuppressWarnings("divzero")   // aviso esperado: o exemplo mostra exatamente isso
void main() {
    int x = 0;
    System.out.println(x != 0 && 10 / x > 2);    // false, sem dividir por zero
    System.out.println(true || (1 / 0 > 1));     // true, o lado direito não roda
}
