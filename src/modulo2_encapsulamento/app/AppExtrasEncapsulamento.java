import java.lang.reflect.Field;
import modulo2_encapsulamento.encapsulamento.Planta;

// Guia 6, extras: private não é segurança (reflexão) e record como classe imutável pronta.
record Local(double latitude, double longitude) {
}

void main() throws Exception {
    // private é uma regra do compilador; a API de reflexão pode contorná-la quando o código roda sem restrição de módulos
    Planta ipe = new Planta("Ipê", 100);
    Field campo = Planta.class.getDeclaredField("alturaCm");
    campo.setAccessible(true);
    campo.setDouble(ipe, -999);
    System.out.println(ipe.getAlturaCm());

    // record: atributos private final, construtor, leitura (sem prefixo get), equals, hashCode e toString prontos
    Local a = new Local(-7.23, -35.88);
    Local b = new Local(-7.23, -35.88);
    System.out.println(a);
    System.out.println(a.latitude());
    System.out.println(a.equals(b));
    System.out.println(a == b);
}
