public class CredenciaisAcesso {
    private String usuario;
    private String senhaHash;

    public CredenciaisAcesso(String usuario, String senhaHash) {
        this.usuario = usuario;
        this.senhaHash = validarTamanhoSenha(senhaHash);
    }

    private String validarTamanhoSenha(String senha) {
        if (senha == null || senha.length() < 128) {
            throw new IllegalArgumentException("A senha criptografada deve ter pelo menos 128 caracteres.");
        }
        return senha;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getSenhaHash() {
        return senhaHash;
    }
}

