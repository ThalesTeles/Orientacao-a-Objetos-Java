package modulo2_encapsulamento.construtores;

// ARMADILHA (Guia 5): compila sem erro e sem aviso, mas Muda() com tipo de retorno NÃO é construtor.
public class Muda {

    private String nome;

    public void Muda() {
        nome = "Ipê";
    }

    public String getNome() {
        return nome;
    }
}
