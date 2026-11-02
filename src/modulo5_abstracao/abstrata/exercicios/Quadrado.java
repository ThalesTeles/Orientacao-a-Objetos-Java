package modulo5_abstracao.abstrata.exercicios;

/** Estende Retangulo (concreta) e só muda o nome: herda area() sem escrever nada. */
public class Quadrado extends Retangulo {

    public Quadrado(double lado) {
        super(lado, lado);
    }

    @Override
    public String nome() {
        return "Quadrado";
    }
}
