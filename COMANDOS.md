# Comandos

Tudo isto corre na pasta do projeto. O programa é um menu no terminal. Não fica à escuta numa porta, por isso não há um comando separado para o parar.

## Java

Neste Mac, se o `java` não aparecer:

```bash
export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"
```

```bash
java -version
javac -version
```

## Compilar

Depois de mudar algum `.java`, compilar outra vez antes de iniciar.

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
```

Os `.class` ficam em `out/`. Essa pasta não vai para o git.

## Iniciar

```bash
java -cp out Main
```

Ao abrir, lê `dados/clientes.dat`, `dados/pecas.dat` e `dados/reparacoes.dat`. Se ainda não existirem, as listas começam vazias.

## Parar

No menu, a opção `0` grava os três ficheiros e escreve "Até à próxima."

`Ctrl+C` mata o processo. O que já tinha sido gravado depois de cada alteração fica no disco. A gravação do sair não chega a correr.

## Menu, já com o programa a correr

```text
1  adicionar cliente
2  listar clientes
3  adicionar peça
4  listar peças
5  adicionar reparação
6  listar reparações
7  mudar estado
8  stock e preço
0  sair
```

Na opção 5, depois do aparelho e do nome, a pergunta é `Precisa até quando? (data limite, aaaa-mm-dd)`. A data tem de ser hoje ou depois. Se não servir, a pergunta abre outra vez.

Na opção 7, depois do número da reparação, os estados são:

```text
1  recebida
2  em diagnóstico
3  à espera de peça
4  em reparação
5  pronta
6  entregue
```

Se a resposta não servir, a mesma pergunta abre outra vez e o programa escreve "Tenta outra vez." Não volta ao menu.

Na opção 8, depois do número da peça:

```text
1  baixar stock
2  aumentar stock
3  mudar preço
```

## Limpar

Apagar só a compilação. Os dados ficam.

```bash
rm -rf out
```

Apagar os dados gravados. Da próxima vez o menu abre vazio.

```bash
rm -rf dados
```

## Relatório

```bash
tectonic -o relatorio relatorio/main.tex
```

O pdf fica em `relatorio/main.pdf`. O pdf e o zip de exemplo do ano passado não se mexem.
