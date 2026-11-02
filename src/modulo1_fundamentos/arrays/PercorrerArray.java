// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
void main() {
    int[] v = {1, 2, 3};
    for (int i = 0; i < v.length; i++) {
        v[i] = v[i] * 2;               // altera o array: precisa do índice
    }
    for (int x : v) {
        x = x + 100;                   // altera só a cópia x
    }
    System.out.println(Arrays.toString(v));
}
