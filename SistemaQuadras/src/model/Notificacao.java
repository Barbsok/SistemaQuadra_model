package model;

import java.time.LocalDate;

import com.myapp.model.Status;

public class Notificacao{
    private int id;
    private Status status;
    private LocalDate dataEnvio;
    private String tipo;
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
    public LocalDate getDataEnvio() {
        return dataEnvio;                 
    }
    public void setDataEnvio(LocalDate dataEnvio) {
        this.dataEnvio = dataEnvio;
    }                   
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }       
    public Notificacao() {
        id = 0;
        status = null;
        dataEnvio = null;
        tipo = new String();
    }   
   
    public Notificacao(int id, Status status, LocalDate dataEnvio, String tipo) {
        this.id = id;
        this.status = status;
        this.dataEnvio = dataEnvio;
        this.tipo = tipo;
    }       
}