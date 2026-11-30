# Comandos

Tudo isto corre na pasta do projeto. O programa é um menu no terminal. Não fica à escuta numa porta, por isso não há um comando separado para o parar.

## Java

O Tiago Pereira usa macOS. O Tiago Bolota usa Windows. Os dois precisam de JDK 17. Confirmar com:

```bash
java -version
javac -version
```

No Mac, se o `java` não aparecer:

```bash
export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"
```

No Windows, se o `java` não aparecer, o JDK 17 tem de estar instalado e o terminal aberto outra vez depois da instalação.

## Compilar

Depois de mudar algum `.java`, compilar outra vez antes de iniciar.

No Mac, no Terminal:

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
```

No Windows, no PowerShell, na pasta do projeto:

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -encoding UTF-8 -d out src\*.java
```

No Windows, na linha de comandos clássica, os mesmos passos são `if not exist out mkdir out` e `javac -encoding UTF-8 -d out src\*.java`.

Os `.class` ficam em `out/`. Essa pasta não vai para o git.

## Iniciar

No Mac e no Windows:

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
9  abrir janela
0  sair
```

A opção 9 abre uma janela Swing com as mesmas listas. Dá para adicionar cliente, peça e reparação, baixar ou aumentar stock, mudar o preço e mudar o estado. Um valor errado abre uma caixa com a mesma frase do menu. Fechar a janela deixa o menu aberto. A opção 0 fecha o programa e a janela.

Na opção 5, depois do aparelho e do nome, a pergunta é `Precisa até quando? (data limite, dd-mm-aaaa)`. A data é dia-mês-ano, hoje ou depois. Se não servir, a pergunta abre outra vez.

Na opção 7, depois do número da reparação, os estados são:

```text
1  recebida
2  em diagnóstico
3  à espera de peça
4  em reparação
5  pronta
6  entregue
```

Se a resposta não servir, a mesma pergunta abre outra vez e o programa escreve "Tenta outra vez."

Dentro de uma opção, `0` ou `sair` volta ao menu e não grava o que ficou a meio. No menu principal, `0` sai do programa.

Na opção 8, depois do número da peça:

```text
1  baixar stock
2  aumentar stock
3  mudar preço
```

## Limpar

Apagar só a compilação. Os dados ficam.

No Mac:

```bash
rm -rf out
```

No Windows, no PowerShell:

```powershell
Remove-Item -Recurse -Force out
```

Apagar os dados gravados. Da próxima vez o menu abre vazio. No Mac é `rm -rf dados`. No PowerShell é `Remove-Item -Recurse -Force dados`.

## JavaDoc

Gera o HTML para a pasta `doc/`. Essa pasta não vai para o git.

No Mac:

```bash
javadoc -encoding UTF-8 -private -d doc src/*.java
```

No Windows, no PowerShell:

```powershell
javadoc -encoding UTF-8 -private -d doc src\*.java
```

Abrir `doc/index.html`. Os comentários estão antes de cada classe, atributo e método, com `@param`, `@return`, `@author`, `@version` e `@since` quando fazem sentido.

## Relatório

```bash
tectonic -o relatorio relatorio/main.tex
```

O pdf fica em `relatorio/main.pdf`. O pdf e o zip de exemplo do ano passado não se mexem.
