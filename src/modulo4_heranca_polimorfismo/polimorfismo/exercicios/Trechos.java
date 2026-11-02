package modulo4_heranca_polimorfismo.polimorfismo.exercicios;

import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Planta;

/** Trechos do exercício resolvido 2 que COMPILAM: dois deles sobrescrevem, um só sobrecarrega. */
public class Trechos {

    public static class ContaEmReais extends ContaBancaria {
        public ContaEmReais() {
            super("Márcia Ramos", 2002, 500.0f);
        }

        @Override
        public boolean sacar(float valor) {            // (a) sobrescrita
            return super.sacar(valor);
        }

        public boolean sacar(Float valor) {            // (b) sobrecarga (empacotamento), sem @Override
            return super.sacar(valor);
        }
    }

    public static class Xerofita extends Planta {
        @Override
        public Xerofita reproduzir() {                 // (d) retorno covariante: sobrescrita válida
            return new Xerofita();
        }
    }
}
