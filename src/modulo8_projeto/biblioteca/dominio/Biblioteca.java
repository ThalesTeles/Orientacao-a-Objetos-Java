package modulo8_projeto.biblioteca.dominio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/**
 * A coleção principal do sistema: guarda o acervo e os leitores em mapas (busca por chave) e os empréstimos em lista
 * (ordem cronológica). Nenhum método imprime nada: quem imprime é o menu.
 */
public class Biblioteca {

    private final NavigableMap<Integer, ItemDoAcervo> acervo = new TreeMap<>();
    private final Map<Integer, Leitor> leitores = new TreeMap<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();

    /** Próximo código livre: facilita cadastrar sem o usuário inventar números. */
    public int proximoCodigo() {
        return acervo.isEmpty() ? 1 : acervo.lastKey() + 1;
    }

    public void adicionar(ItemDoAcervo item) {
        if (acervo.putIfAbsent(item.getCodigo(), item) != null) {
            throw new IllegalArgumentException("Já existe item com o código " + item.getCodigo());
        }
    }

    public void adicionar(Leitor leitor) {
        if (leitores.putIfAbsent(leitor.getMatricula(), leitor) != null) {
            throw new IllegalArgumentException("Já existe leitor com a matrícula " + leitor.getMatricula());
        }
    }

    public ItemDoAcervo buscarItem(int codigo) throws CadastroInexistenteException {
        ItemDoAcervo item = acervo.get(codigo);
        if (item == null) {
            throw new CadastroInexistenteException("Item", codigo);
        }
        return item;
    }

    public Leitor buscarLeitor(int matricula) throws CadastroInexistenteException {
        Leitor leitor = leitores.get(matricula);
        if (leitor == null) {
            throw new CadastroInexistenteException("Leitor", matricula);
        }
        return leitor;
    }

    public boolean estaEmprestado(int codigo) {
        return emprestimoAberto(codigo) != null;
    }

    public Emprestimo emprestar(int codigo, int matricula, LocalDate hoje) throws BibliotecaException {
        ItemDoAcervo item = buscarItem(codigo);
        Leitor leitor = buscarLeitor(matricula);
        if (estaEmprestado(codigo)) {
            throw new ItemIndisponivelException(item);
        }
        Emprestimo novo = new Emprestimo(item, leitor, hoje);
        emprestimos.add(novo);
        return novo;
    }

    /** Registra a devolução e devolve a multa devida (0,0 se no prazo). */
    public double devolver(int codigo, LocalDate hoje) throws BibliotecaException {
        buscarItem(codigo);
        Emprestimo aberto = emprestimoAberto(codigo);
        if (aberto == null) {
            throw new BibliotecaException("O item " + codigo + " não está emprestado");
        }
        double multa = aberto.multa(hoje);
        aberto.devolver(hoje);
        return multa;
    }

    /** Adiciona um empréstimo já existente (usado ao reconstruir o estado a partir do arquivo). */
    public void restaurar(Emprestimo emprestimo) {
        emprestimos.add(emprestimo);
    }

    /** Acervo em ordem alfabética de título (a ordem natural definida por Comparable). */
    public List<ItemDoAcervo> listarAcervo() {
        List<ItemDoAcervo> lista = new ArrayList<>(acervo.values());
        Collections.sort(lista);
        return lista;
    }

    public List<Emprestimo> emAtraso(LocalDate hoje) {
        List<Emprestimo> atrasados = new ArrayList<>();
        for (Emprestimo e : emprestimos) {
            if (e.estaAberto() && e.diasDeAtraso(hoje) > 0) {
                atrasados.add(e);
            }
        }
        return atrasados;
    }

    public Collection<ItemDoAcervo> itens() {
        return Collections.unmodifiableCollection(acervo.values());
    }

    public Collection<Leitor> leitores() {
        return Collections.unmodifiableCollection(leitores.values());
    }

    public List<Emprestimo> emprestimos() {
        return Collections.unmodifiableList(emprestimos);
    }

    private Emprestimo emprestimoAberto(int codigo) {
        for (Emprestimo e : emprestimos) {
            if (e.estaAberto() && e.getItem().getCodigo() == codigo) {
                return e;
            }
        }
        return null;
    }
}
