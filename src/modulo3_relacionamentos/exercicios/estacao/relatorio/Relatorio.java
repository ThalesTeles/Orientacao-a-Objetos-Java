package modulo3_relacionamentos.exercicios.estacao.relatorio;

import modulo3_relacionamentos.exercicios.estacao.coleta.Sensor;

// Outro pacote: só lê pela interface pública de Sensor.
public class Relatorio {

    public String linha(Sensor sensor) {
        return sensor.getNome() + ": " + sensor.getTemperaturaC() + " °C";
    }
}
