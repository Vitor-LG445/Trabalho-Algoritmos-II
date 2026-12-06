package model.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import model.entities.Cliente;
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

    public java.util.List<Cliente> listarTodos() {
    java.util.List<Cliente> lista = new java.util.ArrayList<>();
    String sql = "SELECT * FROM cliente"; 
    
    try (Connection conn = DB.getConnection();
         PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {
         
        while (rs.next()) {
            Endereco end = new Endereco(0, "", "", "", "");
            
            Cliente c = new Cliente(
                rs.getInt("id"), 
                rs.getString("nome"), 
                rs.getString("cpf"), 
                rs.getString("email"), 
                rs.getString("ddd"), 
                rs.getString("numero"), 
                end
            );
            lista.add(c);
        }
    } catch (SQLException e) {
        throw new RuntimeException("Erro ao listar clientes: " + e.getMessage());
    }
    return lista;
}
}
