package modulo8_projeto.biblioteca.persistencia;

import java.time.LocalDate;
import modulo8_projeto.biblioteca.dominio.Dvd;
import modulo8_projeto.biblioteca.dominio.ItemDoAcervo;
import modulo8_projeto.biblioteca.dominio.Leitor;
import modulo8_projeto.biblioteca.dominio.Livro;
import modulo8_projeto.biblioteca.dominio.Revista;

/**
 * Conversão entre objetos e linhas de texto, campos separados por ';'. Só este tipo conhece o formato.
 * Item: TIPO;codigo;titulo;ano;campo-especifico. Leitor: matricula;nome.
 * Empréstimo: codigo;matricula;retirada;devolucao (devolução vazia = aberto), datas em ISO (aaaa-mm-dd).
 */
final class FormatoDeLinha {

    private FormatoDeLinha() {
    }

    static String paraLinha(ItemDoAcervo item) {
        return String.join(";", item.tipo(), String.valueOf(item.getCodigo()), item.getTitulo(),
                String.valueOf(item.getAno()), campoEspecifico(item));
    }

    private static String campoEspecifico(ItemDoAcervo item) {
        return switch (item) {
            case Livro livro -> livro.getAutor();
            case Revista revista -> String.valueOf(revista.getEdicao());
            case Dvd dvd -> String.valueOf(dvd.getMinutos());
            default -> throw new IllegalArgumentException("Tipo sem formato: " + item.tipo());
        };
    }

    /** @throws IllegalArgumentException se a linha estiver malformada (inclui NumberFormatException). */
    static ItemDoAcervo itemDeLinha(String linha) {
        String[] campos = linha.split(";", -1);
        if (campos.length != 5) {
            throw new IllegalArgumentException("esperados 5 campos, encontrados " + campos.length);
        }
        int codigo = Integer.parseInt(campos[1].trim());
        int ano = Integer.parseInt(campos[3].trim());
        return switch (campos[0].trim()) {
            case "LIVRO" -> new Livro(codigo, campos[2], ano, campos[4]);
            case "REVISTA" -> new Revista(codigo, campos[2], ano, Integer.parseInt(campos[4].trim()));
            case "DVD" -> new Dvd(codigo, campos[2], ano, Integer.parseInt(campos[4].trim()));
            default -> throw new IllegalArgumentException("tipo desconhecido: " + campos[0]);
        };
    }

    static String paraLinha(Leitor leitor) {
        return leitor.getMatricula() + ";" + leitor.getNome();
    }

    static Leitor leitorDeLinha(String linha) {
        String[] campos = linha.split(";", -1);
        if (campos.length != 2) {
            throw new IllegalArgumentException("esperados 2 campos, encontrados " + campos.length);
        }
        return new Leitor(Integer.parseInt(campos[0].trim()), campos[1]);
    }

    /** Campos de um empréstimo, ainda sem resolver item e leitor (quem resolve é o repositório). */
    record LinhaDeEmprestimo(int codigo, int matricula, LocalDate retirada, LocalDate devolucao) {
    }

    static String paraLinha(int codigo, int matricula, LocalDate retirada, LocalDate devolucao) {
        return codigo + ";" + matricula + ";" + retirada + ";" + (devolucao == null ? "" : devolucao);
    }

    static LinhaDeEmprestimo emprestimoDeLinha(String linha) {
        String[] campos = linha.split(";", -1);
        if (campos.length != 4) {
            throw new IllegalArgumentException("esperados 4 campos, encontrados " + campos.length);
        }
        try {
            LocalDate devolucao = campos[3].isBlank() ? null : LocalDate.parse(campos[3].trim());
            return new LinhaDeEmprestimo(Integer.parseInt(campos[0].trim()), Integer.parseInt(campos[1].trim()),
                    LocalDate.parse(campos[2].trim()), devolucao);
        } catch (java.time.format.DateTimeParseException e) {
            throw new IllegalArgumentException("data inválida: " + e.getParsedString());
        }
    }
}
