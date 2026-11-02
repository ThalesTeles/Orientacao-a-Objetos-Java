package modulo4_heranca_polimorfismo.heranca.exercicios;

public class Sensor {

    // Aviso de propósito: chamar um método sobrescrevível no construtor é o assunto deste exemplo.
    @SuppressWarnings("this-escape")
    public Sensor() {
        System.out.println("Sensor construído; leitura inicial: " + ler());
    }

    public float ler() {
        return 0f;
    }
}
