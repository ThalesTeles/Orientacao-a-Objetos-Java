package aula_26.exercicio_2;

public class Solo extends Amostra{

    private float ph;

    public Solo(String codigo, float massa, float ph) {
        super(codigo, massa);
        this.ph = ph;
        this.classificar();
    }

    @Override
    protected void classificar() {
        if (this.ph < 6){
            setClassificacao("ácido");;
        } else if (this.ph > 7.5) {
            setClassificacao("alcalino");
        } else {
            setClassificacao("adequado");
        }
    }
}
