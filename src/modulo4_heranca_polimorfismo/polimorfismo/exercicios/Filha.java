package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

public class Filha extends Mae {

    void a(long x) { }              // 1

    @Override
    void b(int y) { }               // 2

    void d(Filha f) { }             // 3

    @Override
    void e() { }                    // 4

    static void f() { }             // 5
}
