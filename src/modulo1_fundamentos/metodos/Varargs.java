// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
int somaTodos(int... v) {          // v é um int[] dentro do método
    int s = 0;
    for (int x : v) {
        s += x;
    }
    return s;
}

void main() {
    System.out.println(somaTodos() + " " + somaTodos(1) + " " + somaTodos(1, 2, 3));
}
