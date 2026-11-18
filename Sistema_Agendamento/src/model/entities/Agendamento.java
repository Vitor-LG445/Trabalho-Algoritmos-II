package model.entities;

import java.time.LocalDate;
import java.time.LocalTime;

public class Agendamento {
    private Integer idAgendamento;
    private LocalDate dataAgen;
    private LocalTime horario;
    private StatusAgendamento status;
    private Cliente cliente;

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
}


