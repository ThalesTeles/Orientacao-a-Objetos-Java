import modulo3_relacionamentos.herbario.Exsicata;

// ERRO INTENCIONAL (Guia 7): na subclasse, o protected só vale pela referência do tipo da subclasse.
public class ErroProtectedOutraReferencia extends Exsicata {

    public ErroProtectedOutraReferencia(String codigo, String especie, String local) {
        super(codigo, especie, local);
    }

    public boolean mesmoLocal(ErroProtectedOutraReferencia outra) {
        return local.equals(outra.local);        // permitido: referência do tipo da subclasse
    }

    public boolean mesmoLocal(Exsicata outra) {
        return local.equals(outra.local);        // erro: a referência é do tipo da superclasse
    }

    public String rotuloDe(Exsicata outra) {
        return outra.rotulo();                   // erro: idem para métodos
    }
}
