import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaEspecial;
import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaPoupanca;

// Guia 10, Etapa 4: tipo estático (da variável) × tipo dinâmico (do objeto).
void main() {
    ContaBancaria[] contas = {
        new ContaBancaria("Thales Teles", 1001, 500.0f),
        new ContaEspecial("Márcia Ramos", 2002, 500.0f, 1000.0f),
        new ContaPoupanca("Ana Souza", 3003, 500.0f)
    };

    for (ContaBancaria conta : contas) {
        boolean ok = conta.sacar(800.0f);
        System.out.println(conta.getClass().getSimpleName() + " sacar(800): " + ok + " | " + conta);
    }
}
