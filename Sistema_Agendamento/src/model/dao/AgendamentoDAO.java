package model.dao;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import model.entities.Cliente;
import model.entities.Prestador;
import model.entities.Servico;
import model.enums.StatusAgendamento;

public class AgendamentoDAO implements IAgendamentoDAO{

    @Override
    public int cadastrarAgendamento(
            LocalDate dataAgen,
            LocalTime horario,
            StatusAgendamento status,
            Cliente cliente,
            Prestador prestador,
            Double valorPago,
            List<Servico> servicos,
            Boolean desloca
    ) {

        if(cliente == null){
            throw new RuntimeException("Cliente inválido ou não informado");
        }
        if(prestador == null){
            throw new RuntimeException("Prestador inválido ou nenhum informado");
        }
        if(servicos == null){
            throw new RuntimeException("Serviço inválido ou nenhum informado");
        }

        String sqlProcedure = "CALL cadastrarAgendamento(?, ?, ?, ?, ?, ?, ?, ?);";
        String sqlServico = "INSERT INTO servicosagendados VALUES (?, ?, ?, ?);";

        Connection conn = null;
        try {
            conn = DB.getConnection();
            conn.setAutoCommit(false);

            int agendamentoId = 0;

            try (CallableStatement st = conn.prepareCall(sqlProcedure)) {
                st.setBigDecimal(1, BigDecimal.valueOf(valorPago));
                st.setDate(2, Date.valueOf(dataAgen));
                st.setTime(3, Time.valueOf(horario));
                st.setInt(4, cliente.getId());
                st.setInt(5, prestador.getId());
                st.setString(6, Boolean.TRUE.equals(desloca) ? "SIM" : "NAO");
                st.setString(7, status.name());
                st.registerOutParameter(8, Types.INTEGER);

                st.execute();
                agendamentoId = st.getInt(8);
            }

            if (agendamentoId == 0) {
                throw new SQLException("Não foi possível obter o ID do agendamento gerado.");
            }

            if (servicos != null && !servicos.isEmpty()) {
                try (PreparedStatement stSer = conn.prepareStatement(sqlServico)) {
                    for (Servico ser : servicos) {
                        stSer.setInt(1, ser.getIdServico());
                        stSer.setInt(2, agendamentoId);
                        stSer.setBigDecimal(3, BigDecimal.valueOf(ser.getPreco()));
                        
                        if(Boolean.TRUE.equals(desloca)){
                            Double taxaDesl = ser.getTaxaDeslocamento();

                            if(taxaDesl == null){
                                stSer.setBigDecimal(4, BigDecimal.valueOf(0));
                            } else{
                                stSer.setBigDecimal(4, BigDecimal.valueOf(ser.getTaxaDeslocamento()));
                            }
                            
                        } else{
                            stSer.setNull(4, Types.DECIMAL);
                        }
                        stSer.addBatch();
                    }
                    stSer.executeBatch();
                }
            }

            conn.commit();
            return agendamentoId;

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackEx) {
                    throw new RuntimeException("Erro no rollback: " + rollbackEx.getMessage(), rollbackEx);
                }
            }
            throw new RuntimeException("Erro ao cadastrar agendamento: " + e.getMessage(), e);
        } finally {
            if (conn != null) {

                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException closeEx) {
                    
                }
            }
        }
    }
}
