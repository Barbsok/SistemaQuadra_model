package model;

import java.time.LocalDateTime;

import com.myapp.model.Status;

public class Pagamento {
    private int id;
    private Status status;
    private LocalDateTime dataPagamento;
    private int codigoTransacao;
    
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
    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }
    public void setDataPagamento(LocalDateTime dataPagamento) {     
        this.dataPagamento = dataPagamento;
    }       
    public int getCodigoTransacao() {
        return codigoTransacao;
    }
    public void setCodigoTransacao(int codigoTransacao) {
        this.codigoTransacao = codigoTransacao;
    }       
    public Pagamento() {
        id = 0;
        status = null;
        dataPagamento = null;
        codigoTransacao = 0;
    }   
   
    public Pagamento(int id, Status status, LocalDateTime dataPagamento, int codigoTransacao) {
        this.id = id;
        this.status = status;
        this.dataPagamento = dataPagamento;
        this.codigoTransacao = codigoTransacao;
    }
    
}
