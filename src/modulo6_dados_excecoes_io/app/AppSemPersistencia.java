import java.util.ArrayList;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;

// Guia 18, "Onde paramos": a lista de contas só existe enquanto o programa roda.
void main() {
    List<ContaBancaria> contas = new ArrayList<>();
    System.out.println("contas ao iniciar: " + contas.size());
    contas.add(new ContaCorrente("Márcia Ramos", 1500.0f));
    contas.add(new ContaCorrente("Ana Lima", 200.0f));
    System.out.println("contas ao terminar: " + contas.size());
}
