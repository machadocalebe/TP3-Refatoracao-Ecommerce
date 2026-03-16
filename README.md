# TP de Refatoração: Sistema de E-commerce

## Contexto
Este projeto é a entrega da refatoração de um sistema de e-commerce legado. O código original apresentava diversos "Code Smells", como o uso abusivo de listas paralelas, falta de encapsulamento, violação do Princípio da Responsabilidade Única (SRP) e presença de código morto. 

O objetivo desta refatoração foi aplicar princípios de Design Orientado a Objetos para tornar o sistema coeso, seguro e manutenível, sem alterar o seu comportamento final (geração de fatura e envio de e-mail).

## Refatorações Aplicadas (Baseado na Rubrica)

**1. Encapsulamento de Registros e Coleções**
- **Problema:** Atributos do pedido e listas de produtos eram públicos.
- **Solução:** Todos os atributos da classe `Order` foram alterados para `private`. A manipulação da lista de itens agora é feita exclusivamente pelo método seguro `addItem()`.

**2. Substituição de Primitivos por Objetos (Fim das Listas Paralelas)**
- **Problema:** O código usava três listas diferentes (`products`, `quantities`, `prices`) que poderiam facilmente perder o sincronismo.
- **Solução:** Criação da classe `OrderItem` para agrupar as propriedades de um item de compra de forma coesa.

**3. Reposicionamento de Campos (Extração de Classe)**
- **Problema:** Dados do cliente estavam misturados dentro da classe de pedido.
- **Solução:** Criação da classe `Client` para isolar os atributos `name` e `email`.

**4. Ocultação de Delegados e Inversão de Controle**
- **Problema:** A classe `App` (Main) chamava diretamente os métodos de impressão e de envio de e-mail de forma acoplada.
- **Solução:** Criação do método `checkout()` na classe `Order`. Agora, a `App` apenas instrui o fechamento do pedido, e a classe `Order` orquestra a fatura e o e-mail internamente.

**5. Substituição de Código Embutido por Funções Auxiliares**
- **Problema:** Cálculos matemáticos complexos estavam embutidos diretamente nos comandos `System.out.println`.
- **Solução:** Extração de métodos privados com nomes autoexplicativos, como `calculateSubtotal()`, `calculateDiscountAmount()` e `calculateFinalTotal()`.

**6. Remoção de Código Morto**
- **Problema:** A classe `DiscountPolicy` existia no projeto, mas não era utilizada (o cálculo era feito de forma manual e *hardcoded*).
- **Solução:** A lógica da classe `Order` foi atualizada para consumir o método `DiscountPolicy.calculateDiscount()`, reativando o código e centralizando a regra de negócios.

## Como Executar
O projeto foi desenvolvido em Java puro. Para executar via linha de comando:
1. Compile o projeto: `javac App.java`
2. Execute a aplicação: `java App`
*(Ou simplesmente execute a classe `App` diretamente pela sua IDE).*
