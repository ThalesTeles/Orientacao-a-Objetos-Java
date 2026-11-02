import modulo4_heranca_polimorfismo.estatico.metodos.Instrumento;
import modulo4_heranca_polimorfismo.estatico.metodos.Microscopio;
import modulo4_heranca_polimorfismo.estatico.metodos.Temperatura;
import modulo4_heranca_polimorfismo.estatico.metodos.Termometro;

// Guia 11, Etapa 3: métodos static (sem this) e a diferença entre ocultar e sobrescrever.
// Chamar um método static por uma variável é permitido; o exemplo faz isso de propósito.
@SuppressWarnings("static")
void main() {
    System.out.println("--- método utilitário (sem objeto)");
    System.out.println("25 °C = " + Temperatura.celsiusParaKelvin(25.0) + " K");
    System.out.println("310.15 K = " + Temperatura.kelvinParaCelsius(310.15) + " °C");

    System.out.println("--- método de instância que usa um static");
    Termometro estufa = new Termometro("estufa 2", 18.5);
    System.out.println(estufa + " = " + estufa.emKelvin() + " K");
    estufa.registrar(30.0);
    System.out.println(estufa + " = " + estufa.emKelvin() + " K");

    System.out.println("--- ocultação: decide o tipo da variável");
    Instrumento i = new Microscopio();
    Microscopio m = new Microscopio();
    System.out.println(i.descrever() + " | " + m.descrever());
    System.out.println(i.categoria() + " | " + m.categoria());
    System.out.println(Instrumento.categoria() + " | " + Microscopio.categoria());
}
