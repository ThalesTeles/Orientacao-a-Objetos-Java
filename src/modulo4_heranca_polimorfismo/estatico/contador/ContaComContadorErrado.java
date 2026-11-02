package modulo4_heranca_polimorfismo.estatico.contador;

/**
 * Tentativa ingênua (Guia 11, Etapa 1): o "contador" é um atributo de instância,
 * então cada objeto carrega a sua própria cópia, que começa em zero.
 */
public class ContaComContadorErrado {

    private int quantidade;
    private final String titular;

    public ContaComContadorErrado(String titular) {
        this.titular = titular;
        quantidade++;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public String getTitular() {
        return titular;
    }
}
