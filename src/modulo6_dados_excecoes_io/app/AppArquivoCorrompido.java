import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import modulo6_dados_excecoes_io.persistencia.conta.ArquivoInvalidoException;
import modulo6_dados_excecoes_io.persistencia.conta.RepositorioDeContas;

// Guia 18, etapa 5: o que acontece quando o conteúdo não segue o formato.
void tentar(String rotulo, String conteudo) throws IOException {
    Path arquivo = Path.of("dados", "corrompido.txt");
    Files.writeString(arquivo, conteudo);
    try {
        int quantas = new RepositorioDeContas(arquivo).carregar().size();
        System.out.println(rotulo + ": " + quantas + " conta(s) lida(s)");
    } catch (ArquivoInvalidoException e) {
        System.out.println(rotulo + ":");
        System.out.println("  mensagem: " + e.getMessage());
        System.out.println("  linha:    " + e.getNumeroDaLinha());
        System.out.println("  causa:    " + e.getCause().getClass().getName());
    }
}

void main() throws IOException {
    Files.createDirectories(Path.of("dados"));
    tentar("tipo desconhecido", "CORRENTE;Márcia Ramos;1500.0\nPOUPANCA;Caio Reis;50.0\n");
    tentar("número com vírgula", "CORRENTE;Márcia Ramos;1500,50\n");
    tentar("campo faltando", "CORRENTE;Márcia Ramos;1500.0\nESPECIAL;Ana Lima;200.0\n");
    tentar("titular vazio", "CORRENTE;;10.0\n");
    tentar("arquivo válido, com linha em branco", "CORRENTE;Márcia Ramos;1500.0\n\nESPECIAL;Ana Lima;200.0;500.0\n");
}
