package modulo3_relacionamentos.herbario;

// Exsicata: amostra de planta prensada e seca, guardada em um herbário.
public class Exsicata {

    private final String codigo;
    private final String especie;
    private int revisoes;

    // protected: o pacote herbario e as subclasses (de qualquer pacote) enxergam
    protected String local;

    public Exsicata(String codigo, String especie, String local) {
        this.codigo = codigo;
        this.especie = especie;
        this.local = local;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getEspecie() {
        return especie;
    }

    public int getRevisoes() {
        return revisoes;
    }

    // sem modificador: só as classes do pacote herbario (a Curadoria) registram revisões
    void registrarRevisao() {
        revisoes++;
    }

    // protected: detalhe de montagem do rótulo, útil às subclasses
    protected String rotulo() {
        return new Etiqueta(codigo, especie).texto();
    }

    public String descrever() {
        return rotulo() + ", " + local + ", revisões: " + revisoes;
    }
}
