# Defeitos encontrados

## Diminuir a última unidade não tira o produto da lista de compras

- **Onde:** front da ServeRest, página "Lista de Compras" (`/minhaListaDeProdutos`)
- **Versão:** [`5cd80fb`](https://github.com/ServeRest/front/tree/5cd80fb5111313547ff6d9ee7d82aabe71673591)
- **Encontrado em:** 31/12/2026

**Passos**

1. Entrar na loja como cliente.
2. Adicionar um produto na lista de compras.
3. Na lista, clicar em "-" com o produto em 1 unidade.

**Resultado esperado:** o produto sai da lista e aparece "Seu carrinho está vazio".

**Resultado obtido:** nada acontece e o produto continua com 1 unidade. A única saída é "Limpar Lista", que tira também os outros produtos.

**Causa provável:** em `src/services/cart.js`, a função `deleteItem` compara o campo `id` de cada produto, mas os produtos são guardados com o campo `_id`. Como o campo não existe, nenhum produto é removido.

**Cenário automatizado:** "Diminuir a última unidade tira o produto da lista", com a tag `@defeito-conhecido`. Ele descreve o comportamento correto e fica fora da execução normal até o defeito ser corrigido. Para reproduzir:

```
sh mvnw test "-Dcucumber.filter.tags=@defeito-conhecido"
```
