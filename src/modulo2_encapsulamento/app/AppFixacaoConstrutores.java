import modulo2_encapsulamento.exercicios.Intervalo;

// Guia 5, exercícios de fixação 2, 4 e 7 (as respostas estão no Apêndice B do guia).
String f(int x, double y) {
    return "A";
}

String f(double x, int y) {
    return "B";
}

String f(double x, double y) {
    return "C";
}

String f(String s) {
    return "D";
}

String f(Object o) {
    return "E";
}

void main() {
    // Exercício 2: qual versão é escolhida?
    System.out.println(f(1, 2.0));
    System.out.println(f(1.0, 2));
    System.out.println(f(1.0f, 2L));
    System.out.println(f("a"));
    System.out.println(f(3));
    System.out.println(f('x', 2.0));

    // Exercício 4: Intervalo
    Intervalo a = new Intervalo(5, 2);
    System.out.println(a.descrever() + " comprimento " + a.comprimento());
    System.out.println(new Intervalo(3).descrever() + " comprimento " + new Intervalo(3).comprimento());
    Intervalo u = new Intervalo();
    System.out.println(u.descrever() + " contem 0.5? " + u.contem(0.5) + "; contem 1? " + u.contem(1));
}
