import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;

// Aula 23: classe abstrata + polimorfismo.
void main() {
    // ContaBancaria generica = new ContaBancaria("Ninguém", 0);
    // ^ NÃO compila: ContaBancaria is abstract; cannot be instantiated

    ContaBancaria[] contas = {
        new ContaCorrente("Thales Teles", 500.0f),
        new ContaEspecial("Márcia Ramos", 500.0f, 1000.0f)
    };

    for (ContaBancaria conta : contas) {
        System.out.println(conta);
        conta.sacar(600.0f);          // a versão executada depende do tipo REAL do objeto
        System.out.println();
    }
    System.out.println("Contas criadas: " + ContaBancaria.getTotalContasCriadas());
}
