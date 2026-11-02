import modulo3_relacionamentos.visibilidade.Niveis;

// ERRO INTENCIONAL (Guia 7, exercício resolvido 2): subclasse de Niveis em outro pacote.
public class ErrosDoResolvido2 extends Niveis {

    String linha1() { return protegido; }                        // 1: this implícito
    String linha2() { return this.protegido; }                   // 2: this explícito
    String linha3() { return super.protegido; }                  // 3: super
    String linha4(ErrosDoResolvido2 outra) { return outra.protegido; }   // 4: mesmo tipo
    String linha5(Niveis outra) { return outra.protegido; }      // 5: tipo da superclasse
    String linha6() { return new Niveis().protegido; }           // 6: objeto novo da superclasse
    String linha7() { return pacote; }                           // 7: nível de pacote
    String linha8(Niveis outra) { return outra.publico; }        // 8: public
}
