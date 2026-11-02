package modulo4_heranca_polimorfismo.polimorfismo.despacho;

/**
 * Três métodos com o MESMO nome e parâmetros diferentes: sobrecarga.
 * O compilador escolhe pela assinatura, usando o tipo ESTÁTICO do argumento.
 */
public class Impressora {

    public String imprimir(Organismo o) {
        return "imprimir(Organismo)";
    }

    public String imprimir(Planta p) {
        return "imprimir(Planta)";
    }

    public String imprimir(Object o) {
        return "imprimir(Object)";
    }
}
