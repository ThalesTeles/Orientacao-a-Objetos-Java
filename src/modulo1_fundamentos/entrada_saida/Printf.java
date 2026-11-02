// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
void main() {
    for (int t = 1; t <= 3; t++) {
        System.out.printf("%d x 7 = %2d%n", t, t * 7);
    }
    System.out.printf("%.2f|%8.3f|%-6s|%5s|%c|%b|%,d%n",
                      3.14159, 2.5, "ab", "cd", 'x', true, 1234567);
    System.out.println(String.format("%05d", 42));
}
