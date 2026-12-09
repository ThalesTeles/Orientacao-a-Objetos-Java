package modulo5_abstracao.aula_27.comparacoes.estudante;

import java.util.Comparator;

public class PorMedia implements Comparator<Estudante>{

    @Override
    public int compare(Estudante e1, Estudante e2){
        return Float.compare(e1.getMedia(), e2.getMedia());
    }
}
