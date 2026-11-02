package modulo4_heranca_polimorfismo.heranca.objeto;

/** Não declara toString, equals nem hashCode: usa os de Object. */
public class Amostra {

    private final String codigo;

    public Amostra(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}
