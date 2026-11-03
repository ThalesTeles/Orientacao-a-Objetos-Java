package modulo8_projeto.exercicios;

import java.util.ArrayList;
import java.util.List;

/**
 * Exercício resolvido 2 do Guia 20: código que compila e roda, mas que um code review recusaria.
 * Os defeitos estão listados nas respostas do guia; este arquivo não é para ser imitado.
 */
public class PedidoSuspeito {

    public static int contador = 0;           // estado global mutável
    public String cliente;                    // atributo público
    public ArrayList<String> itens = new ArrayList<>();
    public double total;

    public PedidoSuspeito(String c) {
        cliente = c;
        contador = contador + 1;
    }

    public void add(String item, double preco, String tipo) {
        itens.add(item);
        if (tipo == "COMIDA") {                // compara String com ==
            total = total + preco * 1.05;
        } else if (tipo == "BEBIDA") {
            total = total + preco * 1.10;
        } else {
            total = total + preco;
        }
        System.out.println("Adicionado " + item); // o domínio imprime
    }

    public List<String> getItens() {
        return itens;                          // devolve a lista interna
    }
}
