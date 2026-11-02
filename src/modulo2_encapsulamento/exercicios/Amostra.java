package modulo2_encapsulamento.exercicios;

public class Amostra {

    public String codigo;
    public double volumeMl;
    public double concentracaoMgPorMl;

    // diluir por um fator f: o volume multiplica por f e a concentração divide por f
    public void diluir(double fator) {
        volumeMl = volumeMl * fator;
        concentracaoMgPorMl = concentracaoMgPorMl / fator;
    }

    public double massaMg() {
        return volumeMl * concentracaoMgPorMl;
    }
}
