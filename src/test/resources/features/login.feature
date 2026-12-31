# language: pt
@login
Funcionalidade: Login
  Quem compra vai para a loja, quem administra vai para o painel
  e quem não se identifica não entra.

  Cenário: Cliente entra na loja
    Dado que existe um cliente cadastrado
    Quando faço login com os dados corretos
    Então vejo a página inicial da loja

  Cenário: Administrador entra no painel
    Dado que existe um administrador cadastrado
    Quando faço login com os dados corretos
    Então vejo o painel do administrador

  Cenário: Senha errada não permite entrar
    Dado que existe um cliente cadastrado
    Quando faço login com a senha errada
    Então vejo a mensagem:
      | Email e/ou senha inválidos |
    E continuo na página de login

  Cenário: E-mail e senha são obrigatórios
    Quando tento entrar sem preencher os campos
    Então vejo as mensagens:
      | Email é obrigatório    |
      | Password é obrigatório |
    E continuo na página de login

  Cenário: A loja exige login
    Quando abro a loja sem fazer login
    Então sou levado para a página de login
