import modulo2_encapsulamento.encapsulamento.TemperaturaEmCelsius;
import modulo2_encapsulamento.encapsulamento.TemperaturaEmKelvin;

// Guia 6, etapa 2: duas representações internas diferentes, a mesma interface pública.
void main() {
    TemperaturaEmCelsius a = new TemperaturaEmCelsius(25);
    a.setCelsius(-300);
    System.out.println("Celsius interno: " + a.getCelsius() + " °C = " + a.getKelvin() + " K");

    TemperaturaEmKelvin b = new TemperaturaEmKelvin(25);
    b.setCelsius(-300);
    System.out.println("Kelvin interno:  " + b.getCelsius() + " °C = " + b.getKelvin() + " K");
}
