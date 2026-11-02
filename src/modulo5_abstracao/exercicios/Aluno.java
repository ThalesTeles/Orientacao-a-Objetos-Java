package modulo5_abstracao.exercicios;

/** Guia 14 (Resolvido 1): ordem natural pela nota, com desempate pelo nome. */
public class Aluno implements Comparable<Aluno> {

    private String nome;
    private float nota;

    public Aluno(String nome, float nota) {
        this.nome = nome;
        this.nota = nota;
    }

    @Override
    public int compareTo(Aluno outro) {
        int porNota = Float.compare(this.nota, outro.nota);
        if (porNota != 0) {
            return porNota;
        }
        return this.nome.compareTo(outro.nome);   // empate de nota: ordem alfabética
    }

    @Override
    public String toString() {
        return nome + " (" + nota + ")";
    }
}
