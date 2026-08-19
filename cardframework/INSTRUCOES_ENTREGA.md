# Checklist de Entrega e Instruções de Execução

## Projeto Final (MAP) — Framework de Jogos de Cartas — 2026.1

---

## 1. Checklist de documentos para a entrega

| # | Item | Arquivo |
|---|------|---------|
| 1 | Diagrama UML | `diagrama-uml-nucleo.png` (fonte editável: `diagrama-uml-nucleo.mermaid`) |
| 2 | Relatório (máx. 8 páginas) | `Relatorio_MAP_Blackjack.docx` — **preencher nome da equipe/disciplina na capa antes de entregar** |
| 3 | Código-fonte completo (framework + Blackjack) | dentro de `cardframework-completo.zip`, pasta `src/main/java` |
| 4 | Testes automatizados (JUnit) | dentro de `cardframework-completo.zip`, pasta `src/test/java` |
| 5 | Javadoc da API pública (HTML) | dentro de `cardframework-completo.zip`, pasta `cardframework/docs/` |

Se o formato de entrega da disciplina pedir algo além disso (vídeo de demonstração, print de execução, link de repositório Git), é só pedir ajuda para preparar.

---

## 2. Como rodar o projeto (Maven — recomendado)

**Pré-requisitos:** JDK 17+ instalado (o projeto usa `sealed interface`, recurso do Java 17+) e Maven.

**Passo 1 — Extrair o zip e entrar na pasta:**
```bash
unzip cardframework-completo.zip
cd cardframework
```

**Passo 2 — Rodar os testes automatizados:**
```bash
mvn test
```
Resultado esperado: `Tests run: 21, Failures: 0, Errors: 0`.

**Passo 3 — Rodar o jogo (Blackjack em console):**
```bash
mvn compile exec:java -Dexec.mainClass="com.cardframework.games.blackjack.PartidaBlackjackMain"
```
Se o Maven reclamar que o plugin `exec` não existe, use a compilação manual abaixo.

---

## 3. Alternativa sem Maven (compilação manual)

Use se o Maven não conseguir baixar dependências (rede bloqueada, por exemplo).

**Compilar o código principal:**
```bash
find src/main -name "*.java" > sources.txt
javac -d out @sources.txt
```

**Rodar o Blackjack:**
```bash
java -cp out com.cardframework.games.blackjack.PartidaBlackjackMain
```

**Compilar e rodar os testes** (ajuste os caminhos dos `.jar` do JUnit 5 conforme onde estiverem na máquina, por exemplo em `~/.m2/repository/org/junit/...`):
```bash
find src/test -name "*.java" > sources_test.txt
javac -cp "out:caminho/para/junit-jupiter-api.jar:caminho/para/junit-jupiter-engine.jar" -d out-test @sources_test.txt
java -jar caminho/para/junit-platform-console-standalone.jar --class-path out:out-test --scan-classpath
```

---

## 4. Usando uma IDE (caminho mais simples no dia a dia)

Em **IntelliJ IDEA** ou **Eclipse**: importe o projeto como "Maven Project" apontando para o `pom.xml`. A IDE baixa o JUnit automaticamente.

- Rodar os testes: botão direito na pasta `src/test/java` → **Run Tests**
- Rodar o jogo: botão direito em `PartidaBlackjackMain.java` → **Run**

---

## 5. Gerando o Javadoc novamente (se precisar)

```bash
javadoc -d docs -sourcepath src/main/java -subpackages com.cardframework -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 -windowtitle "CardFramework API"
```
Abra `docs/index.html` no navegador para conferir.
