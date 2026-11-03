package modulo8_projeto.exercicios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Exercício resolvido 2 do Guia 20: o PedidoSuspeito depois do code review. */
public class PedidoRevisado {

    /** O tipo deixa de ser um texto solto: o compilador recusa "COMIDA " com espaço ou "comida" sem querer. */
    public enum Categoria {
        COMIDA(0.05), BEBIDA(0.10), OUTROS(0.0);

        private final double acrescimo;

        Categoria(double acrescimo) {
            this.acrescimo = acrescimo;
        }

        double aplicarA(double preco) {
            return preco * (1 + acrescimo);
        }
    }

    private final String cliente;
    private final List<String> itens = new ArrayList<>();
    private double total;

    public PedidoRevisado(String cliente) {
        if (cliente == null || cliente.isBlank()) {
            throw new IllegalArgumentException("Cliente obrigatório");
        }
        this.cliente = cliente;
    }

    public void adicionar(String item, double preco, Categoria categoria) {
        if (preco < 0) {
            throw new IllegalArgumentException("Preço negativo: " + preco);
        }
        itens.add(item);
        total += categoria.aplicarA(preco);
    }

    public String getCliente() {
        return cliente;
    }

    public double getTotal() {
        return total;
    }

    public List<String> getItens() {
        return Collections.unmodifiableList(itens);
    }
}
