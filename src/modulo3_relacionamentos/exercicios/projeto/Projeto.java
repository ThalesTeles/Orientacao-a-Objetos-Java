package modulo3_relacionamentos.exercicios.projeto;

// Pesquisadores: agregação (chegam prontos, existem fora do projeto, podem estar em vários).
// Etapas: composição (o projeto as cria e não as entrega).
public class Projeto {

    private final String titulo;
    private final Pesquisador[] equipe = new Pesquisador[5];
    private int membros = 0;
    private final Etapa[] cronograma = new Etapa[10];
    private int etapas = 0;

    public Projeto(String titulo) {
        this.titulo = titulo;
    }

    public boolean adicionarPesquisador(Pesquisador pesquisador) {
        if (this.membros == this.equipe.length) {
            return false;
        }
        this.equipe[this.membros] = pesquisador;
        this.membros++;
        return true;
    }

    public boolean planejarEtapa(String descricao, int semanas) {
        if (this.etapas == this.cronograma.length) {
            return false;
        }
        this.cronograma[this.etapas] = new Etapa(descricao, semanas);
        this.etapas++;
        return true;
    }

    public int duracaoTotal() {
        int total = 0;
        for (int i = 0; i < this.etapas; i++) {
            total += this.cronograma[i].getSemanas();
        }
        return total;
    }

    public void resumir() {
        System.out.println("Projeto: " + this.titulo);
        for (int i = 0; i < this.membros; i++) {
            System.out.println("  pesquisador: " + this.equipe[i].getNome());
        }
        for (int i = 0; i < this.etapas; i++) {
            System.out.println("  etapa: " + this.cronograma[i].getDescricao()
                    + " (" + this.cronograma[i].getSemanas() + " semanas)");
        }
        System.out.println("  duração total: " + this.duracaoTotal() + " semanas");
    }
}
