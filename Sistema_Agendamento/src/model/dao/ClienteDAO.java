package model.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import model.entities.Endereco;

public class ClienteDAO {

    public int cadastrarCliente(
        String nome,
        String cpf,
        String email,
        String ddd,
        String numero,
        Endereco endereco
    ){
        if(nome == null){
            throw new RuntimeException("Nome do cliente não informado");
        }

        String sqlProcedure = ("CALL cadastrarCliente(?, ?, ?, ?, ?, ?);");
        Connection conn = null;
        
        try{
            conn = DB.getConnection();
            conn.setAutoCommit(false);
            
            int clienteId = 0;

            try(CallableStatement st = conn.prepareCall(sqlProcedure)){
                st.setString(1, nome);
                st.setString(2, cpf);
                st.setString(3, email);
                st.setString(4, ddd);
                st.setString(5, numero);
                if(endereco != null){
                    st.setInt(6, endereco.getIdEndereco());
                } else{
                    st.setNull(6, Types.INTEGER);
                }

                boolean hasResultSet = st.execute();
                if(hasResultSet){
                    try(ResultSet rs = st.getResultSet()){
                        if(rs.next()){
                            clienteId = rs.getInt(1);
                        }
                    }
                }
            }

            if(clienteId == 0){
                throw new SQLException("Não foi possível obter o ID do cliente gerado");
            }

            conn.commit();
            return clienteId;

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
