package modulo4_heranca_polimorfismo.estatico.exercicios;

@SuppressWarnings("this-escape")
public class ExperimentoDerivado extends ExperimentoBase {

    private final double limite = 36.5;
    private double leitura = 36.5;
    private final String nome = String.valueOf("amostra");

    public ExperimentoDerivado() {
        System.out.println("Derivado: " + descrever());
    }

    @Override
    public String descrever() {
        return "limite=" + limite + " leitura=" + leitura + " nome=" + nome;
    }
}
