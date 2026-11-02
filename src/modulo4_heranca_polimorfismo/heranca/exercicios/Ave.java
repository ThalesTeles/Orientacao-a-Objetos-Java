package modulo4_heranca_polimorfismo.heranca.exercicios;

import modulo4_heranca_polimorfismo.heranca.seres.Animal;

public class Ave extends Animal {

    private final float envergaduraCm;

    public Ave(String nome, float envergaduraCm) {
        super(nome, 2);
        this.envergaduraCm = envergaduraCm;
    }

    public float getEnvergaduraCm() {
        return envergaduraCm;
    }
}
