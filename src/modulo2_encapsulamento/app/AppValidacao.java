import modulo2_encapsulamento.encapsulamento.PoliticasDeAltura;

// Guia 6, etapa 3: ignorar, corrigir e sinalizar um valor inválido (a quarta política está em AppRecusa).
void main() {
    PoliticasDeAltura p = new PoliticasDeAltura();
    System.out.println("inicial: " + p.getAlturaCm());

    p.ignorar(-5);
    System.out.println("ignorar(-5): " + p.getAlturaCm());

    p.corrigir(-5);
    System.out.println("corrigir(-5): " + p.getAlturaCm());

    p.corrigir(40);
    boolean deuCerto = p.sinalizar(-5);
    System.out.println("sinalizar(-5): devolveu " + deuCerto + ", altura " + p.getAlturaCm());

    deuCerto = p.sinalizar(60);
    System.out.println("sinalizar(60): devolveu " + deuCerto + ", altura " + p.getAlturaCm());
}
