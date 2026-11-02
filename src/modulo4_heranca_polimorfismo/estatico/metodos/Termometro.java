package modulo4_heranca_polimorfismo.estatico.metodos;

/**
 * Um método de instância pode chamar um método static (a classe já existe),
 * o contrário não vale (Guia 11, Etapa 3).
 */
public class Termometro {

    private final String local;
    private double celsius;

    public Termometro(String local, double celsius) {
        this.local = local;
        this.celsius = celsius;
    }

    public void registrar(double novaLeitura) {
        celsius = novaLeitura;
    }

    public double emKelvin() {
        return Temperatura.celsiusParaKelvin(celsius);
    }

    @Override
    public String toString() {
        return local + ": " + celsius + " °C";
    }
}
