import modulo2_encapsulamento.pilares.Arvore;
import modulo2_encapsulamento.pilares.Flor;
import modulo2_encapsulamento.pilares.Planta;

// Guia 4, etapa 4: os quatro pilares como mapa (cada um é aprofundado em um guia próprio).
void main() {
    Planta[] jardim = {
        new Planta("Samambaia", 40),
        new Arvore("Ipê", 300, 25),
        new Flor("Orquídea", 30, "roxa")
    };

    for (Planta p : jardim) {
        p.crescer(10);
        System.out.println(p.descrever());
    }

    boolean aceitou = jardim[0].crescer(-5);
    System.out.println("crescer(-5) aceito? " + aceitou);
    System.out.println(jardim[0].getAlturaCm());
}
