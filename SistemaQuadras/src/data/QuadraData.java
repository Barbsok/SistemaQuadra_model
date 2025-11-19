package data;

import model.Cliente;

public class QuadraData implements Crud {
    public boolean incluir(Object obj) {
        return true;
    }
    public boolean alterar(Object obj) {
        return true;
    }
    public boolean excluir(int id) {
       return true; 
    }
    @Override
    public boolean incluir(Cliente obj) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'incluir'");
    }
}
