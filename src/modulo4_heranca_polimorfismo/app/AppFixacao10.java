import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Cactacea;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Organismo;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Planta;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.Cadastro;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.CadastroDeCactacea;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.CadastroDeEspecie;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.ContaLimitada;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.Frasco;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.FrascoCorreto;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.Luz;
import modulo4_heranca_polimorfismo.polimorfismo.exercicios.LuzVermelha;

// Guia 10: programas dos exercícios de fixação (2, 3, 4, 6, 7 e 9); a letra de cada item de 3 segue o enunciado do guia.
String descrever(Luz l) {
    return "descrever(Luz)";
}

String descrever(LuzVermelha l) {
    return "descrever(LuzVermelha)";
}

void main() {
    System.out.println("--- Fixação 2");
    Luz l = new LuzVermelha();
    LuzVermelha v = new LuzVermelha();
    System.out.println(l.cor);
    System.out.println(l.cor());
    System.out.println(l.acender());
    System.out.println(((LuzVermelha) l).cor);
    System.out.println(descrever(l));
    System.out.println(descrever(v));
    System.out.println(descrever((Luz) v));

    System.out.println("--- Fixação 3");
    Organismo o = new Cactacea();
    Planta p = (Planta) o;                                         // (a)
    System.out.println("(a) " + p.descrever());
    Object x = new Planta();
    if (x instanceof Planta q && q.fotossintetizar().length() > 0) {   // (e)
        System.out.println("(e) " + q.fotossintetizar());
    }
    Planta nula = null;
    System.out.println("(f) " + (nula instanceof Planta));

    System.out.println("--- Fixação 4");
    Cadastro c1 = new Cadastro();
    Cadastro c2 = new CadastroDeEspecie();
    Cadastro c3 = new CadastroDeCactacea();
    for (Cadastro c : new Cadastro[] { c1, c2, c3 }) {
        System.out.println(c.abrir() + " | " + c.salvar() + " | " + c.fechar());
    }
    System.out.println(((CadastroDeEspecie) c3).exportar());

    System.out.println("--- Fixação 6");
    System.out.println(new Planta() instanceof Cactacea);
    System.out.println(new Cactacea() instanceof Organismo);
    System.out.println(((Organismo) new Cactacea()) instanceof Cactacea);
    Object nulo = null;
    System.out.println(nulo instanceof Object);
    Object[] objetos = new String[2];
    System.out.println(objetos instanceof String[]);
    System.out.println(objetos instanceof Object[]);

    System.out.println("--- Fixação 7");
    ContaBancaria limitada = new ContaLimitada("Márcia Ramos", 4004, 1000.0f, 500.0f);
    System.out.println(limitada.sacar(300.0f) + " " + limitada.sacar(600.0f) + " " + limitada.sacar(450.0f) + " " + limitada.getSaldo());

    System.out.println("--- Fixação 9");
    Frasco f1 = new Frasco(7);
    Frasco f2 = new Frasco(7);
    Object o1 = f1;
    Object o2 = f2;
    System.out.println(f1.equals(f2) + " " + o1.equals(o2) + " " + f1.equals(o2));
    Object c1b = new FrascoCorreto(7);
    Object c2b = new FrascoCorreto(7);
    System.out.println(c1b.equals(c2b));
}
