package modulo3_relacionamentos.exercicios.relacoes;

import modulo3_relacionamentos.agregacao.Motor;

// Variação do exercício de fixação 7: o Carro cria o próprio Motor (composição) em vez de recebê-lo.
public class CarroComMotorProprio {

    private final String modelo;
    private final Motor motor;

    public CarroComMotorProprio(String modelo, String tipoDoMotor, int cilindros) {
        this.modelo = modelo;
        this.motor = new Motor(tipoDoMotor, cilindros);
    }

    public void ligar() {
        System.out.println("Ligando o " + this.modelo + "...");
        this.motor.darPartida();
    }
}
