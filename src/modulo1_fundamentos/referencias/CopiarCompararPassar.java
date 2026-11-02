// Guia 3: Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)
void main() {
    int a = 10;
    int b = a;                 // copia o valor
    b = 99;
    System.out.println(a + " " + b);               // 10 99

    int[] v = {1, 2, 3};
    int[] w = v;               // copia o endereço: as duas apontam para o mesmo array
    w[0] = 99;
    System.out.println(v[0] + " " + w[0]);         // 99 99

    String s = "java";
    String t = s;              // copia o endereço
    t = t + "!";               // cria outra String e muda o endereço de t
    System.out.println(s + " " + t);               // java java!
}
