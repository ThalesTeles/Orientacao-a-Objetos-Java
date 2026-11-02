// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
void trocarPos(int[] v, int i, int j) {
    int t = v[i];
    v[i] = v[j];
    v[j] = t;
}

void main() {
    int[] v = {1, 2, 3};
    trocarPos(v, 0, 2);
    System.out.println(Arrays.toString(v));
}
