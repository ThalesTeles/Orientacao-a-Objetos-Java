package modulo3_relacionamentos.visibilidade;

// Mesmo pacote de Niveis, sem parentesco: lê public, protected e de pacote.
public class Vizinha {

    public String ler(Niveis n) {
        return n.publico + ", " + n.protegido + ", " + n.pacote;
    }
}
