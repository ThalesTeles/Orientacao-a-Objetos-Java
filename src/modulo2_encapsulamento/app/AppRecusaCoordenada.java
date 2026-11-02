import modulo2_encapsulamento.encapsulamento.Coordenada;

// Guia 6, etapa 5: o construtor da classe imutável recusa o que não é uma coordenada (exceção: Guia 17).
void main() {
    Coordenada c = new Coordenada(95, 10);
    System.out.println(c.descrever());
}
