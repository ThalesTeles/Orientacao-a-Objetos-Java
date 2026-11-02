package modulo4_heranca_polimorfismo.estatico.metodos;

/**
 * Classe utilitária (Guia 11, Etapa 3): só métodos static, nenhum estado de objeto.
 * O construtor privado impede new Temperatura().
 */
public final class Temperatura {

    private static final double ZERO_ABSOLUTO_EM_CELSIUS = -273.15;

    private Temperatura() {
    }

    public static double celsiusParaKelvin(double celsius) {
        return celsius - ZERO_ABSOLUTO_EM_CELSIUS;
    }

    public static double kelvinParaCelsius(double kelvin) {
        return kelvin + ZERO_ABSOLUTO_EM_CELSIUS;
    }
}
