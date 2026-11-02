import java.util.ArrayList;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo5_abstracao.conta.Tributavel;

// Guia 15, etapa 6: for-each e polimorfismo dentro da coleção.
void main() {
    List<ContaBancaria> contas = new ArrayList<>();
    contas.add(new ContaCorrente("Thales Teles", 2000.0f));
    contas.add(new ContaEspecial("Márcia Ramos", 150.0f, 1000.0f));
    contas.add(new ContaCorrente("Ana Lima", 700.0f));

    // for-each: lê "para cada conta em contas"; sacar() executa a versão do objeto real
    for (ContaBancaria conta : contas) {
        conta.sacar(500.0f);
    }

    // for com índice: só quando precisamos da posição
    for (int i = 0; i < contas.size(); i++) {
        System.out.println(i + ": " + contas.get(i));
    }

    // Tributavel é uma interface; nem toda ContaBancaria a implementa
    for (ContaBancaria conta : contas) {
        if (conta instanceof Tributavel t) {
            System.out.println(conta.getTitular() + " -> " + t.resumoTributos());
        } else {
            System.out.println(conta.getTitular() + " -> não é tributável");
        }
    }
}
