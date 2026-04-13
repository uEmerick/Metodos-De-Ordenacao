# 📊 Métodos de Ordenação em Java (Lista e Arquivo Binário)

Este repositório contém a implementação de diversos **algoritmos de ordenação** desenvolvidos em Java, aplicados em dois contextos principais:

- **Lista Duplamente Encadeada (com orientação a objetos)**
- **Arquivo Binário (com manipulação direta de registros)**

Além disso, o projeto inclui **visualizações animadas com JavaFX** para alguns algoritmos.

---

## 🎯 Objetivo

O objetivo deste trabalho é analisar o comportamento de diferentes algoritmos de ordenação considerando:

- Número de **comparações**
- Número de **movimentações**
- **Tempo de execução**

Essas métricas são coletadas em três cenários distintos:

- Arquivo já ordenado  
- Arquivo em ordem reversa  
- Arquivo com dados aleatórios  

Os resultados são organizados em uma tabela comparativa.

---

## 📚 Algoritmos Implementados

Os seguintes métodos de ordenação foram implementados:

- Inserção Direta
- Inserção Binária
- Seleção Direta
- Bolha
- Shake
- Shell
- Heap
- Quick Sort (com pivô)
- Quick Sort (sem pivô)
- Merge Sort (1ª implementação)
- Merge Sort (2ª implementação)
- Counting Sort
- Bucket Sort
- Radix Sort
- Comb Sort
- Gnome Sort
- Tim Sort

---

## 🧠 Estruturas Utilizadas

### Lista Duplamente Encadeada
- Implementação orientada a objetos
- Manipulação de nós com ponteiros para anterior e próximo

### Arquivo Binário
- Ordenação diretamente em arquivo
- Manipulação de registros com acesso aleatório (`seek`)
- Arquivos com **mínimo de 1024 registros**

---

## 📈 Métricas Coletadas

Para cada algoritmo, foram registradas:

- Comparações programadas
- Equação de comparações
- Movimentações programadas
- Equação de movimentações
- Tempo de execução

---

## 📊 Tabela Gerada

A saída do sistema gera essa tabela:

![Tabela Resultados](./Img/TabelaResultados.png)

---

## 🎨 Visualizações com JavaFX

O projeto também inclui animações para melhor compreensão dos algoritmos:

- Counting Sort (animado)
- Bucket Sort (animado)

As animações mostram passo a passo como os elementos são organizados.

---

## 🛠️ Tecnologias Utilizadas

- Java
- JavaFX
- Programação Orientada a Objetos
- Manipulação de Arquivos Binários

---
