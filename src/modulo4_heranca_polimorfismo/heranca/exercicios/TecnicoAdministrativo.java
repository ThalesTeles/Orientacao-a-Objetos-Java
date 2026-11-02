package modulo4_heranca_polimorfismo.heranca.exercicios;

public class TecnicoAdministrativo extends Servidor {

    private final String setor;

    public TecnicoAdministrativo(String nome, String matricula, float salarioBase, String setor) {
        super(nome, matricula, salarioBase);
        this.setor = setor;
    }

    public String getSetor() {
        return setor;
    }
}
