package modulo3_relacionamentos.exercicios.relacoes;

// Exercício de fixação 8: quantos arquivos .class este arquivo gera e com que nomes?
public class Viveiro {

    private int mudas;

    public class Estante {
        public class Prateleira {
        }
    }

    public static class Registro {
    }

    public void plantar() {
        this.mudas++;
        System.out.println(new Auxiliar().rotular(this.mudas));
    }
}

class Auxiliar {
    String rotular(int numero) {
        return "Muda " + numero;
    }
}
