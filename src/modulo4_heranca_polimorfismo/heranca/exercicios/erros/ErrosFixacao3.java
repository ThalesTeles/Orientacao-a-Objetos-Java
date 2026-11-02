import modulo4_heranca_polimorfismo.heranca.seres.Animal;
import modulo4_heranca_polimorfismo.heranca.seres.Cactacea;
import modulo4_heranca_polimorfismo.heranca.seres.Organismo;
import modulo4_heranca_polimorfismo.heranca.seres.Planta;

// ERRO INTENCIONAL (Guia 9, fixação 3): cada classe/trecho marcado abaixo tem um defeito; os demais compilam.
class Cao extends Animal {                       // (a) compila
    Cao() { super("Cão", 4); }
}

class Peixe extends Animal {                     // (b)
    Peixe() { }
}

class Gato extends Animal {                      // (c)
    Gato() {
        super("Gato", 4);
        super("Felino", 4);
    }
}

final class Folha extends Planta {               // (d) compila
    Folha() { super("Folha", 2.0f); }
}

class Nervura extends Folha {                    // (d) erro: Folha é final
}

void main() {
    Planta p = new Cactacea("Mandacaru");
    Cactacea c = p;                              // (e)

    Object o = new Cactacea("Mandacaru");
    String nome = o.getNome();                   // (f)

    Organismo org = new Cactacea("Mandacaru");
    String texto = org.toString();               // (g) compila
}
