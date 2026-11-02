import modulo4_heranca_polimorfismo.heranca.seres.Animal;
import modulo4_heranca_polimorfismo.heranca.seres.Cactacea;
import modulo4_heranca_polimorfismo.heranca.seres.Organismo;
import modulo4_heranca_polimorfismo.heranca.seres.Planta;

void main() {
    Cactacea opuntia = new Cactacea("Opuntia", 40.0f, true);
    Cactacea padrao = new Cactacea("Mandacaru");
    System.out.println(opuntia.getNome() + ", " + opuntia.getAlturaCm() + " cm, espinhos: " + opuntia.temEspinhos());
    System.out.println(padrao.getNome() + ", " + padrao.getAlturaCm() + " cm, espinhos: " + padrao.temEspinhos());

    // A cadeia de superclasses, de baixo para cima, até a raiz
    for (Class<?> c = Cactacea.class; c != null; c = c.getSuperclass()) {
        System.out.println(c.getName());
    }

    // Conversões entre tipos da mesma linha
    Planta planta = opuntia;          // subclasse -> superclasse: sempre permitido
    Organismo organismo = opuntia;
    System.out.println(planta.getNome() + " / " + organismo.getNome());
    System.out.println((organismo instanceof Cactacea) + " " + (organismo instanceof Planta)
            + " " + (organismo instanceof Animal));

    // Duas famílias na mesma raiz
    Animal onca = new Animal("Onça-pintada", 4);
    System.out.println(onca.getNome() + " tem " + onca.getPatas() + " patas");
}
