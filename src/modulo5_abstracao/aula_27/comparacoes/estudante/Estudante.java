package modulo5_abstracao.aula_27.comparacoes.estudante;

import java.util.ArrayList;
import java.util.Arrays;

public class Estudante implements Comparable<Estudante>{
    private String nome;
    private String matricula;
    private float media;


    public Estudante(String nome, String matricula, float media) {
        this.nome = nome;
        this.matricula = matricula;
        this.media = media;
    }

    public Estudante(String nome, String matricula) {
        this.matricula = matricula;
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getMedia() {
        return media;
    }

    public void setMedia(float media) {
        this.media = media;
    }

    @Override
    public String toString() {
        return String.format("Nome: %s| Mat: %s| Med: %.2f\n", getNome(), getMatricula(), getMedia());
    }

    @Override
    public int compareTo(Estudante outro){
        return getNome().compareTo(outro.getNome());
        // String eNome = this.getNome();
        // String oNome = outro.getNome();
        // return eNome.compareTo(oNome);
        // if (resultadoComp < 0){
        //     return -1;
        // }else if (resultadoComp == 0){
        //     return 0;
        // } else
        // return 1;
    }


    public static void main(String[] args) {

        // int[] numeros = {10, 11, 12, 8, 0};
        // System.out.println(Arrays.toString(numeros));
        // Arrays.sort(numeros);
        // System.out.println(Arrays.toString(numeros));

        // String[] s = {"b", "ba", "bc", "ae" , "az", "cg"}; // new String[qtdElementos]
        // System.out.println("s antes: "+ Arrays.toString(s));
        // Arrays.sort(s);
        // System.out.println("s depois: " +Arrays.toString(s));

        // ArrayList<String> lista = new ArrayList<String>();
        // lista.add("Thales");
        // lista.add("Marcia");

        Estudante[] estudantesMatriculados =  {
            new Estudante("Marcia", "1001", 10),
            new Estudante("Thales", "1010", 8),
            new Estudante("João", "1002", 9),
            new Estudante("Carlos", "1000", 1)
        };
        // Estudante e1 = new Estudante("Pedro", "10001");
        // Estudante e2 = new Estudante("Julia", "10002");
        // Estudante e3 = new Estudante("Ana", "10003");
        // Estudante e4 = new Estudante("Zeton", "10004");
        // Estudante e5 = new Estudante("Pedro", "10005");
        // System.out.println(e1.compareTo(e5));

        // System.out.println("Ref 1º estudante: "+estudantesMatriculados[0].toString());
        System.out.println("=== Ordenando Estudantes por Nome ===");
        Arrays.sort(estudantesMatriculados);
        System.out.println(Arrays.toString(estudantesMatriculados));

        System.out.println("=== Ordenando Estudantes por Matricula ===");
        Arrays.sort(estudantesMatriculados, new PorMatricula());
        System.out.println(Arrays.toString(estudantesMatriculados));

        System.out.println("=== Ordenando Estudantes por Media ===");
        Arrays.sort(estudantesMatriculados, new PorMedia());
        System.out.println(Arrays.toString(estudantesMatriculados));
        // String[] nomes = {"Ana", "Maria", "Beatriz"};

        // Arrays.sort(nomes);
        // System.out.println(Arrays.toString(nomes));

    }
}
