// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
void trocar(int a, int b) {
    int t = a;
    a = b;
    b = t;
}

void main() {
    int x = 1, y = 2;
    trocar(x, y);
    System.out.println(x + " " + y);
}
