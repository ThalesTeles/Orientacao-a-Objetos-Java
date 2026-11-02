import modulo2_encapsulamento.classes_e_objetos.Planta;

// Guia 5, etapa 1: a Planta do Guia 4 não declara construtor; o compilador fornece o construtor padrão.
void main() {
    Planta p = new Planta();
    System.out.println(p.descrever());
}
