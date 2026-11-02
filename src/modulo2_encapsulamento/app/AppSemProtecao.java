import modulo2_encapsulamento.classes_e_objetos.Planta;

// Guia 4, etapa 4: sem encapsulamento, qualquer código escreve um valor sem sentido no atributo.
void main() {
    Planta ipe = new Planta();
    ipe.nome = "Ipê";
    ipe.alturaCm = 100;
    ipe.alturaCm = -50;
    System.out.println(ipe.descrever());
}
