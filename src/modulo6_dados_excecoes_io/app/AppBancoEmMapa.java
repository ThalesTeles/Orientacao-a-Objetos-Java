import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo6_dados_excecoes_io.colecoes.banco.Banco;

// Guia 16, objetivo do guia: um banco que acha a conta pelo número (Map), recusa número repetido
// e lista as contas em ordem de número (TreeMap).
void main() {
    Banco banco = new Banco();
    ContaBancaria thales = new ContaCorrente("Thales Teles", 2000.0f);
    ContaBancaria marcia = new ContaEspecial("Márcia Ramos", 150.0f, 1000.0f);
    ContaBancaria ana = new ContaCorrente("Ana Lima", 700.0f);
    banco.abrir(ana);
    banco.abrir(thales);
    banco.abrir(marcia);
    System.out.println("abrir de novo a conta de Ana: " + banco.abrir(ana));

    ContaBancaria achada = banco.buscar(1001);
    System.out.println("buscar(1001): " + achada.getTitular());
    achada.sacar(500.0f);
    System.out.println("buscar(9999): " + banco.buscar(9999));

    banco.encerrar(1000);
    System.out.println(banco.quantidade() + " contas:");
    for (ContaBancaria conta : banco.listarPorNumero()) {
        System.out.println(conta);
    }
}
