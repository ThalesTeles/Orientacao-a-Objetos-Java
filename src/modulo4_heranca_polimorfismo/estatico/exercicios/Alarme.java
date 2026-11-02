package modulo4_heranca_polimorfismo.estatico.exercicios;

public class Alarme {

    public static String pelaConstante(double ph) {
        return ph > Parametros.LIMITE_DE_PH ? "dispara" : "silêncio";
    }

    public static String pelaLeitura(double ph) {
        return ph > Parametros.LIMITE_LIDO ? "dispara" : "silêncio";
    }
}
