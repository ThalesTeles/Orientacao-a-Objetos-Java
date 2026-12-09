# Código escrito nas aulas

Aqui fica o que escrevemos **ao vivo** nos encontros, uma pasta por aula, do jeito que ficou no fim da aula: pode ter nomes provisórios, avisos do compilador e exercícios pela metade. O código revisado de cada assunto está em `src/`; para achar as classes de um guia, use o [GUIAS.md](../GUIAS.md).

| Aula | Quando | Assunto | Guia relacionado |
|-----:|--------|---------|------------------|
| [02](aula_02/) | 22/04 | `SintaxeBasica`: tipos, `Scanner`, `if`/`switch`, laços | 1 |
| [03](aula_03/) | 29/04 | `EscopoArraysMetodos`: escopo, arrays, métodos, recursão | 2 |
| [07](aula_07/) | 27/05 | `Personagem`: construtor, `this`, `private`, getters e setters | 5 e 6 |
| [18](aula_18/) | 16/09 | `AppHeranca` e `AppPolimorfismo`, com as contas do Guia 9 | 9 e 10 |
| [22](aula_22/) | 14/10 | `ContaBancaria`, `StaticClass` e `AppStatic`: atributos, métodos e bloco `static` | 11 |
| [25](aula_25/) | 09/11 e 11/11 | Interfaces: `Tributavel`, `Imprimivel`, `Gravador`/`Filmador`/`Celular`, `SeguroDeVida`; em `conta/`, a `ContaBancaria` que transformamos em abstrata | 13 |
| [26](aula_26/) | 01/12 e 07/12 | `Vazia`/`Gaveta`/`Cofre`, `Operadores` (sobrecarga com `static`), `default` repetido em duas interfaces, classe auxiliar no mesmo arquivo, exercício 2 (`Amostra`/`Solo`) | 12 e 14 |
| [27](aula_27/) | 09/12 | `Comparable` e `Comparator`: `Estudante`, `PorMatricula`, `PorMedia` | 14 |

## Como compilar

O código das aulas usa algumas classes dos guias, então compilamos as duas pastas juntas:

```
javac -d out -cp "lib/*" $(find src aulas -name '*.java' -not -path '*/erros/*')
```

No VS Code, para ele reconhecer as duas pastas, `.vscode/settings.json` precisa ter `"java.project.sourcePaths": ["src", "aulas"]`.
