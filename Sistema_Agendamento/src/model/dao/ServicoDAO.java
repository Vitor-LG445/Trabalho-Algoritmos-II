package model.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ServicoDAO {
    
    public int cadastrarServico(
        String nome,
        Double preco,
        Double taxaDeslocamento,
        String descricao,
        Integer duracao
    ){
        if(nome == null){
            throw new RuntimeException("Nome do serviço não informado");
        }
        if(preco == null){
            throw new RuntimeException("Preço do serviço não informado");
        }


        String sqlProcedure = ("CALL cadastrarServico(?, ?, ?, ?, ?);");
        Connection conn = null;

        try{
            conn = DB.getConnection();
            conn.setAutoCommit(false);

            int servicoId = 0;

            try(CallableStatement st = conn.prepareCall(sqlProcedure)){
                st.setString(1, nome);
                st.setBigDecimal(2, BigDecimal.valueOf(preco));
                st.setBigDecimal(3, BigDecimal.valueOf(taxaDeslocamento));
                st.setString(4, descricao);
                if(duracao != null){
                    st.setInt(5, duracao);
                } else{
                    st.setNull(6, Types.INTEGER);
                }
                
                boolean hasResultSet = st.execute();
                if(hasResultSet){
                    try(ResultSet rs = st.getResultSet()){
                        if(rs.next()){
                            servicoId = rs.getInt(1);
                        }
                    }
                }
            }

            if(servicoId == 0){
                throw new RuntimeException("Não foi possível obter o ID do servico gerado");
            }

            conn.commit();
            return servicoId;

        } catch (SQLException e){
            if(conn != null) {
                try{
                    conn.rollback();
                } catch(SQLException rollbackEx){
                    throw new RuntimeException("Erro no rollback: " + rollbackEx.getMessage(), rollbackEx);
                }
            }
            throw new RuntimeException("Erro ao cadastrar cliente: " + e.getMessage(), e);
        } finally {
            if (conn != null){
                try{
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException closeEX){
                    // 
                }
            }
        }
    }


}
