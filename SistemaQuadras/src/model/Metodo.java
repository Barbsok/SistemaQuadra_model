package model;

import com.myapp.model.Status;

public class Metodo{
    private int id;
    private Status status;
   
    public int getId() {
        return id;
    }
    public void setId(int id) {             
        this.id = id;
    }
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {      
        this.status = status;           
    
}
    public Metodo() {
        id = 0;
        status = null;
    }   
   
    public Metodo(int id, Status status) {
        this.id = id;
        this.status = status;
    }       

    
}