package modulo4_heranca_polimorfismo.estatico.metodos;

/** Método de instância é despachado pelo objeto; método static, pelo tipo da variável (Guia 11, Etapa 3). */
public class Instrumento {

    public static String categoria() {
        return "instrumento genérico";
    }

    public String descrever() {
        return "Instrumento";
    }
}
