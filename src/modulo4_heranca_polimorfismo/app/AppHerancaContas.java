import modulo4_heranca_polimorfismo.heranca.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.heranca.conta.ContaEspecial;

void main() {
    ContaEspecial especial = new ContaEspecial("Márcia Ramos", 2002, 500.0f, 1000.0f);

    // Membros herdados de ContaBancaria, usados como se fossem da ContaEspecial
    especial.depositar(200.0f);
    System.out.println(especial.getTitular() + " | conta " + especial.getNumero()
            + " | saldo R$ " + especial.getSaldo());

    // Membro novo, só da subclasse
    System.out.println("Limite de crédito: R$ " + especial.getLimiteCredito());

    // Uma ContaEspecial é uma ContaBancaria
    ContaBancaria comoConta = especial;
    System.out.println(comoConta.getTitular());
    System.out.println(especial instanceof ContaBancaria);

    // O inverso não vale: nem toda ContaBancaria é uma ContaEspecial
    ContaBancaria simples = new ContaBancaria("Thales Teles", 1001, 100.0f);
    System.out.println(simples instanceof ContaEspecial);
}
