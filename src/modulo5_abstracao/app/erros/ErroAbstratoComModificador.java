// ERRO INTENCIONAL (Guia 12): abstract não combina com private, static nem final.
abstract class Rascunho {
    private abstract void a();
    static abstract void b();
    final abstract void c();
}
