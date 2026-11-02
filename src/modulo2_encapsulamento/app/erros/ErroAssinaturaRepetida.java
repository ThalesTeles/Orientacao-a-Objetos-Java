// ERRO INTENCIONAL (Guia 5, resolvido 1): dois construtores com a mesma assinatura (String, double, double).
public class ErroAssinaturaRepetida {

    private String codigo;
    private double volumeMl;
    private double massaMg;

    public ErroAssinaturaRepetida(String codigo, double volumeMl, double massaMg) {
        this.codigo = codigo;
        this.volumeMl = volumeMl;
        this.massaMg = massaMg;
    }

    public ErroAssinaturaRepetida(String codigo, double volumeMl, double concentracaoMgPorMl) {
        this.codigo = codigo;
        this.volumeMl = volumeMl;
        this.massaMg = volumeMl * concentracaoMgPorMl;
    }
}
