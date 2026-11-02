// ERRO INTENCIONAL (Guia 5): nenhuma das duas versões é mais específica que a outra.
String f(int x, double y) {
    return "A";
}

String f(double x, int y) {
    return "B";
}

void main() {
    System.out.println(f(1, 1));
}
