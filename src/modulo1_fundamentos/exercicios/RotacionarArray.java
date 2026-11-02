// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
int[] rotacionar(int[] v, int k) {
    int n = v.length;
    int[] r = new int[n];
    for (int i = 0; i < n; i++) {
        r[(i + k) % n] = v[i];
    }
    return r;
}

void main() {
    int[] v = {1, 2, 3, 4, 5};
    System.out.println(Arrays.toString(rotacionar(v, 2)));
    System.out.println(Arrays.toString(rotacionar(v, 5)));
    System.out.println(Arrays.toString(rotacionar(v, 7)));
}
