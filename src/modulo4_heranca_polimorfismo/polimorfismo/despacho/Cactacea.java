package modulo4_heranca_polimorfismo.polimorfismo.despacho;

/** Terceiro nível: descrever() reaproveita a versão da mãe com super.descrever(). */
public class Cactacea extends Planta {

    @Override
    public String descrever() {
        return super.descrever() + " > Cactacea";
    }
}
