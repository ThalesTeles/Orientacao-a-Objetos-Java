// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
void main() {
    double[] notas = new double[5];        // cinco posições, todas com 0.0
    int[] primos = {2, 3, 5, 7, 11};       // tamanho deduzido dos valores

    notas[0] = 7.5;                        // índice da primeira posição: 0
    primos[2] = 50;                        // troca o 5 por 50
    System.out.println(primos.length);     // 5
    System.out.println(primos[primos.length - 1]);   // 11, a última posição
    System.out.println(Arrays.toString(primos));
}
