package modulo4_heranca_polimorfismo.heranca.exercicios;

public class Garagem {

    private final Veiculo[] vagas;

    public Garagem(Veiculo[] vagas) {
        this.vagas = vagas;
    }

    public int getTotalDeVagas() {
        return vagas.length;
    }
}
