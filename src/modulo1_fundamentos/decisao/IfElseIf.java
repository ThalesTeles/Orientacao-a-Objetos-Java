// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
void main() {
    double media = 6.5;
    String conceito;
    if (media >= 9) {
        conceito = "A";
    } else if (media >= 7) {
        conceito = "B";
    } else if (media >= 5) {
        conceito = "C";
    } else {
        conceito = "D";
    }
    System.out.println(conceito);      // C
}
