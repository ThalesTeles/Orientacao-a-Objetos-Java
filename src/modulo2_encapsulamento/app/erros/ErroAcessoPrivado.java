import modulo2_encapsulamento.encapsulamento.Planta;

// ERRO INTENCIONAL (Guia 6): atributo private e método private não são acessíveis fora da classe.
void main() {
    Planta p = new Planta("Ipê", 100);
    p.alturaCm = -50;
    p.alturaValida(5);
}
