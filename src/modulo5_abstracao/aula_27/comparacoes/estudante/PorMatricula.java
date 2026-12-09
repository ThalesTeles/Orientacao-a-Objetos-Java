package modulo5_abstracao.aula_27.comparacoes.estudante;

import java.util.Comparator;

public class PorMatricula implements Comparator<Estudante>{

    @Override
    public int compare(Estudante e1, Estudante e2) {
        return e1.getMatricula().compareTo(e2.getMatricula());
    }
}
