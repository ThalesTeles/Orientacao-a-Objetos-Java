// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
long fatorial(int n) {
    return n <= 1 ? 1 : n * fatorial(n - 1);
}

int infinita(int n) {
    return infinita(n + 1) + 1;       // nunca para
}

void main() {
    System.out.println(fatorial(5) + " " + fatorial(20) + " " + fatorial(21));
    infinita(0);
}
