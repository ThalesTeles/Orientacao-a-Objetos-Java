import modulo2_encapsulamento.encapsulamento.Sombreamento;
import modulo2_encapsulamento.exercicios.Termostato;
import modulo2_encapsulamento.exercicios.TermostatoComBrecha;

// Guia 6, exercícios resolvidos 2 (prever a saída) e 3 (achar o erro).
void main() {
    // Resolvido 2
    Sombreamento s = new Sombreamento();
    System.out.println(s.doBloco());
    s.atribuirComThis(s.getAlturaCm() * 2);
    System.out.println(s.daLocal());
    System.out.println(s.doParametro(s.getAlturaCm()));

    // Resolvido 3
    TermostatoComBrecha a = new TermostatoComBrecha(500);
    System.out.println("construtor(500): " + a.getAlvoC());
    TermostatoComBrecha b = new TermostatoComBrecha(20);
    b.setAlvoC(500);
    System.out.println("setAlvoC(500):   " + b.getAlvoC());
    b.aumentar(100);
    System.out.println("aumentar(100):   " + b.getAlvoC());

    Termostato c = new Termostato(500);
    System.out.println("corrigido, construtor(500): " + c.getAlvoC());
    c.aumentar(100);
    System.out.println("corrigido, aumentar(100):   " + c.getAlvoC());
    c.aumentar(10);
    System.out.println("corrigido, aumentar(10):    " + c.getAlvoC());
}
