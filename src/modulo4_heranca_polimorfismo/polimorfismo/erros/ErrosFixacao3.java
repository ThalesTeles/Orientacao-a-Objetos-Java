import modulo4_heranca_polimorfismo.polimorfismo.despacho.Cactacea;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Organismo;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Planta;

// ERRO INTENCIONAL (Guia 10, fixação 3): os itens (c), (d) e (g) não compilam.
class ErrosFixacao3 {

    void c() {
        String s = (String) new Planta();
    }

    void d() {
        Object x = new Planta();
        x.descrever();
    }

    void g() {
        Organismo o = new Cactacea();
        Planta p = o;
    }
}
