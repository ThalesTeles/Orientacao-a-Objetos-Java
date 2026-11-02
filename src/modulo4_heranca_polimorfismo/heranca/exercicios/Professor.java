package modulo4_heranca_polimorfismo.heranca.exercicios;

public class Professor extends Servidor {

    private final String titulacao;
    private final int cargaHoraria;

    public Professor(String nome, String matricula, float salarioBase, String titulacao, int cargaHoraria) {
        super(nome, matricula, salarioBase);
        this.titulacao = titulacao;
        this.cargaHoraria = cargaHoraria;
    }

    public String getTitulacao() {
        return titulacao;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }
}
