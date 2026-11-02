// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
int soma(int a, int b) {
    return a + b;
}

double media(int[] v) {
    int s = 0;
    for (int x : v) {
        s += x;
    }
    return (double) s / v.length;
}

void saudar(String nome) {
    System.out.println("Olá, " + nome + "!");
}

void main() {
    System.out.println(soma(2, 3));
    int[] n = {7, 8, 5};
    System.out.println(media(n));
    saudar("Marcia");
    System.out.println(soma(soma(1, 2), 3));
}
