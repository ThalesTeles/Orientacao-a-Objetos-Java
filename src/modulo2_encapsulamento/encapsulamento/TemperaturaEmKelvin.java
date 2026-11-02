package modulo2_encapsulamento.encapsulamento;

// Versão 2: a representação interna mudou (kelvin), e a interface pública é a mesma da versão 1.
public class TemperaturaEmKelvin {

    private double kelvin;

    public TemperaturaEmKelvin(double celsius) {
        aplicar(celsius);
    }

    public double getCelsius() {
        return kelvin - 273.15;
    }

    public void setCelsius(double celsius) {
        aplicar(celsius);
    }

    private void aplicar(double celsius) {
        double novoKelvin = celsius + 273.15;
        if (novoKelvin >= 0) {
            this.kelvin = novoKelvin;
        }
    }

    public double getKelvin() {
        return kelvin;
    }
}
