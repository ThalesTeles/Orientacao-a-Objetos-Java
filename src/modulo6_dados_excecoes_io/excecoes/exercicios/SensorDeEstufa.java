package modulo6_dados_excecoes_io.excecoes.exercicios;

/** Resolvido 1 (Guia 17): sensor de temperatura que só aceita leituras na faixa de funcionamento. */
public class SensorDeEstufa {

    public static final double MINIMO = -10.0;
    public static final double MAXIMO = 60.0;

    private double soma;
    private int quantidade;

    /** @throws LeituraForaDaFaixaException se a leitura (ou NaN) estiver fora de [MINIMO, MAXIMO] */
    public void registrar(double celsius) throws LeituraForaDaFaixaException {
        if (Double.isNaN(celsius) || celsius < MINIMO || celsius > MAXIMO) {
            throw new LeituraForaDaFaixaException(celsius, MINIMO, MAXIMO);
        }
        soma += celsius;
        quantidade++;
    }

    /** @throws IllegalStateException se nenhuma leitura válida foi registrada (erro de uso, não verificada) */
    public double media() {
        if (quantidade == 0) {
            throw new IllegalStateException("nenhuma leitura válida registrada");
        }
        return soma / quantidade;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
