package modulo2_encapsulamento.encapsulamento;

// Três variáveis chamadas alturaCm ao alcance do mesmo método: atributo, parâmetro e local.
public class Sombreamento {

    private double alturaCm = 50;

    // o parâmetro esconde o atributo; this.alturaCm continua alcançando o atributo
    public String doParametro(double alturaCm) {
        return "parametro=" + alturaCm + ", atributo=" + this.alturaCm;
    }

    // a variável local esconde o atributo
    public String daLocal() {
        double alturaCm = 3;
        return "local=" + alturaCm + ", atributo=" + this.alturaCm;
    }

    // um bloco interno enxerga a local do método, mas o atributo continua alcançável por this
    public String doBloco() {
        double alturaCm = 7;
        String texto = "antes=" + alturaCm;
        {
            double dobro = alturaCm * 2;
            texto = texto + ", dobro=" + dobro;
        }
        return texto + ", atributo=" + this.alturaCm;
    }

    public void atribuirComThis(double alturaCm) {
        this.alturaCm = alturaCm;
    }

    public double getAlturaCm() {
        return alturaCm;
    }
}
