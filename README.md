# Construex Core — Arquitetura Desacoplada (SOLID & Camadas)

## 📋 Sobre o Projeto
Núcleo de regras de negócio e persistência de dados do sistema **Construex (Gestão Comercial e PDV)**, refatorado a partir da aplicação desktop em Java Swing para possibilitar o reaproveitamento integral na versão Web.

## 🏗️ Arquitetura e Padrões de Projeto
* **Camadas Desacopladas:** `config`, `model`, `repository`, `dao`, `service` e `app`.
* **Padrões Aplicados:** Factory (`ConnectionFactory`), Repository (interfaces), DAO (`*DAO`) e Service Layer (`*Service`).
* **Princípios SOLID:** Responsabilidade Única (SRP), Aberto/Fechado (OCP), Segregação de Interfaces (ISP) e Inversão de Dependência (DIP).

## ▶️ Como Executar os Testes
1. Certifique-se de que o banco `construex_db` está ativo no MySQL.
2. Abra o projeto no NetBeans IDE e verifique o driver `mysql-connector-j`.
3. Execute a classe `br.com.construex.core.app.Main`.

## 👨‍💻 Autor
* **Giovani Souza**