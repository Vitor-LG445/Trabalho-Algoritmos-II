package model.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EnderecoDAO {
    
    public int cadastrarEndereco(
        String cidade,
        String rua,
        String numero,
        String referencia
    ){
        if (cidade == null){
            throw new RuntimeException("Cidade não informado");
        }
        if (rua == null){
            throw new RuntimeException("Rua não informado");
        }
        if (numero == null){
            throw new RuntimeException("Numero não informado");
        }

        String sqlProcedure = ("CALL cadastrarEndereco(?, ?, ?, ?)");
        Connection conn = null;

        try{
            conn = DB.getConnection();
            conn.setAutoCommit(false);

            int enderecoID = 0;
            try (CallableStatement st = conn.prepareCall(sqlProcedure)){
                st.setString(1, cidade);
                st.setString(2, rua);
                st.setString(3, numero);
                st.setString(4, referencia);

                boolean hasResultSet = st.execute();
                if(hasResultSet){
                    try(ResultSet rs = st.getResultSet()){
                        if(rs.next()){
                            enderecoID = rs.getInt(1);
                        }
                    }
                }
            }

            if(enderecoID == 0){
                throw new RuntimeException("Não foi possível obter o ID do prestador gerado");
            }

            conn.commit();
            return enderecoID;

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
