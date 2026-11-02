import modulo3_relacionamentos.agregacao.Carro;
import modulo3_relacionamentos.agregacao.Motor;

// Guia 8, etapa 1: duas referências ao mesmo Motor (o tem-um guarda referência, não cópia).
void main() {
    Motor motor = new Motor("flex", 4);
    Carro gol = new Carro("Gol", motor);
    Carro uno = new Carro("Uno", motor);

    gol.ligarCarro();
    uno.acelerar(10);        // o Uno nunca foi ligado, mas o motor dele é o mesmo do Gol
    uno.ligarCarro();
}
