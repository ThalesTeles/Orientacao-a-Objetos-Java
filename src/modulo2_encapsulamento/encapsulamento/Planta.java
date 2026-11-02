package modulo2_encapsulamento.encapsulamento;

public class Planta {

    // atributos private: só os métodos desta classe leem ou escrevem neles
    private String nome = "sem nome";
    private double alturaCm;
    private boolean regadaHoje;

    // o construtor e os setters passam pelos mesmos métodos private: a regra de validação existe uma só vez
    public Planta(String nome, double alturaCm) {
        aplicarNome(nome);
        aplicarAltura(alturaCm);
    }

    // métodos get: leitura (para boolean, a convenção é isXxx)
    public String getNome() {
        return nome;
    }

    public double getAlturaCm() {
        return alturaCm;
    }

    public boolean isRegadaHoje() {
        return regadaHoje;
    }

    // métodos set: escrita, depois de conferir o valor
    public void setNome(String nome) {
        aplicarNome(nome);
    }

    public void setAlturaCm(double alturaCm) {
        aplicarAltura(alturaCm);
    }

    // sem setRegadaHoje: o estado só muda por operações com significado (regar)
    public Planta regar() {
        regadaHoje = true;
        return this;
    }

    public Planta crescer(double cm) {
        if (cm > 0) {
            alturaCm = alturaCm + cm;
        }
        return this;
    }

    // this é a planta que recebeu a chamada; outra é o argumento
    public boolean maiorQue(Planta outra) {
        return this.alturaCm > outra.alturaCm;
    }

    // métodos private: detalhes de implementação, invisíveis para quem usa a classe
    private void aplicarNome(String nome) {
        if (nome != null && !nome.isBlank()) {
            this.nome = nome.strip();
        }
    }

    private void aplicarAltura(double alturaCm) {
        if (alturaValida(alturaCm)) {
            this.alturaCm = alturaCm;
        }
    }

    private boolean alturaValida(double cm) {
        return cm >= 0;
    }

    public String descrever() {
        return nome + ": " + alturaCm + " cm, " + (regadaHoje ? "regada" : "sem regar");
    }
}
