package modulo4_heranca_polimorfismo.estatico.finais;

/** Atributo final de tipo mutável: a referência é fixa, o objeto não (Guia 11, Etapa 5). */
public class Registro {

    public final StringBuilder anotacoes = new StringBuilder();
    private final String responsavel;

    public Registro(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getResponsavel() {
        return responsavel;
    }
}
