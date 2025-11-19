package model;

public abstract class Pessoa {
    private int id;
    private String nome;
    private String email;
    private String senha;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public final void setNome(String nome) {
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Pessoa() {
        id = 0;
        nome = new String();
        email = new String();
        senha = new String();
    }
    public Pessoa(int id, String nome, String email, String senha) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }
    public abstract void cadastrar(); //obrigatória a implementação nas subclasses
    public abstract void setIdPessoa(int int1);
}
