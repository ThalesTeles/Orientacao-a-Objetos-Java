package modulo4_heranca_polimorfismo.estatico.finais;

/** Classe final: não pode ter subclasses, como String e Integer (Guia 11, Etapa 5). */
public final class Sigla {

    private final String texto;

    public Sigla(String texto) {
        this.texto = texto.toUpperCase();
    }

    public String getTexto() {
        return texto;
    }
}
