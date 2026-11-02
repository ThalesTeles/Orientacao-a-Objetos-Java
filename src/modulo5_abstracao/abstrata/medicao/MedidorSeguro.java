package modulo5_abstracao.abstrata.medicao;

/**
 * Versão corrigida: o construtor só inicializa o que é dele. Quem usa o objeto é que
 * chama descrever(), depois de a construção terminar.
 */
public abstract class MedidorSeguro {

    private final String codigo;

    protected MedidorSeguro(String codigo) {
        this.codigo = codigo;
    }

    public abstract String descrever();

    public String getCodigo() {
        return codigo;
    }
}
