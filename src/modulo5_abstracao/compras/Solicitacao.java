package modulo5_abstracao.compras;

/**
 * Solicitação de compra. Os itens fazem parte da solicitação (composição):
 * o array de itens pertence ao objeto e os itens não existem fora dela.
 */
public class Solicitacao {

    private static final String ABERTO = "aberto";
    private static final String FECHADO = "fechado";
    private static final String CANCELADO = "cancelado";

    private String status = ABERTO;
    private ItemSolicitacao[] itens;         // multiplicidade 1..* no diagrama
    private int totalItens;

    public Solicitacao(int capacidade) {
        this.itens = new ItemSolicitacao[capacidade];
    }

    public boolean adicionarItem(Produto produto, float quantidade) {
        if (!status.equals(ABERTO) || totalItens == itens.length) {
            return false;
        }
        itens[totalItens] = new ItemSolicitacao(produto, quantidade);   // o todo cria a parte
        totalItens++;
        return true;
    }

    public void comprarItem(int posicao, float precoUnitario, String formaPagamento, String local) {
        itens[posicao].registrarCompra(precoUnitario, formaPagamento, local);
        atualizarStatus();
    }

    /** Regra do enunciado: quando todos os itens são comprados, a solicitação fecha. */
    private void atualizarStatus() {
        if (status.equals(CANCELADO)) {
            return;
        }
        for (int i = 0; i < totalItens; i++) {
            if (!itens[i].foiComprado()) {
                return;
            }
        }
        status = FECHADO;
    }

    public void cancelar() {
        status = CANCELADO;
    }

    public String getStatus() {
        return status;
    }

    public int getTotalItens() {
        return totalItens;
    }

    public ItemSolicitacao getItem(int posicao) {
        return itens[posicao];
    }
}
