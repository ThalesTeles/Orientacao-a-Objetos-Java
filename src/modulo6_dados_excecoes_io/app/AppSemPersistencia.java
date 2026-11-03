import modulo5_abstracao.conta.ContaCorrente;
import modulo6_dados_excecoes_io.colecoes.banco.Banco;

// Guia 18, "Onde paramos": o banco só existe enquanto o programa roda.
void main() {
    Banco banco = new Banco();
    System.out.println("contas ao iniciar: " + banco.quantidade());
    banco.abrir(new ContaCorrente("Márcia Ramos", 1500.0f));
    banco.abrir(new ContaCorrente("Ana Lima", 200.0f));
    System.out.println("contas ao terminar: " + banco.quantidade());
}
