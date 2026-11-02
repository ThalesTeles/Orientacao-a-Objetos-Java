// Guia 1: Fundamentos de Java 1 (JVM, tipos, operadores, decisão e repetição)
@SuppressWarnings("fallthrough")   // aviso esperado: o exemplo mostra exatamente isso
void main() {
    int dia = 3;
    switch (dia) {
        case 1:
            System.out.println("domingo");
        case 2:
            System.out.println("segunda");
        case 3:
            System.out.println("terça");
        case 4:
            System.out.println("quarta");
            break;
        default:
            System.out.println("outro");
    }
}
