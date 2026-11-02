package modulo4_heranca_polimorfismo.estatico.finais;

public class ProtocoloDeCampo extends Protocolo {

    @Override
    protected String preparar() {
        return "calibrar GPS";
    }

    @Override
    protected String medir() {
        return "medir pH em campo";
    }
}
