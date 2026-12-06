package model.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.mysql.cj.xdevapi.Type;

import model.entities.Cliente;
import model.entities.Prestador;
import model.entities.Servico;
import model.enums.StatusAgendamento;

public class AgendamentoDAO {

    public int cadastrarAgendamento(
            LocalDate dataAgen,
            LocalTime horario,
            StatusAgendamento status,
            Cliente cliente,
            List<Prestador> prestadores,
            Double valorPago,
            List<Servico> servicos,
            Boolean desloca
    ) {

        if(cliente == null){
            throw new RuntimeException("Cliente inválido ou não informado");
        }
        if(prestadores == null){
            throw new RuntimeException("Prestador inválido ou nenhum informado");
        }
        if(servicos == null){
            throw new RuntimeException("Serviço inválido ou nenhum informado");
        }

        String sqlProcedure = "CALL cadastrarAgendamento(?, ?, ?, ?, ?, ?);";
        String sqlPrestador = "INSERT INTO prestadoresagendados (id_agendamento, id_prestador) VALUES (?, ?);";
        String sqlServico = "INSERT INTO servicosagendados VALUES (?, ?, ?, ?);";

        Connection conn = null;
        try {
            conn = DB.getConnection();
            conn.setAutoCommit(false);

            int agendamentoId = 0;

            try (PreparedStatement st = conn.prepareStatement(sqlProcedure)) {
                st.setBigDecimal(1, BigDecimal.valueOf(valorPago));
                st.setDate(2, Date.valueOf(dataAgen));
                st.setTime(3, Time.valueOf(horario));
                st.setInt(4, cliente.getId());
                st.setString(5, Boolean.TRUE.equals(desloca) ? "SIM" : "NÃO");
                st.setString(6, status.name());

                boolean hasResultSet = st.execute();
                if (hasResultSet) {
                    try (ResultSet rs = st.getResultSet()) {
                        if (rs.next()) {
                            agendamentoId = rs.getInt(1);
                        }
                    }
                }
            }

            if (agendamentoId == 0) {
                throw new SQLException("Não foi possível obter o ID do agendamento gerado.");
            }

            if (prestadores != null && !prestadores.isEmpty()) {
                try (PreparedStatement stPres = conn.prepareStatement(sqlPrestador)) {
                    for (Prestador pres : prestadores) {
                        stPres.setInt(1, agendamentoId);
                        stPres.setInt(2, pres.getId());
                        stPres.addBatch();
                    }
                    stPres.executeBatch();
                }
            }

            if (servicos != null && !servicos.isEmpty()) {
                try (PreparedStatement stSer = conn.prepareStatement(sqlServico)) {
                    for (Servico ser : servicos) {
                        stSer.setInt(1, agendamentoId);
                        stSer.setInt(2, ser.getIdServico());
                        stSer.setBigDecimal(3, BigDecimal.valueOf(ser.getPreco()));
                        
                        if(desloca){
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
                    // log ou tratamento adequado
                }
            }
        }
    }
}
