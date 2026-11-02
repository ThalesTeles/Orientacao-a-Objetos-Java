import modulo4_heranca_polimorfismo.heranca.objeto.Amostra;
import modulo4_heranca_polimorfismo.heranca.objeto.Exemplar;
import modulo4_heranca_polimorfismo.heranca.objeto.ExemplarHerbario;
import modulo4_heranca_polimorfismo.heranca.seres.Organismo;

void main() {
    Organismo o = new Organismo("Opuntia");

    System.out.println(o);

    // Nenhum desses métodos foi escrito em Organismo: vêm de Object
    System.out.println(o.getClass().getName());
    System.out.println(o.getClass().getSuperclass().getName());
    System.out.println(o.toString().startsWith("modulo4_heranca_polimorfismo.heranca.seres.Organismo@"));
    System.out.println(o.equals(o));
    System.out.println(o.equals(new Organismo("Opuntia")));

    // equals padrão = identidade; redefinido = conteúdo
    Amostra a1 = new Amostra("A-01");
    Amostra a2 = new Amostra("A-01");
    System.out.println(a1.equals(a2));
    Exemplar e1 = new Exemplar("E-01", "Opuntia ficus-indica");
    Exemplar e2 = new Exemplar("E-01", "Opuntia ficus-indica");
    System.out.println(e1 + " | equals: " + e1.equals(e2) + " | ==: " + (e1 == e2));

    // super.toString() em ação
    ExemplarHerbario h = new ExemplarHerbario("E-02", "Mimosa pudica", "UEPB");
    System.out.println(h);
}
