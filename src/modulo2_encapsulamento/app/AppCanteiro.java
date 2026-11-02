import modulo2_encapsulamento.classes_e_objetos.Planta;

// Guia 4, exercício resolvido 3: um array de referências começa com null; cada posição precisa de um new.
void main() {
    Planta[] canteiro = new Planta[3];
    for (int i = 0; i < canteiro.length; i++) {
        canteiro[i] = new Planta();
        canteiro[i].nome = "Muda " + (i + 1);
    }
    canteiro[0].crescer(2);
    for (Planta p : canteiro) {
        System.out.println(p.descrever());
    }
}
