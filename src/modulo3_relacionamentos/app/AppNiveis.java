import modulo3_relacionamentos.visibilidade.Niveis;
import modulo3_relacionamentos.visibilidade.Vizinha;
import modulo3_relacionamentos.visibilidade.externo.Derivada;
import modulo3_relacionamentos.visibilidade.externo.Estranha;

// Guia 7, etapas 3 e 4: o que cada observador consegue ler em Niveis.
void main() {
    Niveis n = new Niveis();
    System.out.println("Vizinha (mesmo pacote):    " + new Vizinha().ler(n));
    System.out.println("Estranha (outro pacote):   " + new Estranha().ler(n));

    Derivada d = new Derivada();
    System.out.println("Derivada (subclasse):      " + d.lerPorHeranca());
    System.out.println("Derivada, outra Derivada:  " + d.lerDeOutraDerivada(new Derivada()));
    System.out.println("privado, só pelo método:   " + n.lerPrivado());
}
