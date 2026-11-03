import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import modulo6_dados_excecoes_io.colecoes.estoque.Produto;
import modulo6_dados_excecoes_io.colecoes.hash.ChaveContada;
import modulo6_dados_excecoes_io.colecoes.hash.ProdutoMutavel;
import modulo6_dados_excecoes_io.colecoes.hash.ProdutoSemHash;
import modulo6_dados_excecoes_io.colecoes.hash.TabelaHashDidatica;

// Guia 16, etapa 5: o que equals e hashCode têm a ver com HashSet e HashMap.
int hashDeString(String s) {
    int h = 0;
    for (int i = 0; i < s.length(); i++) {
        h = 31 * h + s.charAt(i);
    }
    return h;
}

void main() {
    System.out.println("--- equals sem hashCode");
    List<ProdutoSemHash> lista = new ArrayList<>();
    Set<ProdutoSemHash> conjunto = new HashSet<>();
    lista.add(new ProdutoSemHash(1, "Notebook"));
    conjunto.add(new ProdutoSemHash(1, "Notebook"));
    ProdutoSemHash procurado = new ProdutoSemHash(1, "Notebook");
    System.out.println("List.contains: " + lista.contains(procurado));
    System.out.println("HashSet.contains: " + conjunto.contains(procurado));
    conjunto.add(new ProdutoSemHash(1, "Notebook"));
    System.out.println("HashSet depois de mais um igual: " + conjunto.size() + " elementos");

    System.out.println("--- equals e hashCode juntos");
    Set<Produto> catalogo = new HashSet<>();
    catalogo.add(new Produto(1, "Notebook", 3500.00));
    catalogo.add(new Produto(1, "Notebook (duplicado)", 1.00));
    System.out.println(catalogo.size() + " elemento: " + catalogo);
    System.out.println("hashCode do produto 1: " + new Produto(1, "x", 0).hashCode());

    System.out.println("--- hashCode de String");
    System.out.println("\"eat\" = " + "eat".hashCode() + ", \"tea\" = " + "tea".hashCode());
    System.out.println("pela fórmula: " + hashDeString("eat") + " e " + hashDeString("tea"));
    System.out.println("\"Aa\" = " + "Aa".hashCode() + ", \"BB\" = " + "BB".hashCode()
            + ", equals? " + "Aa".equals("BB"));

    System.out.println("--- tabela de hash em miniatura (5 baldes)");
    TabelaHashDidatica tabela = new TabelaHashDidatica(5);
    for (String especie : new String[] {"Ipê", "Aroeira", "Jatobá", "Cedro", "Angico", "Ipê"}) {
        boolean novo = tabela.adicionar(especie);
        System.out.println(especie + " -> balde " + tabela.indice(especie) + (novo ? "" : " (repetido)"));
    }
    System.out.println(tabela);

    System.out.println("--- custo de contains: List x HashSet");
    List<ChaveContada> emLista = new ArrayList<>();
    Set<ChaveContada> emConjunto = new HashSet<>();
    for (int i = 0; i < 1000; i++) {
        emLista.add(new ChaveContada(i));
        emConjunto.add(new ChaveContada(i));
    }
    ChaveContada.zerar();
    emLista.contains(new ChaveContada(999));
    System.out.println("List: " + ChaveContada.getChamadasEquals() + " chamadas a equals");
    ChaveContada.zerar();
    emConjunto.contains(new ChaveContada(999));
    System.out.println("HashSet: " + ChaveContada.getChamadasHashCode() + " a hashCode e "
            + ChaveContada.getChamadasEquals() + " a equals");

    System.out.println("--- chave mutável");
    Set<ProdutoMutavel> mutaveis = new HashSet<>();
    ProdutoMutavel p = new ProdutoMutavel("Ipê");
    mutaveis.add(p);
    System.out.println("contains antes: " + mutaveis.contains(p));
    p.setNome("Cedro");
    System.out.println("contains depois de mudar o nome: " + mutaveis.contains(p));
    System.out.println("o conjunto continua com " + mutaveis.size() + " elemento: " + mutaveis);
    mutaveis.add(new ProdutoMutavel("Cedro"));
    System.out.println("adicionar outro Cedro: " + mutaveis.size() + " elementos");
}
