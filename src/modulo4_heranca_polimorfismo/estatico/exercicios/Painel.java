package modulo4_heranca_polimorfismo.estatico.exercicios;

import java.util.Arrays;

/** Fixação 5 (Guia 11): estado de classe compartilhado por todos os objetos. */
public class Painel {

    private static final int[] LEITURAS = new int[3];
    private static int posicao;

    private final String nome;

    public Painel(String nome) {
        this.nome = nome;
    }

    public void registrar(int valor) {
        LEITURAS[posicao % LEITURAS.length] = valor;
        posicao++;
    }

    public String getNome() {
        return nome;
    }

    public static String todas() {
        return Arrays.toString(LEITURAS);
    }
}
