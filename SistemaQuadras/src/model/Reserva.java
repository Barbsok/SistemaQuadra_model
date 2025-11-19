package model;

import java.time.LocalDate;
import java.util.ArrayList;

import com.myapp.model.Status;

public class Reserva {
    private int id;//PK
    private Cliente cliente;
    private Funcionario funcionario;
    private LocalDate data;
    private double valorTotal;
    private Status status;
    private ArrayList<ReservaQuadras> quadras = new ArrayList<>();
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
        public Funcionario getFuncionario() {
        return funcionario;
    }
    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }
    public LocalDate getData() {
        return data;
    }
    public void setData(LocalDate data) {
        this.data = data;
    }
    public double getValorTotal() {
        return valorTotal;
    }
    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
   
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }
    public ArrayList<ReservaQuadras> getQuadras() {
        return quadras;
    }
    public void setItens(ArrayList<ReservaQuadras> quadras) {
        this.quadras = quadras;
    }
    
    public Reserva(int id, Cliente cliente, Funcionario funcionario, LocalDate data, double valorTotal, Status status, ArrayList<ReservaQuadras> quadras) {
        this.id = id;
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.data = data;
        this.valorTotal = valorTotal;
        this.status = status;
        this.quadras = quadras;
    }
    public Reserva() {
        id = 0;
        cliente = new Cliente();
        funcionario = new Funcionario();
        data = LocalDate.now();
        valorTotal = 0.0;
        status = new Status();
        quadras= new ArrayList<>();
    }


}
