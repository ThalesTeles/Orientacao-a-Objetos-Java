package modulo8_projeto.biblioteca.dominio;

public class Leitor {

    private final int matricula;
    private final String nome;

    public Leitor(int matricula, String nome) {
        if (matricula <= 0) {
            throw new IllegalArgumentException("Matrícula deve ser positiva: " + matricula);
        }
        if (nome == null || nome.isBlank() || nome.contains(";")) {
            throw new IllegalArgumentException("Nome inválido: " + nome);
        }
        this.matricula = matricula;
        this.nome = nome.strip();
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return matricula + " - " + nome;
    }
}
