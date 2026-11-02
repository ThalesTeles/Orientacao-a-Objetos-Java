import modulo2_encapsulamento.classes_e_objetos.Planta;

// Guia 4, exercício resolvido 2: duas variáveis, um objeto; cópia de atributos, outro objeto.
void main() {
    Planta a = new Planta();
    a.nome = "Ipê";
    a.alturaCm = 100;

    Planta b = a;
    b.crescer(20);

    Planta c = new Planta();
    c.nome = a.nome;
    c.alturaCm = a.alturaCm;
    c.crescer(5);

    System.out.println(a.descrever());
    System.out.println(b.descrever());
    System.out.println(c.descrever());
    System.out.println(a == b);
    System.out.println(a == c);
}
