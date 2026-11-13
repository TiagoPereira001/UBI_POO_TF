# Repara Santos

Trabalho prático de Programação Orientada a Objetos, UBI, 2026/2027. Tema 8, oficina de manutenção.

Tiago Pereira e Tiago Bolota.

Isto é só o arranque. Três classes e um `main` que cria um cliente, uma peça e uma reparação e imprime. Ainda não há menu, herança, ficheiros, testes nem jar.

## Correr

Na pasta do projeto. JDK 17. Neste Mac, se o `java` não aparecer:

```bash
export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"
```

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Ficheiros

- `src/Cliente.java` — nome e telefone
- `src/Peca.java` — nome, preço e stock, com um `baixar`
- `src/Reparacao.java` — aparelho, nome do cliente e um estado em texto
- `src/Main.java` — cria um de cada e imprime

O resto do enunciado (herança, interface, serialização, JUnit, jar, relatório mais completo) entra depois, aos poucos.

## Commits

Sem emojis: `tipo: descrição curta`. Por exemplo `feat: adicionar classe cliente`.

## Relatório

LaTeX em `relatorio/main.tex`. O pdf e o zip de exemplo do ano passado não se alteram.
