package modulo5_abstracao.compras;

/**
 * Um item de uma solicitação de compra: o produto desejado e a quantidade.
 * Navegabilidade ItemSolicitacao -> Produto: o item guarda a referência ao produto.
 */
public class ItemSolicitacao {

    private Produto produto;                 // associação com Produto (multiplicidade 1)
    private float quantidade;
    private float precoUnitario;             // 0 enquanto o item não foi comprado
    private String formaPagamento;
    private String localCompra;

    public ItemSolicitacao(Produto produto, float quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public void registrarCompra(float precoUnitario, String formaPagamento, String localCompra) {
        this.precoUnitario = precoUnitario;
        this.formaPagamento = formaPagamento;
        this.localCompra = localCompra;
    }

    public boolean foiComprado() {
        return precoUnitario > 0;
    }

    public float getSubtotal() {
        return quantidade * precoUnitario;
    }

    public Produto getProduto() {
        return produto;
    }

    public float getQuantidade() {
        return quantidade;
    }

    @Override
    public String toString() {
        String situacao = foiComprado()
                ? String.format("R$ %.2f em %s (%s)", precoUnitario, localCompra, formaPagamento)
                : "a comprar";
        return quantidade + " x " + produto.getNome() + ": " + situacao;
    }
}
