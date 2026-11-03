import modulo5_abstracao.conta.ContaCorrente;
import modulo6_dados_excecoes_io.colecoes.banco.Banco;
import modulo6_dados_excecoes_io.colecoes.banco.BancoEmLista;

// Guia 16, etapa 1: buscar uma conta pelo número em uma List examina as contas uma a uma.
void main() {
    BancoEmLista emLista = new BancoEmLista();
    Banco emMapa = new Banco();
    int ultimo = 0;
    for (int i = 0; i < 5000; i++) {
        ContaCorrente conta = new ContaCorrente("Cliente " + i, 100.0f);
        emLista.abrir(conta);
        emMapa.abrir(conta);
        ultimo = conta.getNumero();
    }
    emLista.buscar(1000);
    System.out.println("buscar(1000) na lista: " + emLista.getExaminadas() + " contas examinadas");
    emLista.buscar(ultimo);
    System.out.println("buscar(" + ultimo + ") na lista: " + emLista.getExaminadas() + " contas examinadas no total");
    System.out.println("buscar(" + ultimo + ") no mapa: " + emMapa.buscar(ultimo));
}
