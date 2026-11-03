import modulo8_projeto.exercicios.PedidoRevisado;
import modulo8_projeto.exercicios.PedidoRevisado.Categoria;
import modulo8_projeto.exercicios.PedidoSuspeito;

// Guia 20: exercício resolvido 2. O mesmo pedido, na versão suspeita e na revisada.
void main() {
    PedidoSuspeito antes = new PedidoSuspeito("Márcia");
    antes.add("Café", 10.0, "BEBIDA");
    antes.add("Pão", 4.0, "COMIDA".toLowerCase().toUpperCase()); // "COMIDA" montada em tempo de execução
    antes.add("Pão", 4.0, new String("COMIDA"));                 // outro objeto String, mesmo conteúdo
    System.out.printf("Antes:  total R$ %.2f%n", antes.total);

    PedidoRevisado depois = new PedidoRevisado("Márcia");
    depois.adicionar("Café", 10.0, Categoria.BEBIDA);
    depois.adicionar("Pão", 4.0, Categoria.COMIDA);
    depois.adicionar("Pão", 4.0, Categoria.COMIDA);
    System.out.printf("Depois: total R$ %.2f%n", depois.getTotal());
}
