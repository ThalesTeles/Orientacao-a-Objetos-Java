package modulo3_relacionamentos.aninhadas;

// Só uma classe pública por arquivo, com o nome do arquivo. A outra classe de nível superior
// do arquivo é de acesso de pacote: fica visível no pacote aninhadas, mas não fora dele.
public class Bancada {

    private final Suporte suporte = new Suporte(3);

    public String descrever() {
        return "Bancada com " + this.suporte.getLugares() + " lugares";
    }
}

class Suporte {

    private final int lugares;

    Suporte(int lugares) {
        this.lugares = lugares;
    }

    int getLugares() {
        return this.lugares;
    }
}
