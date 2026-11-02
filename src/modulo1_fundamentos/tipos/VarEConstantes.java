// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
void main() {
    var n = 3;                      // int
    var texto = "Java";             // String
    final double TAXA = 0.1;        // constante
    // n = "x";                     // não compila: n é int
    // TAXA = 0.2;                  // não compila: TAXA é final
    System.out.println(texto + n + " " + TAXA);
}
