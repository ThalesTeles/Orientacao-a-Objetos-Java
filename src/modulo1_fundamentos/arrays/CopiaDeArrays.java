// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
void main() {
    int[] a = {1, 2, 3};
    int[] b = a;                 // b aponta para o mesmo array de a
    b[0] = 99;
    System.out.println(a[0] + " " + (a == b));    // 99 true

    int[] c = a.clone();         // c é uma cópia independente
    c[0] = 1;
    System.out.println(a[0] + " " + c[0] + " " + (a == c) + " " + Arrays.equals(a, c));
}
