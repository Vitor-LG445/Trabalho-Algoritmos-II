package model.dao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import model.entities.Cliente;
import model.entities.Prestador;
import model.entities.Servico;
import model.enums.StatusAgendamento;

public interface IAgendamentoDAO {
    public int cadastrarAgendamento(
            LocalDate dataAgen,
            LocalTime horario,
            StatusAgendamento status,
            Cliente cliente,
            Prestador prestador,
            Double valorPago,
            List<Servico> servicos,
            Boolean desloca
    );
}
