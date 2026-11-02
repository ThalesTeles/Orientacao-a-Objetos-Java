// ERRO INTENCIONAL (Guia 5, fixação 6): só as classes ParA e ParB não compilam.
class ParA {
    void f(int a) { }
    void f(int b) { }
}

class ParB {
    void f(int a) { }
    int f(int a) { return a; }
}

class ParC {
    void f(int a, double b) { }
    void f(double a, int b) { }
}

class ParD {
    void f(int a) { }
    void f(long a) { }
}

class ParE {
    void f(String s) { }
    void f(Object o) { }
}
