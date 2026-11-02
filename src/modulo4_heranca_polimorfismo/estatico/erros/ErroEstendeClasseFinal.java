import modulo4_heranca_polimorfismo.estatico.finais.Sigla;

// ERRO INTENCIONAL (Guia 11, Etapa 5): classe final não pode ser estendida.
class SiglaEstendida extends Sigla {

    SiglaEstendida() {
        super("ufpb");
    }
}
