package modulo4_heranca_polimorfismo.estatico.exercicios;

/** Fixação 8 (Guia 11): resposta da refatoração; só o que depende do objeto continua de instância. */
public class Medidas {

    private static final double MAXIMO_EM_ML = 5000;
    private static int criadas;

    private final double volumeEmMl;

    public Medidas(double volumeEmMl) {
        this.volumeEmMl = volumeEmMl;
        criadas++;
    }

    public double emLitros() {
        return volumeEmMl / 1000;
    }

    public static double mlParaL(double ml) {
        return ml / 1000;
    }

    public static boolean volumeValido(double ml) {
        return ml > 0 && ml <= MAXIMO_EM_ML;
    }

    public String rotulo() {
        return "Frasco de " + volumeEmMl + " mL";
    }

    public static int totalCriadas() {
        return criadas;
    }
}
