import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;

// Guia 15, etapa 5: declarar pela interface (List) e instanciar a classe (ArrayList).
float somarSaldos(List<ContaBancaria> contas) {          // aceita QUALQUER List
    float total = 0;
    for (ContaBancaria conta : contas) {
        total += conta.getSaldo();
    }
    return total;
}

void main() {
    List<ContaBancaria> contas = new ArrayList<>();      // tipo da variável: interface; objeto: classe
    contas.add(new ContaCorrente("Thales Teles", 2000.0f));
    contas.add(new ContaEspecial("Márcia Ramos", 150.0f, 1000.0f));
    System.out.println("Total: " + somarSaldos(contas));

    // Trocar a implementação muda UMA linha; o resto do código continua igual.
    List<ContaBancaria> outras = new LinkedList<>();
    outras.add(new ContaCorrente("Ana Lima", 700.0f));
    System.out.println("Total: " + somarSaldos(outras));

    // O que a interface mostra é só o contrato de List:
    System.out.println(contas.getClass().getSimpleName() + " / " + outras.getClass().getSimpleName());
    System.out.println(contas instanceof List);
    System.out.println(contas instanceof ArrayList);

    // List.of devolve uma lista imutável
    List<String> fixa = List.of("a", "b");
    System.out.println(fixa);
}
