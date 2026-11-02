import modulo4_heranca_polimorfismo.polimorfismo.despacho.Cactacea;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Impressora;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Organismo;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Planta;

// Guia 10, Etapa 5: o que o objeto decide (método de instância) e o que a variável decide (o resto).
// Chamar um método static por uma variável é permitido, mas é exatamente o que o exemplo quer mostrar.
@SuppressWarnings("static")
void main() {
    Organismo o = new Planta();
    Planta p = (Planta) o;

    System.out.println("--- método de instância: decide o OBJETO");
    System.out.println(o.descrever());
    System.out.println(new Cactacea().descrever());
    System.out.println(o.apresentar());

    System.out.println("--- campo: decide o TIPO DA VARIÁVEL");
    System.out.println(o.reino + " | " + p.reino);

    System.out.println("--- método static: decide o TIPO DA VARIÁVEL");
    System.out.println(o.classificar() + " | " + p.classificar());

    System.out.println("--- sobrecarga: decide o TIPO ESTÁTICO do argumento");
    Impressora impressora = new Impressora();
    Object comoObject = p;
    System.out.println(impressora.imprimir(o));
    System.out.println(impressora.imprimir(p));
    System.out.println(impressora.imprimir(comoObject));

    System.out.println("--- retorno covariante");
    Organismo filho = o.reproduzir();
    System.out.println(filho.descrever() + " | " + p.reproduzir().fotossintetizar());
}
