package modulo8_projeto.biblioteca.menu;

import java.io.PrintStream;
import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import modulo8_projeto.biblioteca.dominio.Biblioteca;
import modulo8_projeto.biblioteca.dominio.BibliotecaException;
import modulo8_projeto.biblioteca.dominio.Emprestimo;
import modulo8_projeto.biblioteca.dominio.ItemDoAcervo;
import modulo8_projeto.biblioteca.dominio.Leitor;
import modulo8_projeto.biblioteca.dominio.Livro;

/**
 * Interface de terminal. Só lê, chama o domínio e imprime; as regras de negócio ficam em Biblioteca.
 * O relógio e os fluxos de entrada e saída são recebidos prontos, o que permite ensaiar e testar sem digitar.
 */
public class Menu {

    private final Scanner entrada;
    private final PrintStream saida;
    private final Biblioteca biblioteca;
    private final Clock relogio;
    private final boolean eco;

    public Menu(Scanner entrada, PrintStream saida, Biblioteca biblioteca, Clock relogio) {
        this(entrada, saida, biblioteca, relogio, false);
    }

    /** Com {@code eco} verdadeiro, cada linha lida é repetida na saída: serve para ensaiar com entrada roteirizada. */
    public Menu(Scanner entrada, PrintStream saida, Biblioteca biblioteca, Clock relogio, boolean eco) {
        this.entrada = entrada;
        this.saida = saida;
        this.biblioteca = biblioteca;
        this.relogio = relogio;
        this.eco = eco;
    }

    /** Repete até o usuário escolher 0 (ou a entrada acabar). Uma entrada inválida nunca encerra o programa. */
    public void executar() {
        int opcao;
        do {
            mostrarOpcoes();
            opcao = lerInteiro("Opção: ", -1);
            try {
                tratar(opcao);
            } catch (BibliotecaException | IllegalArgumentException e) {
                saida.println("Não foi possível: " + e.getMessage());
            }
        } while (opcao != 0);
        saida.println("Até logo!");
    }

    private void mostrarOpcoes() {
        saida.println();
        saida.println("=== Biblioteca ===");
        saida.println("1) Listar acervo");
        saida.println("2) Emprestar");
        saida.println("3) Devolver");
        saida.println("4) Cadastrar livro");
        saida.println("5) Cadastrar leitor");
        saida.println("6) Empréstimos em atraso");
        saida.println("0) Sair");
    }

    private void tratar(int opcao) throws BibliotecaException {
        LocalDate hoje = LocalDate.now(relogio);
        switch (opcao) {
            case 1 -> listarAcervo();
            case 2 -> {
                Emprestimo e = biblioteca.emprestar(lerInteiro("Código do item: ", 0),
                        lerInteiro("Matrícula do leitor: ", 0), hoje);
                saida.println("Emprestado: " + e.getItem().getTitulo() + " a " + e.getLeitor().getNome()
                        + ". Devolver até " + e.dataPrevista() + ".");
            }
            case 3 -> {
                double multa = biblioteca.devolver(lerInteiro("Código do item: ", 0), hoje);
                saida.println(multa == 0 ? "Devolvido no prazo." : String.format("Devolvido com atraso. Multa: R$ %.2f", multa));
            }
            case 4 -> {
                int codigo = biblioteca.proximoCodigo();
                String titulo = lerTexto("Título: ");
                String autor = lerTexto("Autor: ");
                int ano = lerInteiro("Ano: ", 0);
                biblioteca.adicionar(new Livro(codigo, titulo, ano, autor));
                saida.println("Livro cadastrado com o código " + codigo + ".");
            }
            case 5 -> {
                int matricula = lerInteiro("Matrícula: ", 0);
                biblioteca.adicionar(new Leitor(matricula, lerTexto("Nome: ")));
                saida.println("Leitor cadastrado.");
            }
            case 6 -> listarAtrasos(hoje);
            case 0 -> { }
            default -> saida.println("Opção inexistente: " + opcao);
        }
    }

    private void listarAcervo() {
        List<ItemDoAcervo> itens = biblioteca.listarAcervo();
        if (itens.isEmpty()) {
            saida.println("O acervo está vazio.");
        }
        for (ItemDoAcervo item : itens) {
            saida.println(item + (biblioteca.estaEmprestado(item.getCodigo()) ? "  [emprestado]" : ""));
        }
    }

    private void listarAtrasos(LocalDate hoje) {
        List<Emprestimo> atrasados = biblioteca.emAtraso(hoje);
        if (atrasados.isEmpty()) {
            saida.println("Nenhum empréstimo em atraso.");
        }
        for (Emprestimo e : atrasados) {
            saida.println(String.format("%s com %s: %d dia(s) de atraso, multa R$ %.2f", e.getItem().getTitulo(),
                    e.getLeitor().getNome(), e.diasDeAtraso(hoje), e.multa(hoje)));
        }
    }

    /** Lê um inteiro; texto inválido vira mensagem e nova tentativa. Fim da entrada devolve {@code padraoNoFim}. */
    private int lerInteiro(String pergunta, int padraoNoFim) {
        while (true) {
            String linha;
            try {
                linha = lerLinha(pergunta);
            } catch (NoSuchElementException e) {
                saida.println();
                return padraoNoFim == -1 ? 0 : padraoNoFim;
            }
            try {
                return Integer.parseInt(linha.trim());
            } catch (NumberFormatException e) {
                saida.println("Digite um número inteiro (recebi \"" + linha + "\").");
            }
        }
    }

    private String lerTexto(String pergunta) {
        return lerLinha(pergunta);
    }

    private String lerLinha(String pergunta) {
        saida.print(pergunta);
        String linha = entrada.nextLine();
        if (eco) {
            saida.println(linha);
        }
        return linha;
    }
}
