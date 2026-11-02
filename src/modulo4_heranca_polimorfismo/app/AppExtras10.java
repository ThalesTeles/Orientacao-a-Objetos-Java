import modulo4_heranca_polimorfismo.polimorfismo.despacho.Cactacea;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Organismo;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Planta;

// Guia 10, extras: switch com padrões sobre a hierarquia (do rótulo mais específico para o mais geral).
String classificar(Object o) {
    return switch (o) {
        case Cactacea c -> "cactácea";
        case Planta p -> "planta";
        case Organismo x -> "organismo";
        case String s -> "texto de " + s.length() + " letras";
        case null -> "nulo";
        default -> "outra coisa";
    };
}

void main() {
    Object[] coisas = { new Cactacea(), new Planta(), new Organismo(), "ipê", null, 42 };
    for (Object coisa : coisas) {
        System.out.println(classificar(coisa));
    }
}
