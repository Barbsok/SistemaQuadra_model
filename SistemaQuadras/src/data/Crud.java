package data;

import model.Cliente;

public interface Crud {
    public boolean incluir(Object obj);
    public boolean alterar(Object obj);
    public boolean excluir(int id);
    boolean incluir(Cliente obj) throws Exception;
    
    // public Object buscarPorId(int id);
    // public Object[] buscarTodos();
}
