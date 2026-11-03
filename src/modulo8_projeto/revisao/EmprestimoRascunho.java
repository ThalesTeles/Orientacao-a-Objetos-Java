package modulo8_projeto.revisao;

import java.util.ArrayList;
import java.util.List;

/**
 * PRIMEIRA VERSÃO (rascunho) do empréstimo, escrita com pressa. Compila e funciona, mas o code review do Guia 20 acha
 * nela seis problemas. A versão revisada está em modulo8_projeto.biblioteca.dominio.Biblioteca e Emprestimo.
 */
public class EmprestimoRascunho {

    public List<String> itens = new ArrayList<>();      // 1) atributo público: qualquer um altera
    public List<Boolean> emprestado = new ArrayList<>(); // 2) duas listas paralelas no lugar de um objeto
    public List<String> tipos = new ArrayList<>();       // 3) o tipo do item é um texto solto

    public boolean emprestar(int i, int dias) {
        if (emprestado.get(i) == true) {                 // 4) comparar boolean com true; i fora da lista estoura
            System.out.println("Já emprestado");         // 5) o domínio imprime e devolve boolean: o erro se perde
            return false;
        }
        emprestado.set(i, true);
        int prazo;
        if (tipos.get(i).equals("LIVRO")) {              // 6) if em cadeia por tipo em vez de polimorfismo
            prazo = 14;
        } else if (tipos.get(i).equals("REVISTA")) {
            prazo = 7;
        } else {
            prazo = 3;
        }
        System.out.println("Prazo: " + prazo + " dias");
        return true;
    }
}
