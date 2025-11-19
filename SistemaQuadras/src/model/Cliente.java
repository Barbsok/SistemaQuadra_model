package model;

import java.util.Date;

public final class Cliente extends Pessoa {
    private Date dataCadastro;
    private String telefone;
    //sobrescrita de método setNome da classe Usuario
    // public void setNomeCliente(String nome) {
    //     super.setNome(nome.toUpperCase());//usuario
    // }

    public Date getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(Date dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Cliente() {
        super();
        dataCadastro = new Date();
        telefone = new String();
    }

    public Cliente(int id, String nome, String email, String senha, Date dataCadastro, String telefone) {
        super(id, nome, email, senha);
        this.dataCadastro = dataCadastro;
        this.telefone = telefone;
    }

    @Override
    public void cadastrar() {
        System.out.println("Cliente - método cadastrar"); 
    }

    public java.sql.Date getDate() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getDate'");
    }

    public Object getPessoa() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPessoa'");
    }

    public void setIdCliente(int int1) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setIdCliente'");
    }

    public void setStatus(String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setStatus'");
    }

    public void setPessoa(Pessoa pessoa) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setPessoa'");
    }

}
