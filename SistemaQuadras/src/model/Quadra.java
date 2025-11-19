package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.myapp.model.Status;

public class Quadra {
    private int id;
    private int nr;
    private String observacao;
    private Status status;
    private LocalDate dataInicial;
    private LocalDate dataFinal;
    private LocalDateTime horaInicial;
    private LocalDateTime horaFinal;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }   
    public int getNr() {
        return nr;
    }
    public void setNr(int nr) {                     
        this.nr = nr;
    }
    public String getObservacao() {
        return observacao;
    }
    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }                   

    public LocalDate getDataInicial() {
        return dataInicial;
    }
    public void setDataInicial(LocalDate dataInicial) {     
        this.dataInicial = dataInicial;
    }
    public LocalDate getDataFinal() {
        return dataFinal;               
    }
    public void setDataFinal(LocalDate dataFinal) {
        this.dataFinal = dataFinal;
    }
    public LocalDateTime getHoraInicial() {
        return horaInicial;                 
    }
    public void setHoraInicial(LocalDateTime horaInicial) {
        this.horaInicial = horaInicial;
    }
    public LocalDateTime getHoraFinal() {
        return horaFinal;
    }
    public void setHoraFinal(LocalDateTime horaFinal) {
        this.horaFinal = horaFinal;
    }       

    public Quadra(int id, int nr, String observacao, Status status, LocalDate dataInicial, LocalDate dataFinal, LocalDateTime horaInicial, LocalDateTime horaFinal) {
        this.id = id;
        this.nr = nr;
        this.observacao = observacao;
        this.status = status;
        this.dataInicial = dataInicial;
        this.dataFinal = dataFinal;
        this.horaInicial = horaInicial;
        this.horaFinal = horaFinal; 
    }
    public Quadra() {
        id = 0;
        nr = 0;
        observacao = new String();
        status = new Status();
        dataInicial = LocalDate.now();
        dataFinal = LocalDate.now();
        horaInicial = LocalDateTime.now();
        horaFinal = LocalDateTime.now();
    }
    
}
