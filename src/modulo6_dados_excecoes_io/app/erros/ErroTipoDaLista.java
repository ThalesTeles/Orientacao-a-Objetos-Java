import java.util.ArrayList;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;

// ERRO INTENCIONAL (Guia 15): o tipo entre < > é verificado em compilação.
void main() {
    List<String> nomes = new ArrayList<>();
    List<ContaBancaria> contas = new ArrayList<>();
    nomes.add(42);
    contas.add("Maria");
}
