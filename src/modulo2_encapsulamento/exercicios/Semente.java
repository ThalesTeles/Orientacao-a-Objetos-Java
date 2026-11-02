package modulo2_encapsulamento.exercicios;

// Extra do Guia 5: construtor de cópia.
public class Semente {

    private String especie;
    private int viabilidadePercentual;

    public Semente(String especie, int viabilidadePercentual) {
        this.especie = especie;
        this.viabilidadePercentual = viabilidadePercentual;
    }

    public Semente(String especie) {
        this(especie, 100);
    }

    // construtor de cópia: um objeto novo, com o mesmo estado do modelo
    public Semente(Semente modelo) {
        this(modelo.especie, modelo.viabilidadePercentual);
    }

    public void testarGerminacao(int percentual) {
        viabilidadePercentual = percentual;
    }

    public String descrever() {
        return especie + " (" + viabilidadePercentual + "% viáveis)";
    }
}
