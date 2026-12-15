# NyxiaProject — Nyxia Elementar

Repositório oficial dos sistemas e modificações desenvolvidos para o servidor **Nyxia SMP**.

## Sobre o Nyxia Elementar

**Nyxia Elementar** é um mod de Minecraft desenvolvido em Java com **NeoForge 26.3** para servir como base de poderes sobrenaturais do **Nyxia SMP**.

O foco do projeto é integrar habilidades elementais, auras e mecânicas sobrenaturais diretamente à experiência vanilla do Minecraft — sem transformar o jogo em um RPG de grinding infinito ou adicionar sistemas excessivamente complexos.

### Princípios do Projeto

* **Vanilla-friendly:** mecânicas e estética pensadas para parecerem parte natural do Minecraft.
* **Simplicidade:** poderes intuitivos, fáceis de entender e usar no dia a dia do servidor.
* **Equilíbrio:** habilidades úteis para exploração e combate sem quebrar a progressão natural do jogo.
* **Identidade visual discreta:** partículas, auras de energia, asas butterfly e efeitos perceptíveis sem poluição visual.
* **Expansibilidade:** arquitetura modular preparada para adicionar novas pedras elementais e habilidades sem comprometer a base.

---

## Funcionalidades

* **Pedras Elementais:** itens sobrenaturais que concedem habilidades ativas e passivas ao jogador.
* **Asas Butterfly e Mobilidade:** mecânicas de voo livre e planar controladas por energia, integradas à movimentação do jogador.
* **Atributos e Recursos:** sistema de energia/poder com HUD dedicada e escalonamento de vida máxima.
* **Efeitos Visuais:** auras e partículas ao redor do personagem sincronizadas entre servidor e cliente.

---

## Arquitetura do Projeto

```text
nyxiaproject.nyxiaelementar
├── client/   # Renderização, HUD de energia, asas butterfly, partículas e captura de input
├── server/   # Tick de servidor, consumo de energia, regras de voo/planar e lógica das pedras
└── common/   # Entrypoint principal, registros (atributos, itens) e payloads de rede