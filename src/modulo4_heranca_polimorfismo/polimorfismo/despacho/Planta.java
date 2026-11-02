package modulo4_heranca_polimorfismo.polimorfismo.despacho;

/**
 * Filha de Organismo. Sobrescreve descrever() e reproduzir(); "esconde" o
 * campo reino e o método static classificar(); declara um segredo() próprio,
 * que NÃO sobrescreve o da mãe porque private não é herdado.
 */
public class Planta extends Organismo {

    public String reino = "Planta";

    public static String classificar() {
        return "Planta.classificar()";
    }

    @Override
    public String descrever() {
        return "Planta";
    }

    private String segredo() {
        return "segredo de Planta";
    }

    @Override
    public Planta reproduzir() {
        return new Planta();
    }

    public String fotossintetizar() {
        return "Planta faz fotossíntese";
    }
}
