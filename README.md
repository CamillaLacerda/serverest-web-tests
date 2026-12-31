# Testes Web: ServeRest

[![Testes Web](https://github.com/CamillaLacerda/serverest-web-tests/actions/workflows/testes.yml/badge.svg)](https://github.com/CamillaLacerda/serverest-web-tests/actions/workflows/testes.yml)

Testes automatizados da loja virtual [ServeRest](https://front.serverest.dev) pelo navegador, com Selenium e cenários escritos em português com Cucumber. Os cenários estão em [`src/test/resources/features`](src/test/resources/features).

A API da mesma loja é testada em outro projeto: [serverest-api-tests](https://github.com/CamillaLacerda/serverest-api-tests).

## Resultados

| Grupo | Cenários | Passaram |
|---|---|---|
| Login | 5 | 5 |
| Cadastro | 4 | 4 |
| Produtos | 4 | 4 |
| Lista de compras | 4 | 4 |
| **Total** | **17** | **17** |

Resultado da [execução na `main` em 31/12/2026](https://github.com/CamillaLacerda/serverest-web-tests/actions/runs/53016127404). O relatório é publicado de novo a cada mudança na `main`: **[ver o relatório mais recente](https://camillalacerda.github.io/serverest-web-tests/)**.

O cenário que reproduz o [defeito encontrado](#defeito-encontrado) fica fora dessa conta.

![Resumo do relatório Allure: 17 cenários executados e 17 aprovados](docs/imagens/relatorio-resumo.png)

Cada cenário mostra os passos em português, na ordem em que foram executados:

![Passos do cenário de exclusão de produto no relatório Allure, todos aprovados](docs/imagens/relatorio-exclusao-de-produto.png)

## Exemplo de cenário

```gherkin
Cenário: Senha errada não permite entrar
  Dado que existe um cliente cadastrado
  Quando faço login com a senha errada
  Então vejo a mensagem:
    | Email e/ou senha inválidos |
  E continuo na página de login
```

## Defeito encontrado

Diminuir a última unidade de um produto não o tira da lista de compras. Os passos, a causa provável e o cenário que reproduz o defeito estão no [registro de defeitos](docs/defeitos.md).

## Tecnologias

Java 21, Maven, Selenium WebDriver, Cucumber (Gherkin), JUnit, RestAssured, Allure Report e GitHub Actions.

## Como rodar

Você precisa do Java 21 ou superior, do Node.js 22, do Git e do Google Chrome. O Maven não precisa estar instalado.

1. Em um terminal, suba a loja: a API em `http://localhost:3000` e o front em `http://localhost:8080`. No Windows, use o Git Bash. Na primeira vez o front é baixado e compilado, o que leva alguns minutos.

   ```
   bash ambiente/subir.sh
   ```

2. Em outro terminal, na pasta do projeto, rode os testes:

   ```
   sh mvnw test
   ```

3. Abra o relatório:

   ```
   sh mvnw allure:serve
   ```

No PowerShell, use `.\mvnw.cmd` no lugar de `sh mvnw`.

| Para | Acrescente ao comando |
|---|---|
| Ver o navegador durante os testes | `"-Dheadless=false"` |
| Rodar só um grupo | `"-Dcucumber.filter.tags=@login"` |
| Rodar só o cenário do defeito | `"-Dcucumber.filter.tags=@defeito-conhecido"` |

## Organização

| Pasta | Responsabilidade |
|---|---|
| `ambiente` | Script que sobe a API e o front |
| `resources/features` | Cenários em Gherkin |
| `steps` | Liga cada frase do cenário às ações e às validações |
| `pages` | Page Objects: onde ficam os elementos e como usá-los, sem validações |
| `support` | Navegador, esperas, chamadas à API e limpeza dos dados |
| `model` | Dados de usuário e de produto |

## Decisões

- **Dados criados pela API:** cada cenário prepara o que precisa com RestAssured, inclusive a sessão de quem já está logado. A tela só é usada no que o cenário quer testar, o que deixa os testes mais rápidos e estáveis.
- **Cenários independentes:** cada um abre o próprio navegador, usa dados únicos e apaga o que criou, então a ordem de execução não importa.
- **Sem pausas fixas:** os testes esperam a tela chegar ao estado esperado. Se ela não chega, a falha mostra o que se esperava e o que apareceu, com uma captura de tela no relatório.
- **Loja dentro do pipeline:** o GitHub Actions sobe a API e o front em versões fixas. Assim, uma falha não vem de dados alterados por outra pessoa nem de uma mudança no site público.
- **Só o que a tela oferece:** a página de carrinho do front ainda está em construção, por isso a finalização da compra é testada no projeto de API.
