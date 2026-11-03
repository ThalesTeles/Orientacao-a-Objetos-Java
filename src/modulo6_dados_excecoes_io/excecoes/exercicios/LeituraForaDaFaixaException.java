package modulo6_dados_excecoes_io.excecoes.exercicios;

/** Resolvido 1 (Guia 17): a leitura do sensor saiu da faixa. VERIFICADA: o chamador deve decidir (descartar, repetir). */
public class LeituraForaDaFaixaException extends Exception {

    private static final long serialVersionUID = 1L;

    private final double leitura;

    public LeituraForaDaFaixaException(double leitura, double minimo, double maximo) {
        super(String.format("leitura %.1f fora da faixa [%.1f, %.1f]", leitura, minimo, maximo));
        this.leitura = leitura;
    }

    public double getLeitura() {
        return leitura;
    }
}
