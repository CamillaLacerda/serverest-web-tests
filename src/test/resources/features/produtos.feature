# language: pt
@produtos
Funcionalidade: Produtos
  O administrador cuida dos produtos e o cliente os encontra na loja.

  Cenário: Administrador cadastra um produto
    Dado que estou logado como administrador
    Quando cadastro um produto
    Então vejo o produto na lista com os dados que informei

  Cenário: Não é possível repetir o nome de um produto
    Dado que existe um produto cadastrado
    E que estou logado como administrador
    Quando tento cadastrar outro produto com o mesmo nome
    Então vejo a mensagem:
      | Já existe produto com esse nome |

  Cenário: Administrador exclui um produto
    Dado que existem dois produtos cadastrados
    E que estou logado como administrador
    Quando excluo o primeiro produto
    Então vejo na lista só o segundo produto
    E o primeiro produto não existe mais na API

  Cenário: Cliente pesquisa um produto pelo nome
    Dado que existem dois produtos cadastrados
    E que estou na loja como cliente
    Quando pesquiso pelo nome do primeiro produto
    Então a loja mostra só esse produto
