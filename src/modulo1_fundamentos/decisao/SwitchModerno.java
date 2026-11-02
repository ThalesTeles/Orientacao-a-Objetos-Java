// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
void main() {
    int dia = 3;
    String nome = switch (dia) {
        case 1 -> "domingo";
        case 2 -> "segunda";
        case 3, 4 -> "meio da semana";
        default -> "outro";
    };
    System.out.println(nome);        // meio da semana

    char op = '*';
    int r = switch (op) {
        case '+' -> 2 + 3;
        case '*' -> 2 * 3;
        default -> {
            System.out.println("operador inválido");
            yield 0;
        }
    };
    System.out.println(r);           // 6
}
