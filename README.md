# Automação Connectcar - Fluxo Adesão

Este projeto consiste em um framework de automação de testes robusto, desenvolvido em **Java** e utilizando **Selenium WebDriver**. Sua arquitetura é projetada para processar dados de forma eficiente via arquivos **CSV** e gerar relatórios técnicos detalhados em formato **PDF**. O objetivo primordial é automatizar o fluxo de adesão do Connectcar, assegurando a confiabilidade das execuções e a rastreabilidade completa de cada etapa do processo.

## Tecnologias Fundamentais

O framework integra diversas tecnologias essenciais para sua operação, conforme detalhado na tabela a seguir:

| Componente           | Descrição e Função Principal                                                                 |
| :------------------- | :------------------------------------------------------------------------------------------- |
| **Java**             | Linguagem principal para o desenvolvimento da lógica e estrutura do framework.               |
| **Selenium WebDriver**| Ferramenta para interação e automação de ações no navegador Chrome.                         |
| **iText (PDF)**      | Biblioteca utilizada para a geração de relatórios executivos com evidências visuais.         |
| **CSV Reader**       | Implementação de Data-Driven Testing para consumo de massa de dados externa.                 |
| **WebDriverManager** | Gerenciamento automatizado de binários e versões dos drivers de navegação.                   |

## Principais Responsabilidades

O projeto `Main.java` atua como o ponto de entrada da aplicação, orquestrando as seguintes funcionalidades:

*   **Inicialização Sonora:** Emite um sinal sonoro (`playTransformationSound()`) para indicar o início da execução [1].
*   **Geração de Dados:** Utiliza a classe `Generators` para criar dados randômicos e realistas, como datas de nascimento e e-mails [1].
*   **Instanciação de Parâmetros:** Configura as instâncias de `StartParameters` e `LocalVariables` para o ambiente de teste [1].
*   **Configuração de Propriedades:** Define o ambiente de execução com base no arquivo `automation.properties` [1].
*   **Gerenciamento de Execução:** Transfere o controle do fluxo para a classe `Manager` [1].

### `Manager.java`

A classe `Manager.java` desempenha o papel de **Orquestrador de Fluxo** dentro do framework. Ela é responsável por gerenciar todo o ciclo de vida da execução, desde a leitura inicial da massa de dados até a finalização e encerramento dos processos [1].

## Fluxo de Execução Detalhado

O processo de automação é estruturado em uma sequência lógica de etapas:

1.  **`initializeExecution`**: Inicializa o ambiente, lê o CSV e configura o ChromeDriver [2].
2.  **`processCsvData`**: Itera sobre a massa de dados e cria a estrutura de pastas para logs e evidências [2].
3.  **`executeTestCase`**: Coordena as ações de negócio, como Login e o Fluxo de Adesão [2].
4.  **`orquestrador`**: Cria o relatório PDF final com sumários e descrições detalhadas [2].
5.  **`finalizeExecution`**: Encerra as instâncias do driver após a conclusão dos testes [2].

## Pacotes e Módulos Essenciais

### `commons.actions`
Implementa uma camada de abstração para comandos do Selenium, permitindo escrita declarativa. Inclui a classe `ExecutionAction.java`, que centraliza a lógica de interação com elementos (cliques, preenchimento, capturas) [3, 4].

### `commons.browser`
Gerencia o ciclo de vida dos navegadores. A classe `Browser.java` suporta múltiplos navegadores (Chrome e Firefox) e utiliza `WebDriverManager` para autogestão de drivers [5].

### `commons.generators`
O "motor" de dados dinâmicos. Gera CPFs, CNPJs, Placas Mercosul, CEPs e nomes brasileiros válidos em tempo real, eliminando a dependência de planilhas estáticas [7, 11].

### `commons.pdf`
Transforma logs técnicos em documentos executivos. Utiliza a biblioteca `iText` com identidade visual premium e cores semânticas para indicar sucesso ou erro [8].

### `navigation.connectcar`
Organiza o fluxo do usuário em telas lógicas:
*   **`Login.java`**: Gestão de cookies e captura de leads [13].
*   **`MeusDados.java`**: Preenchimento de dados sensíveis com validação de identidade [13].
*   **`Veiculo.java`**: Lógica condicional para placas antigas ou Mercosul [13].
*   **`Endereco.java`**: Integração com API de CEP e preenchimento geográfico [14].

## Parecer Técnico: Maturidade e Robustez

O framework demonstra maturidade superior por três pilares:
1.  **Desacoplamento:** Separação clara entre lógica de negócio e motor de execução [15].
2.  **Resiliência (Smart Waits):** Uso de `Fluent Waits` e `Hover` automático para evitar falhas por latência [15].
3.  **Autonomia de Dados:** Geração orgânica de massa de dados para ciclos contínuos de CI/CD [15].

---
**Desenvolvido por GrooveTech Engineering Team**
*Foco em qualidade, performance e automação inteligente.*

## Referências
[1]: # "Automação Connectcar - Fluxo Adesão. Página 1."
[2]: # "Automação Connectcar - Fluxo Adesão. Página 2."
[3]: # "Automação Connectcar - Fluxo Adesão. Página 3."
[4]: # "Automação Connectcar - Fluxo Adesão. Página 4."
[5]: # "Automação Connectcar - Fluxo Adesão. Página 5."
[7]: # "Automação Connectcar - Fluxo Adesão. Página 7."
[8]: # "Automação Connectcar - Fluxo Adesão. Página 8."
[11]: # "Automação Connectcar - Fluxo Adesão. Página 11."
[13]: # "Automação Connectcar - Fluxo Adesão. Página 13."
[14]: # "Automação Connectcar - Fluxo Adesão. Página 14."
[15]: # "Automação Connectcar - Fluxo Adesão. Página 15."
