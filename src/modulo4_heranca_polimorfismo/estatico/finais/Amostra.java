package modulo4_heranca_polimorfismo.estatico.finais;

/**
 * final em atributo, em parâmetro e em variável local (Guia 11, Etapa 5).
 * codigo e especie são "blank finals": recebem valor uma única vez, no construtor.
 */
public class Amostra {

    private final String codigo;
    public final String especie;
    private double massaEmGramas;

    public Amostra(final String codigo, final String especie, final double massaEmGramas) {
        this.codigo = codigo;
        this.especie = especie;
        this.massaEmGramas = massaEmGramas;
    }

    public void pesarNovamente(final double novaMassa) {
        final double anterior = massaEmGramas;
        massaEmGramas = novaMassa;
        System.out.println(codigo + ": " + anterior + " g -> " + massaEmGramas + " g");
    }

    public String getCodigo() {
        return codigo;
    }

    public double getMassaEmGramas() {
        return massaEmGramas;
    }
}
