package modulo4_heranca_polimorfismo.estatico.finais;

/** Método final: o passo a passo é fixo, só o conteúdo de cada passo varia (Guia 11, Etapa 5). */
public class Protocolo {

    public final String executar() {
        return preparar() + " > " + medir() + " > " + descartar();
    }

    protected String preparar() {
        return "preparar";
    }

    protected String medir() {
        return "medir";
    }

    protected String descartar() {
        return "descartar";
    }
}
