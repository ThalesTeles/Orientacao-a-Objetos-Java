// Guia 2: Fundamentos de Java 2 (arrays, métodos e escopo)
int dobro(int x)       { return 2 * x; }
double dobro(double x) { return 2 * x; }
String dobro(String s) { return s + s; }

int soma(int a, int b)         { return a + b; }
double soma(double a, double b) { return a + b; }
long soma(long a, long b)      { return a + b; }

void main() {
    System.out.println(dobro(3) + " " + dobro(2.5) + " " + dobro("ab"));
    System.out.println(soma(1, 2) + " " + soma(1, 2.5) + " " + soma(1L, 2));
}
