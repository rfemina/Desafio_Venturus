# 📘 MySchedule – Kotlin Practice Challenge  

Este repositório contém a implementação de uma **Agenda Inteligente** desenvolvida em **Kotlin**, como parte de um desafio prático da **Venturus**.  
O objetivo é aplicar **boas práticas de programação**, explorando desde fundamentos até conceitos de **Orientação a Objetos (OOP)**, de forma simples, clara e extensível.  

---

## 🎯 Motivação  

Durante os estudos, muitas vezes focamos apenas em fazer o código "funcionar".  
Aqui, o foco foi **organizar, evoluir e estruturar** o projeto:  

- Separação clara de responsabilidades  
- Uso de classes para encapsulamento  
- Funções concisas e expressivas  
- Testes práticos com diferentes dados (nomes, mensagens, favoritos)  

---

## ⚙️ Funcionalidades  

✅ **Adicionar contatos**  
- Nome (obrigatório)  
- Favorito (obrigatório)  
- Telefone (opcional, padrão = `"No number"`)  

✅ **Pesquisar contatos**  
- Busca case-insensitive por qualquer parte do nome  

✅ **Listar favoritos ordenados**  
- Apenas nomes dos favoritos, ordenados em ordem alfabética  

✅ **Enviar mensagens**  
- Mensagem obrigatória  
- Remetente opcional (padrão = `"System"`)  
- Cada contato mantém seu histórico de mensagens  

✅ **Exibir mensagens organizadas por contato**  
- Mostra todas as mensagens enviadas para cada pessoa  
- Se não houver mensagens, retorna `"No messages."`  

---

## 🏗️ Estrutura do Projeto  

📦 **Package**  
```kotlin
package com.rafael.scheduler.myschedule

📂 **Contact**  
- Modelo principal com atributos e lógica de mensagens  

📂 **Agenda**  
- Gerencia lista de contatos  
- Funções para busca, favoritos e mensagens  

📂 **Application (main)**  
- Demonstração prática do uso da agenda  
- Adição de contatos, busca, envio de mensagens e listagens  
```
---

## 🧩 Diferenciais  

🔹 **OOP aplicada**: encapsulamento no `Contact` e regras centralizadas na `Agenda`  
🔹 **Código mais expressivo**: nomes de funções em inglês, curtos e objetivos  
🔹 **Dados diferenciados**: contatos, mensagens e fluxo de execução foram refeitos para evitar repetições de outros projetos  
🔹 **Extensível**: fácil adicionar novas regras (ex: exportar contatos, enviar mensagens em lote, etc.)  
