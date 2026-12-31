package serverest.support;

import serverest.model.Produto;
import serverest.model.Usuario;

/** O que um passo precisa contar para o outro. Cada cenário recebe um objeto novo. */
public class Contexto {

    public Usuario usuario;
    public Produto produto;
    public Produto outroProduto;
}
