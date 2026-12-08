package model.entities;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

import model.enums.StatusAgendamento;

public class Agendamento {
    private Integer idAgendamento;
    private LocalDate dataAgen;
    private LocalTime horario;
    private StatusAgendamento status;
    private Cliente cliente;
    private Prestador prestador;
    private Double valorPago;
    private ArrayList<Servico> servicos;
    private Boolean desloca;

    public Agendamento(Integer idAgendamento, LocalDate dataAgen, LocalTime horario, StatusAgendamento status, Cliente cliente){
        this.idAgendamento = idAgendamento;
        this.dataAgen = dataAgen;
        this.horario = horario;
        this.status = status;
        this.cliente = cliente;
    }

    public Integer getIdAgendamento(){
        return idAgendamento;
    }

    public void setIdAgendamento(Integer id){
        idAgendamento = id;
    }

    public LocalDate getDataAgen(){
        return dataAgen;
    }

    public void setDataAgen(LocalDate data){
        dataAgen = data;
    }

    public LocalTime getHorario(){
        return horario;
    }

    public void setHorario(LocalTime hora){
        horario = hora;
    }

    public StatusAgendamento getStatusAgen(){
        return status;
    }

    public void setStatusAgen(StatusAgendamento novoStatus){
        status = novoStatus;
    }

    public Cliente getCliente(){
        return cliente;
    }

    public void setCliente(Cliente novoCliente){
        cliente = novoCliente;
    }

    public Prestador getPrestador(){
        return prestador;
    }

    public void setPrestador(Prestador novoPrestador){
        prestador = novoPrestador;
    }

    public Double getValorPago(){
        return valorPago;
    }

    public Boolean getDesloca(){
        return desloca;
    }

    public void setDesloca(boolean novoDesloca){
        desloca = novoDesloca;
    }

    public ArrayList<Servico> getServicos(){
        return servicos;
    }

    public void addServico(Servico novoServico){
        servicos.add(novoServico);
    }

    public void remServico(Servico servico){
        int index = servicos.indexOf(servico);
        servicos.remove(index);
    }

    @Override
    public String toString(){
        return "Cliente: " + cliente.getNome() + "\nPrestador: " + prestador.getNome();
    }
}
