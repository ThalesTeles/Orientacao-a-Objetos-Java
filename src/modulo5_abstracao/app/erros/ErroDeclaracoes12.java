// ERRO INTENCIONAL (Guia 12, fixação 1): três declarações que o compilador recusa.
class Gaveta {
    abstract void abrir();
}

abstract class Cofre {
    abstract void trancar() { }
}

final abstract class Segredo {
}
