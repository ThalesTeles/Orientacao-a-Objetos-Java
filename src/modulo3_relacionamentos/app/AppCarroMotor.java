import modulo3_relacionamentos.agregacao.Carro;
import modulo3_relacionamentos.agregacao.Motor;

// Guia 8, etapa 1: relação tem-um, o Motor é criado fora e entregue ao Carro.
void main() {
    Motor motor = new Motor("flex", 4);
    Carro gol = new Carro("Gol", motor);

    gol.acelerar(20);
    gol.ligarCarro();
    gol.acelerar(20);
    gol.acelerar(30);
}
