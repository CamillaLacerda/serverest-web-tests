# language: pt
@cadastro
Funcionalidade: Cadastro de usuário
  Quem se cadastra já entra no sistema, na área que corresponde ao seu perfil.

  Cenário: Cliente se cadastra e entra na loja
    Quando me cadastro como cliente
    Então vejo a mensagem:
      | Cadastro realizado com sucesso |
    E vejo a página inicial da loja

  Cenário: Administrador se cadastra e entra no painel
    Quando me cadastro como administrador
    Então vejo a mensagem:
      | Cadastro realizado com sucesso |
    E vejo o painel do administrador

  Cenário: Não é possível repetir o e-mail
    Dado que existe um cliente cadastrado
    Quando tento me cadastrar com o mesmo e-mail
    Então vejo a mensagem:
      | Este email já está sendo usado |

  Cenário: Nome, e-mail e senha são obrigatórios
    Quando tento me cadastrar sem preencher os campos
    Então vejo as mensagens:
      | Nome é obrigatório     |
      | Email é obrigatório    |
      | Password é obrigatório |
