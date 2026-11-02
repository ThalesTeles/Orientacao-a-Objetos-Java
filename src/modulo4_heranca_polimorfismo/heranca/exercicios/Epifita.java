package modulo4_heranca_polimorfismo.heranca.exercicios;

import modulo4_heranca_polimorfismo.heranca.seres.Planta;

/** Valida os argumentos antes de chamar super(...): permitido desde o Java 25, desde que o prólogo não use "this". */
public class Epifita extends Planta {

    private final String hospedeira;

    public Epifita(String nome, float alturaCm, String hospedeira) {
        if (alturaCm <= 0) {
            throw new IllegalArgumentException("altura deve ser positiva: " + alturaCm);
        }
        super(nome, alturaCm);
        this.hospedeira = hospedeira;
    }

    public String getHospedeira() {
        return hospedeira;
    }
}
