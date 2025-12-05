# Projeto de Automação de Testes Web com Selenium WebDriver (TP3)

Este projeto foi desenvolvido como parte da avaliação "Teste de Performance 3" da disciplina de Engenharia de Testes de Software do Instituto Infnet. O objetivo principal é aplicar conceitos de testes automatizados de interface (UI) e aceitação em uma aplicação web simulada (e-commerce).

## 🎯 Objetivo do Projeto

Desenvolver scripts de testes automatizados robustos utilizando Selenium WebDriver em Java, garantindo a qualidade, confiabilidade e funcionamento correto das funcionalidades críticas de uma loja online. O projeto simula o papel de um analista de QA (Quality Assurance) configurando um ambiente de testes do zero e cobrindo cenários de ponta a ponta (E2E).

## 🛠️ Tecnologias e Ferramentas
- **Linguagem**: Java
- **Automação Web**: Selenium WebDriver
- **Gestão de Drivers**: WebDriver Manager
- **Test Runner**: JUnit 5
- **Build Tool**: Maven
- **IDE**: IntelliJ IDEA

## 📋 Escopo e Funcionalidades Testadas

O projeto aborda nove tópicos principais de automação web, demonstrando as seguintes competências:

1. **Fundamentos e Configuração**
    - Compreensão dos componentes do ecossistema Selenium (WebDriver, Grid e IDE).
    - Configuração de ambiente de testes em Java, incluindo a gestão de dependências e drivers de navegador.

3. **Interação com Elementos Web**
    - Automação de fluxos de cadastro de usuários e envio de formulários de contato.
    - Manipulação de diferentes inputs HTML, como campos de texto, botões e validação de pop-ups.

5. **Autenticação e Navegação**
    - Testes de cenários de Login (sucesso e falha) e Logout.
    - Validação de redirecionamento de URLs e integridade da navegação.

7. **Componentes Complexos de UI**
    - Preenchimento de formulários complexos interagindo com Radio Buttons, Checkboxes e Dropdowns (menus suspensos).
    - Tratamento de alertas e janelas de diálogo do navegador.

9. **Gerenciamento de Sessão e Cookies**
    - Implementação de login persistente através da manipulação de Cookies e Web Storage.
    - Otimização do tempo de execução dos testes ao reutilizar sessões autenticadas.

11. **Evidências de Teste (Screenshots)**
    - Desenvolvimento de scripts para captura automática de Screenshots (captura de tela) da página inteira ou de elementos específicos para fins de debug e evidência de falhas.

13. **Fluxos de E-commerce (Carrinho e Checkout)**
    - Automação do fluxo de compras: adição de produtos ao carrinho e validação de checkout.
    - Verificação da quantidade de itens e integridade dos dados do carrinho de compras.

15. **Técnicas Avançadas de Interação**
    - Execução de Scroll (rolagem de página) automático para interagir com elementos que não estão visíveis na viewport inicial.
    - Validação de elementos visíveis versus elementos presentes no DOM.

--------------------------------------------------------------------------------
Nota: Este repositório contém a implementação prática dos exercícios propostos, demonstrando a aplicação de boas práticas em Engenharia de Testes de Software.
*Desenvolvido por [Leonardo Muniz](https://github.com/leonardo-muniz) como requisito avaliativo da disciplina de Engenharia de Software.*
