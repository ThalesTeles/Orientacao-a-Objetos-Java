import modulo4_heranca_polimorfismo.estatico.finais.Protocolo;

// ERRO INTENCIONAL (Guia 11, Etapa 5): método final não pode ser sobrescrito.
class ProtocoloQueBurla extends Protocolo {

    @Override
    public String executar() {
        return "pular etapas";
    }
}
