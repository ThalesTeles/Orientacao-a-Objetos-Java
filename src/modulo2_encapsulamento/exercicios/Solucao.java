package modulo2_encapsulamento.exercicios;

public class Solucao {

    private String codigo;
    private double volumeMl;
    private double massaMg;

    public Solucao(String codigo, double volumeMl, double massaMg) {
        this.codigo = codigo;
        this.volumeMl = volumeMl;
        this.massaMg = massaMg;
    }

    // solvente puro: nenhum soluto dissolvido
    public Solucao(String codigo, double volumeMl) {
        this(codigo, volumeMl, 0);
    }

    public double concentracaoMgPorMl() {
        return massaMg / volumeMl;
    }

    public String descrever() {
        return codigo + ": " + volumeMl + " mL, " + massaMg + " mg, " + concentracaoMgPorMl() + " mg/mL";
    }
}
