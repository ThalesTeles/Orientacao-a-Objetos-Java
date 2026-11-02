import java.util.ArrayList;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;

// Guia 15, etapa 3: genéricos no nível de uso. O tipo entre < > é verificado na COMPILAÇÃO.
void main() {
    List<ContaBancaria> contas = new ArrayList<>();      // <> (losango): o compilador deduz ContaBancaria
    contas.add(new ContaCorrente("Thales Teles", 2000.0f));
    contas.add(new ContaEspecial("Márcia Ramos", 150.0f, 1000.0f));

    ContaBancaria primeira = contas.get(0);              // sem conversão: o tipo já é ContaBancaria
    System.out.println(primeira.getTitular());

    List<String> nomes = new ArrayList<>();
    nomes.add("Ana");
    nomes.add("Beto");
    String ultimo = nomes.get(nomes.size() - 1);
    System.out.println(ultimo + " (" + ultimo.length() + " letras)");

    // Em Python, a lista aceita qualquer coisa. Em Java, List<String> só aceita String;
    // as linhas abaixo não compilam (veja app/erros/ErroTipoDaLista.java):
    //   nomes.add(42);
    //   contas.add("Maria");
}
