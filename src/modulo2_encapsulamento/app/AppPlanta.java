import modulo2_encapsulamento.classes_e_objetos.Planta;

// Guia 4, etapas 2 e 3: classe × objeto, atributos e métodos.
void adubar(Planta p) {
    p.crescer(5);
}

void main() {
    // dois objetos da mesma classe, cada um com o seu estado
    Planta ipe = new Planta();
    ipe.nome = "Ipê";
    ipe.alturaCm = 100;

    Planta samambaia = new Planta();
    samambaia.nome = "Samambaia";
    samambaia.alturaCm = 40;

    ipe.crescer(20);
    samambaia.regar();
    System.out.println(ipe.descrever());
    System.out.println(samambaia.descrever());

    // valores padrão dos atributos
    Planta vazia = new Planta();
    System.out.println(vazia.nome + " " + vazia.alturaCm + " " + vazia.regadaHoje);

    // duas variáveis, um só objeto
    Planta outra = ipe;
    outra.crescer(10);
    System.out.println(ipe.alturaCm);
    System.out.println(ipe == outra);

    // passar o objeto a um método
    adubar(samambaia);
    System.out.println(samambaia.alturaCm);
}
