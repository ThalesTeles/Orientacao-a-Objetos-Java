package modulo8_projeto.biblioteca.dominio;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Um empréstimo liga um item a um leitor em uma data; fica aberto até a devolução. */
public class Emprestimo {

    private final ItemDoAcervo item;
    private final Leitor leitor;
    private final LocalDate retirada;
    private LocalDate devolucao; // null enquanto o empréstimo está aberto

    public Emprestimo(ItemDoAcervo item, Leitor leitor, LocalDate retirada) {
        this(item, leitor, retirada, null);
    }

    public Emprestimo(ItemDoAcervo item, Leitor leitor, LocalDate retirada, LocalDate devolucao) {
        this.item = item;
        this.leitor = leitor;
        this.retirada = retirada;
        this.devolucao = devolucao;
    }

    public ItemDoAcervo getItem() {
        return item;
    }

    public Leitor getLeitor() {
        return leitor;
    }

    public LocalDate getRetirada() {
        return retirada;
    }

    public LocalDate getDevolucao() {
        return devolucao;
    }

    public boolean estaAberto() {
        return devolucao == null;
    }

    public LocalDate dataPrevista() {
        return retirada.plusDays(item.prazoEmDias());
    }

    /** Dias além da data prevista, contados até a devolução ou, se aberto, até {@code hoje}. */
    public long diasDeAtraso(LocalDate hoje) {
        LocalDate fim = estaAberto() ? hoje : devolucao;
        return Math.max(0, ChronoUnit.DAYS.between(dataPrevista(), fim));
    }

    public double multa(LocalDate hoje) {
        return item.multa(diasDeAtraso(hoje));
    }

    void devolver(LocalDate data) {
        this.devolucao = data;
    }
}
