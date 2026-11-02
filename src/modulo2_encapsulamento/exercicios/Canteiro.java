package modulo2_encapsulamento.exercicios;

import modulo2_encapsulamento.classes_e_objetos.Planta;

// Extra do Guia 4: um objeto cujo atributo guarda referências a outros objetos (tema do Guia 8).
public class Canteiro {

    public Planta[] plantas = new Planta[10];
    public int quantidade;

    public void plantar(Planta p) {
        plantas[quantidade] = p;
        quantidade++;
    }

    public Planta maisAlta() {
        Planta maior = plantas[0];
        for (int i = 1; i < quantidade; i++) {
            if (plantas[i].alturaCm > maior.alturaCm) {
                maior = plantas[i];
            }
        }
        return maior;
    }
}
