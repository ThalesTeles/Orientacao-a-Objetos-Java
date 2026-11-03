import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo6_dados_excecoes_io.colecoes.banco.Banco;
import modulo6_dados_excecoes_io.persistencia.conta.ArquivoInvalidoException;
import modulo6_dados_excecoes_io.persistencia.conta.RepositorioDeContas;

// Guia 18, objetivo do guia: carregar as contas ao iniciar e salvar ao sair.
// Comandos (um por linha, lidos do teclado):
//   abrir corrente SALDO TITULAR...        abrir especial SALDO LIMITE TITULAR...
//   depositar NUMERO VALOR                 sacar NUMERO VALOR
//   listar                                 sair
void executar(Banco banco, String comando) {
    String[] p = comando.trim().split("\\s+", 5);
    switch (p[0]) {
        case "abrir" -> {
            if (p[1].equals("corrente")) {
                String titular = comando.trim().split("\\s+", 4)[3];
                banco.abrir(new ContaCorrente(titular, Float.parseFloat(p[2])));
            } else {
                banco.abrir(new ContaEspecial(p[4], Float.parseFloat(p[2]), Float.parseFloat(p[3])));
            }
        }
        case "depositar", "sacar" -> {
            ContaBancaria conta = banco.buscar(Integer.parseInt(p[1]));
            if (conta == null) {
                System.out.println("Conta inexistente: " + p[1]);
            } else if (p[0].equals("depositar")) {
                conta.depositar(Float.parseFloat(p[2]));
            } else {
                conta.sacar(Float.parseFloat(p[2]));
            }
        }
        case "listar" -> {
            for (ContaBancaria conta : banco.listarPorNumero()) {
                System.out.println(conta);
            }
        }
        default -> System.out.println("Comando desconhecido: " + p[0]);
    }
}

void main(String[] args) {
    Path arquivo = Path.of(args.length > 0 ? args[0] : "dados/contas.txt");
    RepositorioDeContas repositorio = new RepositorioDeContas(arquivo);
    Banco banco = new Banco();

    try {
        List<ContaBancaria> lidas = repositorio.carregar();
        for (ContaBancaria conta : lidas) {
            banco.abrir(conta);
        }
        System.out.println(lidas.isEmpty()
            ? "Sem contas salvas: começamos com o banco vazio."
            : lidas.size() + " conta(s) carregada(s) de " + arquivo + ".");
    } catch (ArquivoInvalidoException e) {
        System.out.println("Arquivo de contas inválido: " + e.getMessage());
        System.out.println("O arquivo não será alterado. Corrija-o e execute de novo.");
        return;
    } catch (IOException e) {
        System.out.println("Não foi possível ler " + arquivo + ": " + e);
        return;
    }

    Scanner teclado = new Scanner(System.in);
    while (teclado.hasNextLine()) {
        String comando = teclado.nextLine();
        if (comando.isBlank()) {
            continue;
        }
        if (comando.trim().equals("sair")) {
            break;
        }
        System.out.println("> " + comando.trim());
        try {
            executar(banco, comando);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Comando inválido: " + e.getMessage());
        }
    }

    try {
        repositorio.salvar(banco.listarPorNumero());
        System.out.println(banco.quantidade() + " conta(s) salva(s) em " + arquivo + ".");
    } catch (IOException e) {
        System.out.println("Não foi possível salvar as contas: " + e);
    }
}
