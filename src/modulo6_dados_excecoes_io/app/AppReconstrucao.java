import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo6_dados_excecoes_io.persistencia.conta.ArquivoInvalidoException;
import modulo6_dados_excecoes_io.persistencia.conta.RepositorioDeContas;

// Guia 18, etapa 5: do arquivo de volta para objetos; cada linha vira o TIPO certo.
void main() throws IOException, ArquivoInvalidoException {
    RepositorioDeContas repositorio = new RepositorioDeContas(Path.of("dados", "reconstrucao.txt"));

    List<ContaBancaria> originais = List.of(
        new ContaCorrente("Márcia Ramos", 1500.0f),
        new ContaEspecial("Ana Lima", 200.0f, 500.0f),
        new ContaCorrente("Beto Souza", 0.0f));
    System.out.println("--- originais");
    for (ContaBancaria conta : originais) {
        System.out.println(conta + " (" + conta.getClass().getSimpleName() + ")");
    }

    repositorio.salvar(originais);

    List<ContaBancaria> lidas = repositorio.carregar();
    System.out.println("--- lidas do arquivo");
    for (ContaBancaria conta : lidas) {
        System.out.println(conta + " (" + conta.getClass().getSimpleName() + ")");
    }

    System.out.println("--- sacar 300 de cada conta lida (a sobrescrita decide)");
    for (ContaBancaria conta : lidas) {
        conta.sacar(300.0f);
    }
}
