import modulo6_dados_excecoes_io.excecoes.conta.BancoException;
import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;

// Guia 17, etapa 6: encadear a causa original ao traduzir uma exceção de baixo nível para uma do domínio.
ContaSegura abrirDeTexto(String linha) throws BancoException {
    String[] campos = linha.split(";");
    try {
        return new ContaSegura(campos[0], Double.parseDouble(campos[1]));
    } catch (NumberFormatException e) {
        throw new BancoException("linha de conta inválida: \"" + linha + "\"", e);
    }
}

void main() {
    try {
        System.out.println(abrirDeTexto("Ana Lima;700.50"));
        System.out.println(abrirDeTexto("Beto Souza;muito"));
    } catch (BancoException e) {
        System.out.println("mensagem: " + e.getMessage());
        System.out.println("causa:    " + e.getCause());
        System.out.println("rastro completo:");
        e.printStackTrace(System.out);
    }
}
