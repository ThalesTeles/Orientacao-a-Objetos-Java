import modulo4_heranca_polimorfismo.heranca.seres.Organismo;

// ERRO INTENCIONAL (Guia 9): antes de super(...) o objeto ainda não existe, então "this" não pode ser usado.
class Fungo extends Organismo {

    private final String substrato = "madeira";

    Fungo(String nome) {
        System.out.println(this.substrato);
        super(nome);
    }
}

void main() {
}
