import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo6_dados_excecoes_io.persistencia.conta.RepositorioDeContas;
import modulo6_dados_excecoes_io.persistencia.conta.RepositorioIngenuo;

// Guia 18, etapa 6: salvar por cima do arquivo definitivo perde dados quando algo falha no meio.
void mostrar(String rotulo, Path arquivo) throws IOException {
    List<String> linhas = Files.readAllLines(arquivo);
    System.out.println(rotulo + " (" + linhas.size() + " linha(s)):");
    for (String linha : linhas) {
        System.out.println("  " + linha);
    }
}

void main() throws IOException {
    Path arquivo = Path.of("dados", "ingenuo.txt");
    Files.createDirectories(arquivo.getParent());
    RepositorioDeContas seguro = new RepositorioDeContas(arquivo);

    List<ContaBancaria> boas = List.of(
        new ContaCorrente("Márcia Ramos", 1500.0f),
        new ContaCorrente("Ana Lima", 200.0f),
        new ContaCorrente("Beto Souza", 0.0f));
    List<ContaBancaria> comDefeito = List.of(
        new ContaCorrente("Bia Dias", 10.0f),
        new ContaCorrente("Caio;Reis", 20.0f));

    seguro.salvar(boas);
    mostrar("arquivo inicial", arquivo);

    try {
        new RepositorioIngenuo(arquivo).salvar(comDefeito);
    } catch (IllegalArgumentException e) {
        System.out.println("salvar ingênuo falhou: " + e.getMessage());
    }
    mostrar("depois do salvar ingênuo", arquivo);

    seguro.salvar(boas);
    try {
        seguro.salvar(comDefeito);
    } catch (IllegalArgumentException e) {
        System.out.println("salvar seguro falhou: " + e.getMessage());
    }
    mostrar("depois do salvar seguro", arquivo);
    System.out.println("sobrou arquivo temporário? " + Files.exists(Path.of("dados", "ingenuo.txt.tmp")));
}
