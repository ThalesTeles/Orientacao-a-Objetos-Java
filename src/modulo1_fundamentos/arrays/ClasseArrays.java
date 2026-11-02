// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
void main() {
    int[] ord = {5, 2, 9, 1};
    Arrays.sort(ord);
    System.out.println(Arrays.toString(ord));            // [1, 2, 5, 9]
    System.out.println(Arrays.binarySearch(ord, 5));     // 2
    System.out.println(Arrays.toString(Arrays.copyOf(ord, 6)));      // [1, 2, 5, 9, 0, 0]
    System.out.println(Arrays.toString(Arrays.copyOfRange(ord, 1, 3))); // [2, 5]
}
