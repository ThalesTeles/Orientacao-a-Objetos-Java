package modulo3_relacionamentos.herbario;

// Cópia de uma exsicata enviada a outro herbário. O construtor é protected:
// só o pacote herbario e as subclasses (via super) podem criar uma Duplicata.
public class Duplicata {

    private final String origem;

    protected Duplicata(String origem) {
        this.origem = origem;
    }

    public String getOrigem() {
        return origem;
    }
}
