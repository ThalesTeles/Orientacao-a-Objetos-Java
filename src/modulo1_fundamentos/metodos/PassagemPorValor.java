// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
void dobrar(int x) {
    x = x * 2;
    System.out.println("dentro: " + x);
}

void dobrarTodos(int[] v) {
    for (int i = 0; i < v.length; i++) {
        v[i] *= 2;
    }
}

void trocarArray(int[] v) {
    v = new int[]{0, 0, 0};       // só muda a cópia do endereço
}

void main() {
    int n = 5;
    dobrar(n);
    System.out.println("fora: " + n);

    int[] v = {1, 2, 3};
    dobrarTodos(v);
    System.out.println(Arrays.toString(v));
    trocarArray(v);
    System.out.println(Arrays.toString(v));
}
