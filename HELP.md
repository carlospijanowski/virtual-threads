# Roadmap de estudo — Platform Threads e Virtual Threads em Java/Spring Boot

## Objetivo

Evoluir do entendimento básico até uma comparação prática e avançada entre **platform threads** e **virtual threads**, conseguindo **ver o comportamento no log**, comparar cenários e tirar conclusões reais no projeto.

---

## Etapa 1 — Fundamentos visíveis no log

**Meta:** entender o que é uma thread no seu projeto Spring Boot e enxergar isso claramente.

### O que vamos fazer

* Criar um endpoint simples.
* Logar:

    * nome da thread
    * tipo de thread
    * horário de início e fim
* Entender o comportamento padrão do Spring Boot/Tomcat.

### O que você deve aprender

* O que é a thread que atende a requisição HTTP.
* Como identificar no log a thread de execução.
* Diferença entre requisição síncrona e concorrência observável.

---

## Etapa 2 — Simular I/O bloqueante

**Meta:** montar um cenário realista onde threads fazem sentido.

### O que vamos fazer

* Criar um service que simula chamada de banco/API usando `Thread.sleep(...)`.
* Expor endpoints como:

    * `/platform/basico`
    * `/virtual/basico`
* Logar tempo de início/fim por chamada.

### O que você deve aprender

* Por que threads importam em cenários com I/O.
* Como uma chamada bloqueante “prende” uma thread.
* Por que esse tipo de cenário é o mais didático para estudar virtual threads.

---

## Etapa 3 — Platform threads na prática

**Meta:** estudar a abordagem tradicional.

### O que vamos fazer

* Criar um fluxo com `ExecutorService` tradicional.
* Testar com:

    * `newFixedThreadPool(...)`
    * uma ou mais tarefas concorrentes
* Mostrar no log o nome das threads do pool.

### O que você deve aprender

* O que é uma platform thread.
* O que é pool fixo.
* Como várias tarefas competem por poucas threads.
* Por que isso pode virar gargalo em alta concorrência.

---

## Etapa 4 — Virtual threads na prática

**Meta:** comparar com a abordagem moderna.

### O que vamos fazer

* Usar `Executors.newVirtualThreadPerTaskExecutor()`.
* Rodar o mesmo cenário da etapa anterior.
* Comparar logs, nomes de threads, quantidade de tarefas e tempo total.

### O que você deve aprender

* O que é uma virtual thread.
* Por que ela é boa para I/O.
* O que muda na prática em relação à thread tradicional.

---

## Etapa 5 — Comparação controlada

**Meta:** comparar as duas abordagens com evidência.

### O que vamos fazer

* Subir endpoints equivalentes para platform e virtual threads.
* Fazer chamadas simultâneas.
* Comparar:

    * tempo total
    * nomes das threads
    * organização do log
    * comportamento sob concorrência

### O que você deve aprender

* Como argumentar tecnicamente quando usar cada abordagem.
* O que significa dizer que virtual thread é boa para I/O-bound.
* O que continua igual nas duas abordagens.

---

## Etapa 6 — Observabilidade do estudo

**Meta:** deixar o experimento “visível”.

### O que vamos fazer

* Padronizar logs.
* Adicionar identificador por requisição.
* Medir duração por tarefa.
* Logar thread, endpoint e tempo.

### O que você deve aprender

* Como demonstrar o estudo com evidência.
* Como apresentar isso em entrevista ou review técnico.

---

## Etapa 7 — Limitações e cuidados

**Meta:** não estudar virtual threads de forma ingênua.

### O que vamos fazer

* Discutir quando **não** esperar milagre.
* Ver por que CPU-bound não é o melhor caso.
* Falar de:

    * `ThreadLocal`
    * `synchronized`
    * pools tradicionais
    * bibliotecas bloqueantes

### O que você deve aprender

* Onde virtual threads brilham.
* Onde não resolvem o problema.
* Quais cuidados práticos importam em projeto real.

---

## Etapa 8 — Cenário avançado com Spring Boot

**Meta:** aproximar do mundo real.

### O que vamos fazer

* Simular uma operação bancária ou do Restaurante Michelli com várias chamadas externas concorrentes.
* Exemplo:

    * consultar cliente
    * consultar estoque/limite
    * consultar antifraude
* Fazer versão com platform threads e virtual threads.

### O que você deve aprender

* Como aplicar isso em arquitetura backend real.
* Como explicar o valor técnico da solução.

---

## Etapa 9 — Fechamento técnico

**Meta:** consolidar aprendizado.

### Entregáveis esperados

* Você saberá explicar:

    * o que é platform thread
    * o que é virtual thread
    * quando usar cada uma
    * por que virtual threads fazem sentido em I/O
    * como provar isso em log
* Você terá endpoints comparativos no projeto.
* Você terá material para falar disso em entrevista com segurança.

---

## Ordem recomendada de execução

1. Ver a thread padrão no log.
2. Simular I/O bloqueante.
3. Implementar pool tradicional.
4. Implementar virtual threads.
5. Comparar.
6. Refinar logs.
7. Discutir limitações.
8. Fazer cenário realista.

---

## Próximo passo

Começar pela **Etapa 1**, criando um endpoint mínimo e logando claramente a thread que atende a requisição.
