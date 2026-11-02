// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
void inverter(int[] v) {
    for (int i = 0; i < v.length / 2; i++) {
        int j = v.length - 1 - i;
        int t = v[i];        // variável auxiliar para não perder o valor
        v[i] = v[j];
        v[j] = t;
    }
}

void main() {
    int[] a = {1, 2, 3, 4, 5};
    inverter(a);
    System.out.println(Arrays.toString(a));
    int[] b = {1, 2, 3, 4};
    inverter(b);
    System.out.println(Arrays.toString(b));
}
