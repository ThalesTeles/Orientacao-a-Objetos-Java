package aula_26.exercicio_2;

public abstract class Amostra {

    private final String codigo;
    private String classificacao;
    private float massa;

    public Amostra(String codigo, float massa) {
        this.codigo = codigo;
        this.setMassa(massa);
    }

    protected abstract void classificar();

    public String registro(){
        return String.format("%s (%.2f g): %s", this.getCodigo(), this.getMassa(), this.getClassificacao());
    }

    public String getCodigo() {
        return codigo;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public float getMassa() {
        return massa;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }

    public void setMassa(float massa) {
        if (massa > 0){
            this.massa = massa;
        } else {
            System.out.println("A massa não pode ser negativa");
        }
    }

}
