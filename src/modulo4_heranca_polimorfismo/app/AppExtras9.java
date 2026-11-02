import modulo4_heranca_polimorfismo.heranca.exercicios.Epifita;
import modulo4_heranca_polimorfismo.heranca.exercicios.SensorCalibrado;

void main() {
    // Extra 1: método chamado no construtor da superclasse
    new SensorCalibrado();

    // Extra 2: validação antes de super(...)
    Epifita orquidea = new Epifita("Orquídea", 30.0f, "Ipê");
    System.out.println(orquidea.getNome() + " sobre " + orquidea.getHospedeira());
    try {
        new Epifita("Bromélia", -1.0f, "Mangueira");
    } catch (IllegalArgumentException erro) {
        System.out.println("Recusada: " + erro.getMessage());
    }
}
