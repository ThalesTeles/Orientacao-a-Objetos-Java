package modulo4_heranca_polimorfismo.estatico.metodos;

public class Microscopio extends Instrumento {

    // Não é sobrescrita: é ocultação (hiding).
    public static String categoria() {
        return "instrumento óptico";
    }

    @Override
    public String descrever() {
        return "Microscópio";
    }
}
