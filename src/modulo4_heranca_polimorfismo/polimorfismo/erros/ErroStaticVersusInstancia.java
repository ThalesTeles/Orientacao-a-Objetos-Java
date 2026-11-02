import modulo4_heranca_polimorfismo.polimorfismo.despacho.Organismo;

// ERRO INTENCIONAL (Guia 10): um método de instância não pode sobrescrever um método static da mãe.
class Alga extends Organismo {

    public String classificar() {
        return "Alga.classificar()";
    }
}
