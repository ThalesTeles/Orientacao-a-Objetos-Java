import modulo2_encapsulamento.encapsulamento.Planta;

// Guia 6, etapas 1 e 2: atributos private, métodos get e set, e o que o set recusa.
void main() {
    Planta ipe = new Planta("Ipê", 100);
    System.out.println(ipe.descrever());

    ipe.setAlturaCm(-50);
    System.out.println("depois de setAlturaCm(-50): " + ipe.getAlturaCm());

    ipe.setAlturaCm(120);
    System.out.println("depois de setAlturaCm(120): " + ipe.getAlturaCm());

    ipe.setNome("   ");
    System.out.println("depois de setNome(\"   \"): " + ipe.getNome());

    ipe.setNome("  Ipê-roxo ");
    System.out.println("depois de setNome(\"  Ipê-roxo \"): [" + ipe.getNome() + "]");

    System.out.println("regada? " + ipe.isRegadaHoje());
    ipe.regar();
    System.out.println("regada? " + ipe.isRegadaHoje());

    Planta invalida = new Planta(null, -30);
    System.out.println(invalida.descrever());
}
