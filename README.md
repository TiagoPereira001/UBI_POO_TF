# Repara Santos

Trabalho prático de Programação Orientada a Objetos, UBI, 2026/2027. Tema 8, oficina de manutenção.

Tiago Bolota (54254) e Tiago Pereira (55019).

Menu no terminal para clientes, peças e reparações. Os dados gravam em ficheiro com `ObjectOutputStream`. Ainda não há herança, testes nem jar.

## Correr

Na pasta do projeto. JDK 17. O Tiago Pereira usa macOS. O Tiago Bolota usa Windows.

No Mac, se o `java` não aparecer: `export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"`.

No Mac:

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

No Windows, no PowerShell:

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -encoding UTF-8 -d out src\*.java
java -cp out Main
```

Ao arrancar, o programa lê `dados/clientes.dat`, `dados/pecas.dat` e `dados/reparacoes.dat`. Se ainda não existirem, as listas começam vazias. Grava outra vez quando se adiciona ou altera alguma coisa, e também ao sair com a opção 0. A pasta `dados/` não vai para o git.

A lista completa, incluindo parar e limpar, está em `COMANDOS.md`.

## Ficheiros

- `src/Cliente.java` — nome, telemóvel numérico de 9 dígitos, NIF e morada
- `src/Peca.java` — nome, preço e stock. `baixar` não deixa o stock negativo. `aumentar` soma ao stock. `setPreco` recusa preço zero ou negativo
- `src/Reparacao.java` — aparelho, nome do cliente, estado e data limite (`dd-mm-aaaa`)
- `src/Main.java` — menu, verificações do que se escreve, e a gravação. Entrada errada reabre a pergunta e escreve "Tenta outra vez."

O enunciado ainda pede, e ainda não está no código: herança, classe abstrata, interface, sobrecarga, sobreposição, JavaDoc, JUnit e jar. Do tema 8 faltam o tipo de aparelho, a autorização da reparação, os técnicos, os custos e os pedidos a fornecedores. A data limite já se pergunta no menu. A interface gráfica é opcional.

## Commits

Sem emojis: `tipo: descrição curta`. Por exemplo `feat: adicionar classe cliente`.

## Relatório

LaTeX em `relatorio/main.tex`, com as secções do relatório de exemplo. O pdf, o tex e o zip de exemplo do ano passado não se alteram.
