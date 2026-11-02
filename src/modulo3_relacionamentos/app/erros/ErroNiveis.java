import modulo3_relacionamentos.visibilidade.Niveis;

// ERRO INTENCIONAL (Guia 7): de um pacote sem relação, só o public é visível.
void main() {
    Niveis n = new Niveis();
    System.out.println(n.publico);
    System.out.println(n.protegido);
    System.out.println(n.pacote);
    System.out.println(n.privado);
}
