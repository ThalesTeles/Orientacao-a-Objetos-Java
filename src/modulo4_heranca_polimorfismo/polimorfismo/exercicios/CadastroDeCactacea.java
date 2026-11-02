package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

public class CadastroDeCactacea extends CadastroDeEspecie {

    @Override
    public String abrir() {
        return "CadastroDeCactacea.abrir";
    }

    @Override
    public String fechar() {
        return super.fechar() + "+CadastroDeCactacea.fechar";
    }
}
