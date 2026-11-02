package modulo4_heranca_polimorfismo.polimorfismo.despacho;

/** Classe de {@code Chamadas.porSuper}: compara super.metodo() com chamada por objeto. */
public class Cadeia extends Planta {

    @Override
    public String fotossintetizar() {
        return "Cadeia > " + super.fotossintetizar();
    }
}
