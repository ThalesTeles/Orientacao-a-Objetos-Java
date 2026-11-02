package modulo4_heranca_polimorfismo.heranca.exercicios;

public class Servidor {

    private final String nome;
    private final String matricula;
    private final float salarioBase;

    public Servidor(String nome, String matricula, float salarioBase) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public float getSalarioBase() {
        return salarioBase;
    }
}
