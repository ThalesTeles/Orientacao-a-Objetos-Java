// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
void main() {
    int[][] m = new int[3][4];                  // 3 linhas e 4 colunas, tudo 0
    for (int i = 0; i < m.length; i++) {        // m.length: quantidade de linhas
        for (int j = 0; j < m[i].length; j++) { // m[i].length: colunas da linha i
            m[i][j] = i * j;
        }
    }
    System.out.println(Arrays.deepToString(m));

    int[][] t = {{1, 2, 3}, {4, 5, 6}};         // 2 linhas e 3 colunas
    for (int[] linha : t) {
        for (int valor : linha) {
            System.out.print(valor + " ");
        }
        System.out.println();
    }
}
