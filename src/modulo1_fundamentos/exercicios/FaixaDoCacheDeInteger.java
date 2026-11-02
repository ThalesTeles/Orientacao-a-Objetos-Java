// Guia 3: Fundamentos de Java 3 (tipos primitivos e de referência, Strings e null)
void main() {
    int cima = 0;
    for (int n = 0; n < 1000; n++) {
        Integer u = n, v = n;
        if (u != v) { cima = n; break; }
    }
    int baixo = 0;
    for (int n = -1; n > -1000; n--) {
        Integer u = n, v = n;
        if (u != v) { baixo = n; break; }
    }
    System.out.println(cima + " " + baixo);
}
