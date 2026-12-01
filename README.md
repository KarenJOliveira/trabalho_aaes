# Sistema de comércio eletrônico

Projeto Java de exemplo para simular as operações principais de um checkout: montagem do carrinho, cálculo de valores, validação da compra, escolha de pagamento, criação e evolução do pedido.

O projeto foi desenvolvido com Maven, Java 21 e JUnit 5. Ele é uma biblioteca de domínio, sem interface gráfica, API HTTP ou persistência em banco de dados.

## Funcionalidades

- Criar produtos e adicionar itens ao carrinho.
- Alterar ou remover itens do carrinho.
- Calcular subtotal, frete e total.
- Aplicar estratégias de frete comuns, expressas ou gratuitas.
- Validar carrinho, cliente e forma de pagamento.
- Realizar pagamento por cartão, PIX ou implementação personalizada.
- Criar pedido a partir do carrinho.
- Adicionar embalagem para presente e seguro ao pedido.
- Evoluir o pedido pelos estados Criado, Pago, Enviado e Entregue.
- Cancelar pedidos enquanto estão no estado Criado.
- Notificar clientes observadores sobre alterações do pedido.

## Pré-requisitos

- Java 21
- Maven 3

## Como executar

```bash
mvn test
```

Para compilar:

```bash
mvn compile
```

## Exemplo de uso

```java
Carrinho carrinho = new Carrinho();
carrinho.adicionarProduto(new Produto(1, "Livro", 20.0f), 1);

Pagamento pagamento = new PagamentoCartao("1234567890123456");
Checkout checkout = new Checkout();

Pedido pedido = checkout.finalizarCompra(
        carrinho,
        new Cliente(),
        pagamento
);

pedido.pagar();
pedido.enviar();
pedido.entregar();
```

O exemplo cria um carrinho com um produto, calcula seu total com o frete comum e conclui o pagamento. Os métodos `pagar`, `enviar` e `entregar` respeitam as regras do estado atual.

## Fluxo de funcionamento

### Montagem do carrinho

```mermaid
flowchart TD
    A[Produto] --> B[ItemCarrinho]
    B --> C[Carrinho]
    C --> D[Calcular subtotal]
    C --> E[Calcular frete]
    D --> F[Calcular total]
    E --> F
```

`Carrinho` mantém uma lista de `ItemCarrinho`. Cada item associa um produto à quantidade comprada e informa o subtotal correspondente. O frete padrão é `FreteComum`.

### Finalização da compra

```mermaid
sequenceDiagram
    participant C as ClienteConsumidor
    participant CK as Checkout
    participant F as CheckoutFacade
    participant V as Cadeia de validadores
    participant P as Pagamento
    participant PD as Pedido

    C->>CK: validarCompra(...)
    CK->>F: validarDadosCompra(...)
    F->>V: Carrinho -> Cliente -> Pagamento

    C->>CK: finalizarCompra(...)
    CK->>F: finalizarCompra(...)
    F->>PD: criar pedido, se necessário
    F->>P: pagar(total)
    alt Pagamento aprovado
        P-->>F: true
        F->>PD: pagar()
        F->>C: limpar carrinho
    else Pagamento recusado
        P-->>F: false
        F-->>CK: IllegalArgumentException
    end
```

O `Checkout` é a fachada externa simples. A `CheckoutFacade` concentra os detalhes de validação e finalização. Se o pagamento retornar `false`, ou lançar uma exceção, a compra não é concluída e o carrinho não é limpo.

### Ciclo de vida do pedido

```mermaid
stateDiagram-v2
    [*] --> Criado
    Criado --> Pago: pagar()
    Criado --> Cancelado: cancelar()
    Pago --> Enviado: enviar()
    Enviado --> Entregue: entregar()
```

As transições não permitidas são ignoradas pelos objetos de estado e retornam `false`. Exemplos:

- Não é possível enviar um pedido recém-criado.
- Não é possível cancelar um pedido já pago.
- Não é possível entregar um pedido mais de uma vez.

## Padrões de projeto utilizados

### Strategy

A interface `FreteStrategy` define a forma de calcular o frete. `FreteComum`, `FreteExpresso` e `FreteGratis` fornecem implementações intercambiáveis. O mesmo padrão é usado pela interface `Pagamento`, implementada por `PagamentoCartao` e `PagamentoPix`.

### Decorator

`PedidoDecorator` envolve outro `Pedido` sem substituir sua interface. `Seguro` e `EmbalagemPresente` agregam valores e descrições ao pedido decorado.

Exemplo:

```java
Pedido pedido = new Seguro(
        new EmbalagemPresente(
                new Pedido(carrinho)
        )
);
```

Os decoradores podem ser combinados em cadeia e seus valores são somados ao total.

### State

`PedidoEstado` representa o estado atual de um pedido. As subclasses implementam as transições válidas em cada situação:

- `PedidoEstadoCriado`
- `PedidoEstadoPago`
- `PedidoEstadoEnviado`
- `PedidoEstadoEntregue`
- `PedidoEstadoCancelado`

Os estados concretos são instâncias únicas obtidas pelos métodos `getInstance()`.

### Chain of Responsibility

`ValidadorCheckout` mantém uma referência opcional para o próximo validador. A cadeia montada pela `CheckoutFacade` valida nesta ordem:

1. Carrinho não vazio.
2. Cliente informado.
3. Forma de pagamento informada.

Cada etapa pode interromper o fluxo lançando `IllegalArgumentException`.

### Facade

`CheckoutFacade` esconde a montagem da cadeia de validação e a coordenação entre carrinho, pagamento e pedido. `Checkout` oferece os métodos públicos que delegam essas operações.

### Observer

`Pedido` herda `java.util.Observable`. `Cliente` implementa `java.util.Observer` e pode ser registrado por `adicionarObserver(Pedido)`. Alterações podem ser comunicadas por `atualizarPedido()`.

## Testes

A suíte JUnit cobre:

- Operações e cálculos do carrinho.
- Validações do checkout.
- Pagamentos aprovados e recusados.
- Limpeza do carrinho após aprovação.
- Composição de pedidos decorados.
- Transições válidas e inválidas do pedido.

O projeto contém 44 testes em três classes de teste.

# Diagrama de classes

```mermaid
classDiagram
    direction LR

    class Carrinho
    class ItemCarrinho
    class Produto
    class Cliente
    class Checkout
    class CheckoutFacade

    class FreteStrategy {
        <<interface>>
    }
    class FreteComum
    class FreteExpresso
    class FreteGratis

    class Pagamento {
        <<interface>>
    }
    class PagamentoCartao
    class PagamentoPix

    class Pedido
    class PedidoDecorator {
        <<abstract>>
    }
    class EmbalagemPresente
    class Seguro

    class PedidoEstado {
        <<abstract>>
    }
    class PedidoEstadoCriado
    class PedidoEstadoPago
    class PedidoEstadoEnviado
    class PedidoEstadoEntregue
    class PedidoEstadoCancelado

    class ValidadorCheckout {
        <<abstract>>
    }
    class ValidadorCarrinho
    class ValidadorCliente
    class ValidadorPagamento

    Carrinho "1" *-- "0..*" ItemCarrinho : itens
    Carrinho --> FreteStrategy : frete
    ItemCarrinho "*" --> "1" Produto : produto

    FreteComum ..|> FreteStrategy
    FreteExpresso ..|> FreteStrategy
    FreteGratis ..|> FreteStrategy

    PagamentoCartao ..|> Pagamento
    PagamentoPix ..|> Pagamento

    Checkout --> CheckoutFacade
    Checkout --> Carrinho
    Checkout --> Cliente
    Checkout --> Pagamento
    Checkout --> Pedido

    CheckoutFacade --> Carrinho
    CheckoutFacade --> Cliente
    CheckoutFacade --> Pagamento
    CheckoutFacade --> Pedido
    CheckoutFacade --> ValidadorCheckout : cadeia

    ValidadorCarrinho --|> ValidadorCheckout
    ValidadorCliente --|> ValidadorCheckout
    ValidadorPagamento --|> ValidadorCheckout
    ValidadorCheckout "1" --> "0..1" ValidadorCheckout : proximo

    Pedido "1" *-- "0..*" ItemCarrinho : itens
    Pedido --> PedidoEstado : estado
    Cliente ..> Pedido : observa

    PedidoDecorator --|> Pedido
    PedidoDecorator o-- Pedido : pedido decorado
    EmbalagemPresente --|> PedidoDecorator
    Seguro --|> PedidoDecorator

    PedidoEstadoCriado --|> PedidoEstado
    PedidoEstadoPago --|> PedidoEstado
    PedidoEstadoEnviado --|> PedidoEstado
    PedidoEstadoEntregue --|> PedidoEstado
    PedidoEstadoCancelado --|> PedidoEstado
```
