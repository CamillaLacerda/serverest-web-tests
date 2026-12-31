package serverest.model;

/** A API recebe "administrador" como texto: "true" ou "false". */
public record Usuario(String nome, String email, String password, String administrador) {
}
