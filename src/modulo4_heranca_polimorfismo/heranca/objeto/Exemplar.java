package modulo4_heranca_polimorfismo.heranca.objeto;

import java.util.Objects;

/** Redefine os três métodos de Object: dois exemplares com o mesmo código e a mesma espécie são equivalentes. */
public class Exemplar {

    private final String codigo;
    private final String especie;

    public Exemplar(String codigo, String especie) {
        this.codigo = codigo;
        this.especie = especie;
    }

    @Override
    public String toString() {
        return "Exemplar " + codigo + " (" + especie + ")";
    }

    @Override
    public boolean equals(Object outro) {
        if (this == outro) {
            return true;
        }
        if (outro == null || getClass() != outro.getClass()) {
            return false;
        }
        Exemplar e = (Exemplar) outro;
        return codigo.equals(e.codigo) && especie.equals(e.especie);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo, especie);
    }
}
