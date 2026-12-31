# language: pt
@lista-de-compras
Funcionalidade: Lista de compras
  O cliente separa os produtos que quer comprar e ajusta as quantidades.

  Contexto:
    Dado que existe um produto cadastrado
    E que estou na loja como cliente

  Cenário: Adicionar um produto
    Quando adiciono o produto na lista de compras
    Então a lista de compras mostra 1 unidade do produto

  Cenário: Aumentar a quantidade
    Dado que adicionei o produto na lista de compras
    Quando aumento a quantidade do produto
    Então a lista de compras mostra 2 unidades do produto

  Cenário: Diminuir a quantidade
    Dado que adicionei o produto na lista de compras
    E que aumentei a quantidade do produto
    Quando diminuo a quantidade do produto
    Então a lista de compras mostra 1 unidade do produto

  Cenário: Limpar a lista
    Dado que adicionei o produto na lista de compras
    Quando limpo a lista de compras
    Então a lista de compras fica vazia

  # Falha hoje por um defeito do front, descrito em docs/defeitos.md.
  @defeito-conhecido
  Cenário: Diminuir a última unidade tira o produto da lista
    Dado que adicionei o produto na lista de compras
    Quando diminuo a quantidade do produto
    Então a lista de compras fica vazia
