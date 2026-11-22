public class Cliente extends Pessoa {
    private String email;
    private String sexo;
    private String estadoCivil;
    private String profissao;

    public Cliente(String nome, String cpf, Endereco endereco, String email, String sexo, String estadoCivil, String profissao) {
        super(nome, cpf, endereco);
        this.email = email;
        this.sexo = sexo;
        this.estadoCivil = estadoCivil;
        this.profissao = profissao;
    }

    public String getEmail() {
        return email;
    }

    public String getSexo() {
        return sexo;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public String getProfissao() {
        return profissao;
    }
}
