# T5 - Coloracao de Grafos com DSatur

Implementacao em **Java** do Trabalho Pratico 5 da disciplina
**Resolucao de Problemas com Grafos** — UNIFOR (Prof. Me. Ricardo Carubbi).

O programa modela o mapa politico do Brasil como um grafo nao-direcionado e aplica
o algoritmo **DSatur com multi-start** para colorir os estados com o menor numero
de cores possivel, garantindo que nenhum par de estados vizinhos compartilhe a mesma cor.

## Estrutura

```text
T5/
├── README.md
├── T5.md
├── dados/
│   ├── brasil.txt
│   ├── teste-caminho4.txt
│   ├── teste-ciclo4.txt
│   ├── teste-ciclo5.txt
│   └── teste-triangulo.txt
└── src/
    ├── Bag.java
    ├── Graph.java
    ├── GraphColoringDSatur.java
    ├── In.java
    ├── Main.java
    ├── Stack.java
    ├── StdIn.java
    └── StdOut.java
```

## Modelagem do grafo

Cada vertice representa um estado brasileiro, indexado em ordem alfabetica por sigla:

| Indice | Estado | Indice | Estado | Indice | Estado | Indice | Estado |
|--------|--------|--------|--------|--------|--------|--------|--------|
| 0 | AC | 7 | ES | 14 | PB | 21 | RR |
| 1 | AL | 8 | GO | 15 | PE | 22 | RS |
| 2 | AM | 9 | MA | 16 | PI | 23 | SC |
| 3 | AP | 10 | MG | 17 | PR | 24 | SE |
| 4 | BA | 11 | MS | 18 | RJ | 25 | SP |
| 5 | CE | 12 | MT | 19 | RN | 26 | TO |
| 6 | DF | 13 | PA | 20 | RO | — | — |

Cada aresta representa uma fronteira terrestre entre dois estados.
O arquivo `dados/brasil.txt` contem **27 vertices** e **50 arestas**, com cada fronteira
listada uma unica vez no formato `v w` com `v < w`, em ordem lexicografica crescente.

## Algoritmo DSatur com multi-start

O **DSatur** (Degree of Saturation) e uma heuristica de coloracao de grafos que prioriza,
a cada passo, o vertice com maior grau de saturacao — numero de cores distintas ja
presentes em sua vizinhanca. Em caso de empate, desempata pelo maior grau.

Para aproximar o numero cromatico otimo, foi implementado o **multi-start**:
o algoritmo e executado uma vez a partir de cada vertice como ponto de partida,
e a coloracao com o menor numero de cores e mantida como resultado final.
Como o mapa do Brasil e um grafo planar, o Teorema das Quatro Cores garante
que a solucao otima usa no maximo 4 cores.

## Compilacao

No diretorio `src`, execute:

```bash
javac Main.java GraphColoringDSatur.java Graph.java Bag.java Stack.java In.java StdIn.java StdOut.java
```

## Execucao

Entrada oficial:

```bash
java Main ../dados/brasil.txt
```

Fixtures de teste:

```bash
java Main ../dados/teste-triangulo.txt
java Main ../dados/teste-caminho4.txt
java Main ../dados/teste-ciclo4.txt
java Main ../dados/teste-ciclo5.txt
```

## Saida esperada

O programa exibe, em ordem:

1. **Lista de adjacencia** do grafo carregado
2. **Ordem de coloracao** — sequencia em que os estados foram coloridos pelo DSatur
3. **Cor final de cada estado** — sigla, indice e cor atribuida
4. **Total de cores utilizadas**
5. **Validacao** — confirmacao de que nenhum par de estados adjacentes possui a mesma cor

Exemplo parcial para `brasil.txt`:

```
Grafo carregado:
27 vertices, 50 arestas
...

=== Ordem de Coloracao ===
Passo  1: MG (vertice 10)
Passo  2: GO (vertice 8)
...

=== Coloracao Final (estado -> cor) ===
AC  (vertice  0): cor 1
AL  (vertice  1): cor 1
...

=== Total de Cores Utilizadas ===
4 cores

=== Validacao da Coloracao ===
Coloracao valida: true
```

## Video explicativo

Link do video explicativo: https://youtu.be/luuTKPfSfWA


##Tecnologia usada:
IntelliJ versão JDK 24
