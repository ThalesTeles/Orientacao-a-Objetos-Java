import modulo4_heranca_polimorfismo.polimorfismo.despacho.Organismo;

// ERRO INTENCIONAL (Guia 10): segredo() é private em Organismo, então não existe nada para sobrescrever.
class Musgo extends Organismo {

    @Override
    private String segredo() {
        return "segredo de Musgo";
    }
}
