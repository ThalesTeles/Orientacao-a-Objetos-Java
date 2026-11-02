package modulo4_heranca_polimorfismo.polimorfismo.despacho;

/**
 * Classe só para ler o bytecode (javap -c): cada método faz um tipo de
 * chamada, e o compilador registra uma instrução diferente para cada um (a de super.metodo() está em Cadeia).
 */
public class Chamadas {

    public String porInstancia(Organismo o) {
        return o.descrever();
    }

    public String porStatic() {
        return Organismo.classificar();
    }

    public String porPlanta(Planta p) {
        return p.fotossintetizar();
    }
}
