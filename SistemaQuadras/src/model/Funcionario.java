package model;

public final  class Funcionario extends Pessoa {
    private String login;

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public Funcionario() {
        super();
        login = new String();
    }

    public Funcionario(int id, String nome, String email, String senha, String login) {
        super(id, nome, email, senha);
        this.login = login;
    }

    @Override
    public void cadastrar() {
        System.out.println("teste cadastrar funcionário"); }

    @Override
    public void setIdPessoa(int int1) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setIdPessoa'");
    }
    }
