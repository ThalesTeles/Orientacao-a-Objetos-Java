import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import modulo6_dados_excecoes_io.colecoes.estoque.Produto;
import modulo6_dados_excecoes_io.persistencia.conta.ArquivoInvalidoException;
import modulo6_dados_excecoes_io.persistencia.exercicios.ArquivoDeProdutos;
import modulo6_dados_excecoes_io.persistencia.exercicios.NotasDaTurma;

// Guia 18: exercícios resolvidos.
void resolvido1() throws IOException, ArquivoInvalidoException {
    System.out.println("=== Resolvido 1: estoque em arquivo");
    Path caminho = Path.of("dados", "produtos.txt");
    ArquivoDeProdutos arquivo = new ArquivoDeProdutos(caminho);
    List<Produto> originais = List.of(
        new Produto(101, "Álcool 70%", 12.5),
        new Produto(102, "Pipeta graduada", 8.9),
        new Produto(103, "Luva (par)", 0.1 + 0.2));
    arquivo.salvar(originais);
    System.out.print(Files.readString(caminho));

    List<Produto> lidos = arquivo.carregar();
    boolean igual = lidos.size() == originais.size();
    for (int i = 0; i < originais.size() && igual; i++) {
        Produto a = originais.get(i);
        Produto b = lidos.get(i);
        igual = a.equals(b) && a.getNome().equals(b.getNome()) && a.getPreco() == b.getPreco();
    }
    System.out.println("ida e volta idêntica (código, nome e preço)? " + igual);
    try {
        arquivo.salvar(List.of(new Produto(104, "Tubo; 10 mL", 1.0)));
    } catch (IllegalArgumentException e) {
        System.out.println("recusado: " + e.getMessage());
    }
    new ArquivoDeProdutos(Path.of("dados", "nao-existe-produtos.txt")).carregar()
        .forEach(p -> System.out.println("não deveria imprimir " + p));
    System.out.println("arquivo inexistente: lista vazia");
}

void resolvido2() throws IOException {
    System.out.println("=== Resolvido 2: opções de abertura e readLine");
    Path p = Path.of("dados", "r2.txt");
    Files.writeString(p, "A\nB\n");
    Files.writeString(p, "C\n", StandardOpenOption.APPEND);
    Files.writeString(p, "D\n");
    Files.writeString(p, "E\n", StandardOpenOption.APPEND);
    try {
        Files.writeString(p, "F\n", StandardOpenOption.CREATE_NEW);
    } catch (FileAlreadyExistsException e) {
        System.out.println("CREATE_NEW: " + e.getClass().getSimpleName());
    }
    System.out.println(Files.readString(p).replace("\n", "|"));

    Files.writeString(p, "linha1\n\nlinha3");
    try (BufferedReader leitor = Files.newBufferedReader(p)) {
        String linha;
        while ((linha = leitor.readLine()) != null) {
            System.out.println("[" + linha + "]");
        }
        System.out.println("readLine() agora: " + leitor.readLine());
    }
}

void resolvido3() throws IOException {
    System.out.println("=== Resolvido 3: tradução do Python");
    Files.writeString(Path.of("dados", "notas-boas.txt"), "Ana;8.5\nBeto;7.0\n\nCaio;9.5\n");
    Files.writeString(Path.of("dados", "notas-ruins.txt"), "Ana;8.5\nBeto;sete\n");
    Files.writeString(Path.of("dados", "notas-incompletas.txt"), "Ana;8.5\nBeto\n");
    Files.writeString(Path.of("dados", "notas-vazias.txt"), "\n\n");
    for (String nome : List.of("notas-boas", "notas-ruins", "notas-incompletas", "notas-vazias", "notas-nao-existe")) {
        System.out.println(nome + " -> " + NotasDaTurma.media(Path.of("dados", nome + ".txt")));
    }
}

void main() throws IOException, ArquivoInvalidoException {
    Files.createDirectories(Path.of("dados"));
    resolvido1();
    resolvido2();
    resolvido3();
}
