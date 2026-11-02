package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

public class CadastroDeEspecie extends Cadastro {

    @Override
    public String salvar() {
        return "CadastroDeEspecie.salvar";
    }

    public String exportar() {
        return "CadastroDeEspecie.exportar";
    }
}
