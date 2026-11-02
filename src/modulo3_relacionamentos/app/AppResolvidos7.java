import modulo3_relacionamentos.exercicios.estacao.coleta.Calibrador;
import modulo3_relacionamentos.exercicios.estacao.coleta.Sensor;
import modulo3_relacionamentos.exercicios.estacao.relatorio.Relatorio;

// Guia 7, exercício resolvido 1: dois pacotes, calibração só por quem está em coleta.
void main() {
    Sensor sombra = new Sensor("sombra");
    sombra.registrar(27.4);

    Relatorio relatorio = new Relatorio();
    System.out.println(relatorio.linha(sombra));

    new Calibrador().calibrar(sombra, 26.0);
    System.out.println(relatorio.linha(sombra));

    sombra.registrar(29.4);
    System.out.println(relatorio.linha(sombra));
}
