import modulo4_heranca_polimorfismo.polimorfismo.conta.ContaBancaria;
import modulo4_heranca_polimorfismo.polimorfismo.despacho.Planta;

// ERRO INTENCIONAL (Guia 10, exercício resolvido 2): três trechos que não compilam.
class ErrosResolvido2 {

    static class ContaC extends ContaBancaria {
        ContaC() { super("Márcia Ramos", 2002, 500.0f); }

        @Override
        protected boolean sacar(float valor) {         // (c) acesso mais fraco
            return false;
        }
    }

    static class PlantaE extends Planta {
        @Override
        public Object reproduzir() {                   // (e) retorno que não é subtipo
            return new Object();
        }
    }

    static class PlantaF extends Planta {
        @Override
        public static String descrever() {             // (f) static não sobrescreve
            return "PlantaF";
        }
    }
}
