package modulo4_heranca_polimorfismo.polimorfismo.despacho;

/**
 * Raiz do estudo do despacho. Reúne os cinco casos do Guia 10: método de
 * instância (despacho dinâmico), campo, método static, método private e
 * método sobrecarregado (estes quatro NÃO são despachados pelo objeto).
 */
public class Organismo {

    public String reino = "Organismo";

    public static String classificar() {
        return "Organismo.classificar()";
    }

    public String descrever() {
        return "Organismo";
    }

    /** Método da mãe que chama métodos de instância: a escolha acontece em cada chamada. */
    public String apresentar() {
        return "[" + descrever() + "|" + segredo() + "]";
    }

    private String segredo() {
        return "segredo de Organismo";
    }

    /** Retorno covariante: a filha pode devolver um tipo mais específico. */
    public Organismo reproduzir() {
        return new Organismo();
    }
}
