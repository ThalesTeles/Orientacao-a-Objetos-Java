package modulo3_relacionamentos.exercicios.estacao.coleta;

// Guia 7, exercício resolvido 1: o sensor guarda a leitura bruta e o ajuste de calibração.
public class Sensor {

    private final String nome;
    private double brutoC;
    private double ajusteC;

    public Sensor(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void registrar(double brutoC) {
        this.brutoC = brutoC;
    }

    // leitura já corrigida pelo ajuste
    public double getTemperaturaC() {
        return brutoC + ajusteC;
    }

    // acesso de pacote: só o pacote coleta (o Calibrador) mexe no ajuste
    void definirAjuste(double ajusteC) {
        this.ajusteC = ajusteC;
    }

    double getBrutoC() {
        return brutoC;
    }
}
