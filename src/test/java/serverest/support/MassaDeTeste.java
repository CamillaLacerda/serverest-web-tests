package serverest.support;

import serverest.model.Produto;
import serverest.model.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Cria os dados de cada cenário e apaga tudo no final, inclusive o que foi
 * cadastrado pela tela. Nomes e e-mails são únicos: um cenário não depende de outro.
 */
public class MassaDeTeste {

    private final ApiServeRest api;
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Produto> produtos = new ArrayList<>();
    private Usuario administrador;

    public MassaDeTeste(ApiServeRest api) {
        this.api = api;
    }

    /** Dados para preencher na tela: ainda não existem na API. */
    public Usuario novoUsuario(boolean administrador) {
        String email = "qa-" + UUID.randomUUID() + "@example.com";
        Usuario usuario = new Usuario("Pessoa de Teste", email, "senha-de-teste", String.valueOf(administrador));
        usuarios.add(usuario);
        return usuario;
    }

    /** Dados para preencher na tela: ainda não existem na API. */
    public Produto novoProduto() {
        Produto produto = new Produto("Produto qa-" + UUID.randomUUID(), 150, "Produto de teste", 10);
        produtos.add(produto);
        return produto;
    }

    public Usuario usuarioCadastrado(boolean administrador) {
        Usuario usuario = novoUsuario(administrador);
        api.cadastrar(usuario);
        return usuario;
    }

    public Produto produtoCadastrado() {
        Produto produto = novoProduto();
        api.cadastrar(produto, tokenDeAdministrador());
        return produto;
    }

    /** Os produtos saem primeiro, porque excluí-los exige um administrador que ainda exista. */
    public void limpar() {
        for (Produto produto : produtos) {
            api.produtosComNome(produto.nome())
                    .forEach(encontrado -> api.excluirProduto(encontrado.get("_id"), tokenDeAdministrador()));
        }
        for (Usuario usuario : usuarios) {
            api.usuariosComEmail(usuario.email())
                    .forEach(encontrado -> api.excluirUsuario(encontrado.get("_id")));
        }
    }

    private String tokenDeAdministrador() {
        if (administrador == null) {
            administrador = usuarioCadastrado(true);
        }
        return api.login(administrador);
    }
}
