import modulo4_heranca_polimorfismo.polimorfismo.despacho.Organismo;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Planta;

// ERRO INTENCIONAL (Guia 10, extra): o rótulo de Planta nunca seria alcançado, porque o de Organismo, que vem antes, o domina.
void main() {
    Organismo o = new Planta();
    String resposta = switch (o) {
        case Organismo x -> "organismo";
        case Planta p -> "planta";
    };
    System.out.println(resposta);
}
