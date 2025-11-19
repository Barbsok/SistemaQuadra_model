package model;

public class Tipo {
    private int id;
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;               
    }
     
    public Tipo() {
        id = 0;
    }   
    
    public Tipo(int id, String descricao) {
        this.id = id;
    }
    
}
