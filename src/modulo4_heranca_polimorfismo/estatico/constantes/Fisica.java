package modulo4_heranca_polimorfismo.estatico.constantes;

/** Constantes físicas e um método que as usa (Guia 11, Etapa 4). */
public final class Fisica {

    /** Número de Avogadro, em mol^-1. */
    public static final double AVOGADRO = 6.02214076e23;

    /** Constante universal dos gases, em J/(mol·K). */
    public static final double CONSTANTE_DOS_GASES = 8.314462618;

    /** Expressão constante: o compilador calcula 24 * 60 e guarda 1440. */
    public static final int MINUTOS_POR_DIA = 24 * 60;

    public static final String UNIDADE_DE_MASSA_MOLAR = "g/mol";

    private Fisica() {
    }

    /** Pressão em pascal de n mols de gás ideal a T kelvin em V metros cúbicos: P = nRT/V. */
    public static double pressao(double mols, double kelvin, double volumeEmM3) {
        return mols * CONSTANTE_DOS_GASES * kelvin / volumeEmM3;
    }

    /** Quantidade de moléculas em n mols. */
    public static double moleculas(double mols) {
        return mols * AVOGADRO;
    }
}
