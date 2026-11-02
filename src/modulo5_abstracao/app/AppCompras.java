import modulo5_abstracao.compras.ItemSolicitacao;
import modulo5_abstracao.compras.Produto;
import modulo5_abstracao.compras.Solicitacao;

// Guia extra de UML: do diagrama de classes ao código (exercício de compras do Álvaro).
void main() {
    Produto cimento = new Produto("Cimento", "Saco de cimento CP-II", "kg", 50.0f);
    Produto fio = new Produto("Fio 2,5 mm", "Rolo de fio flexível", "m", 100.0f);

    Solicitacao pedido = new Solicitacao(5);
    pedido.adicionarItem(cimento, 10);
    pedido.adicionarItem(fio, 2);
    System.out.println("Status: " + pedido.getStatus());

    pedido.comprarItem(0, 38.9f, "dinheiro", "Depósito Central");
    System.out.println("Status: " + pedido.getStatus());   // ainda aberto: falta um item

    pedido.comprarItem(1, 210.0f, "cartão", "Casa Elétrica");
    System.out.println("Status: " + pedido.getStatus());   // todos comprados: fechado

    for (int i = 0; i < pedido.getTotalItens(); i++) {
        ItemSolicitacao item = pedido.getItem(i);
        System.out.println(item);
    }
}
