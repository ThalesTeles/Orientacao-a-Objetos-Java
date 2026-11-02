package modulo3_relacionamentos.visibilidade.externo;

import modulo3_relacionamentos.visibilidade.Niveis;

// Outro pacote, sem parentesco: só lê o que é public.
public class Estranha {

    public String ler(Niveis n) {
        return n.publico;
    }
}
