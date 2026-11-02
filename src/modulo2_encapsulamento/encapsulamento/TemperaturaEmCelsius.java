package modulo2_encapsulamento.encapsulamento;

// Versão 1: guarda a temperatura em graus Celsius.
public class TemperaturaEmCelsius {

    private double celsius;

    public TemperaturaEmCelsius(double celsius) {
        aplicar(celsius);
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        aplicar(celsius);
    }

    private void aplicar(double celsius) {
        // -273,15 °C é o zero absoluto: nada fica mais frio que isso
        if (celsius >= -273.15) {
            this.celsius = celsius;
        }
    }

    public double getKelvin() {
        return celsius + 273.15;
    }
}
