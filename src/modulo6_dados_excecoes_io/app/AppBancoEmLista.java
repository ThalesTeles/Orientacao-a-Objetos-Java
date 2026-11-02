import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;

// Guia 15, objetivo do guia: uma lista de contas de tipos diferentes, declarada pela interface,
// percorrida com for-each (polimorfismo), filtrada com removeIf e ordenada com Collections.sort.
void main() {
    List<ContaBancaria> contas = new ArrayList<>();
    contas.add(new ContaCorrente("Thales Teles", 2000.0f));
    contas.add(new ContaEspecial("Márcia Ramos", 150.0f, 1000.0f));
    contas.add(new ContaCorrente("Ana Lima", 700.0f));
    contas.add(new ContaCorrente("Beto Sá", 40.0f));

    for (ContaBancaria conta : contas) {
        conta.sacar(100.0f);
    }

    contas.removeIf(conta -> conta.getSaldo() < 100);
    Collections.sort(contas);
    System.out.println(contas.size() + " contas:");
    for (ContaBancaria conta : contas) {
        System.out.println(conta);
    }
}
