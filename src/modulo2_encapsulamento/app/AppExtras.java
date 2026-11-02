import modulo2_encapsulamento.classes_e_objetos.Planta;
import modulo2_encapsulamento.exercicios.Canteiro;

// Guia 4, extra: um canteiro guarda plantas.
void main() {
    Canteiro canteiro = new Canteiro();
    for (String nome : new String[] {"Boldo", "Ipê", "Hortelã"}) {
        Planta p = new Planta();
        p.nome = nome;
        p.alturaCm = nome.length() * 10;
        canteiro.plantar(p);
    }
    System.out.println(canteiro.quantidade);
    System.out.println(canteiro.maisAlta().descrever());
}
