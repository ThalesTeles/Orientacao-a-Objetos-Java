import java.io.BufferedReader;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AccessDeniedException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo6_dados_excecoes_io.persistencia.conta.ArquivoInvalidoException;
import modulo6_dados_excecoes_io.persistencia.conta.RepositorioDeContas;
import modulo6_dados_excecoes_io.persistencia.exercicios.LeitorDeNotas;
import modulo6_dados_excecoes_io.persistencia.exercicios.LeitorDeNotasRuim;
import modulo6_dados_excecoes_io.persistencia.exercicios.ResumoDeTemperaturas;

// Guia 18: exercícios de fixação (confere as respostas do Apêndice B).
void fixacao1() {
    System.out.println("=== Fixação 1: classificação");
    List<Class<? extends Throwable>> tipos = List.of(IOException.class, FileNotFoundException.class,
        NoSuchFileException.class, FileAlreadyExistsException.class, AccessDeniedException.class,
        MalformedInputException.class, EOFException.class, UncheckedIOException.class, NumberFormatException.class);
    for (Class<? extends Throwable> tipo : tipos) {
        boolean ehIo = IOException.class.isAssignableFrom(tipo);
        boolean naoVerificada = RuntimeException.class.isAssignableFrom(tipo);
        System.out.println(tipo.getSimpleName() + ": " + (naoVerificada ? "não verificada" : "verificada")
            + (ehIo ? ", é IOException" : ", não é IOException"));
    }
}

void fixacao2() throws IOException {
    System.out.println("=== Fixação 2: o que ocorre");
    try {
        Files.readString(Path.of("dados", "nao-existe.txt"));
    } catch (NoSuchFileException e) {
        System.out.println("(b) " + e);
    }
    System.out.println("(c) " + "a;b;;".split(";").length + " e " + "a;b;;".split(";", -1).length);
    System.out.println("(d) " + "1|2|3".split("|").length);
    System.out.println("(e) " + Double.parseDouble("1e3"));
    try {
        Double.parseDouble("100,50");
    } catch (NumberFormatException e) {
        System.out.println("(e) " + e.getMessage());
    }
}

void fixacao3() throws IOException {
    System.out.println("=== Fixação 3: teste de mesa");
    Path p = Path.of("dados", "mesa.txt");
    Files.writeString(p, "1\n2\n3\n");
    Files.writeString(p, "4\n", StandardOpenOption.APPEND);
    try (BufferedReader leitor = Files.newBufferedReader(p)) {
        int soma = 0;
        String linha;
        while ((linha = leitor.readLine()) != null) {
            int n = Integer.parseInt(linha);
            if (n % 2 == 0) {
                soma += n;
            }
            System.out.println(n + " " + soma);
        }
    }
    Files.writeString(p, "5\n");
    System.out.println(Files.readAllLines(p).size());
}

void fixacao4() throws IOException {
    System.out.println("=== Fixação 4: LeitorDeNotas");
    Path p = Path.of("dados", "notas4.txt");
    Files.writeString(p, "Ana;7.5\nBeto;8.0\nCaio;6.0\n");
    System.out.println("ruim:      " + new LeitorDeNotasRuim().somar(p.toString()));
    System.out.println("corrigido: " + new LeitorDeNotas().somar(p));
    Files.writeString(p, "Ana;7.5\nBeto\n");
    try {
        new LeitorDeNotas().somar(p);
    } catch (IllegalArgumentException e) {
        System.out.println("corrigido, linha ruim: " + e.getMessage());
    }
}

void fixacao5() throws IOException {
    System.out.println("=== Fixação 5: bytes");
    List<String> linhas = List.of("CORRENTE;Márcia Ramos;1500.0", "ESPECIAL;Ana Lima;-100.0;500.0", "CORRENTE;José Nunes;0.0");
    int total = 0;
    for (String linha : linhas) {
        int bytes = linha.getBytes(StandardCharsets.UTF_8).length;
        System.out.println(linha.length() + " caracteres, " + bytes + " bytes: " + linha);
        total += bytes;
    }
    Path p = Path.of("dados", "bytes.txt");
    Files.write(p, linhas);
    System.out.println("UTF-8 com \\n:    esperado " + (total + 3) + ", Files.size = " + Files.size(p));
    Files.write(p, linhas, StandardCharsets.ISO_8859_1);
    System.out.println("ISO-8859-1:     Files.size = " + Files.size(p));
    Files.writeString(p, String.join("\r\n", linhas) + "\r\n");
    System.out.println("UTF-8 com \\r\\n: Files.size = " + Files.size(p));
}

void fixacao6() throws IOException {
    System.out.println("=== Fixação 6: temperaturas");
    Path p = Path.of("dados", "temperaturas.txt");
    Files.writeString(p, """
        # estufa 3
        01/11;22.5
        02/11;24.0

        03/11;abc
        04/11;23.1;x
        05/11;21.0
        """);
    System.out.println(ResumoDeTemperaturas.resumo(p));
}

void fixacao8() throws IOException, ArquivoInvalidoException {
    System.out.println("=== Fixação 8: \\r\\n");
    Path p = Path.of("dados", "windows.txt");
    Files.writeString(p, "Ana\r\n42\r\n");
    String[] porNovaLinha = Files.readString(p).split("\n");
    System.out.println("split(\"\\n\"): " + porNovaLinha.length + " partes; primeira igual a \"Ana\"? " + porNovaLinha[0].equals("Ana"));
    System.out.println("primeira tem " + porNovaLinha[0].length() + " caracteres");
    try {
        Integer.parseInt(porNovaLinha[1]);
    } catch (NumberFormatException e) {
        System.out.println("parseInt: " + e.getMessage().replace("\r", "\\r"));
    }
    System.out.println("readAllLines: " + Files.readAllLines(p));
    Files.writeString(p, "CORRENTE;Márcia Ramos;1500.0\r\nESPECIAL;Ana Lima;200.0;500.0\r\n");
    List<ContaBancaria> contas = new RepositorioDeContas(p).carregar();
    System.out.println("RepositorioDeContas leu " + contas.size() + " contas do arquivo com \\r\\n");
}

void main() throws IOException, ArquivoInvalidoException {
    Files.createDirectories(Path.of("dados"));
    fixacao1();
    fixacao2();
    fixacao3();
    fixacao4();
    fixacao5();
    fixacao6();
    fixacao8();
}
