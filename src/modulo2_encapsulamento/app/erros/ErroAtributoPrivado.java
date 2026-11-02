import modulo2_encapsulamento.pilares.Planta;

// ERRO INTENCIONAL (Guia 4): atributo private não é acessível fora da classe.
void main() {
    Planta p = new Planta("Ipê", 100);
    p.alturaCm = -50;
}
