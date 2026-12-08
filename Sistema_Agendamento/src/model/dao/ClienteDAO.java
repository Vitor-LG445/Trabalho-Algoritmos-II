package model.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import model.entities.Cliente;

public class ClienteDAO {

    public int cadastrarCliente(
        String nome,
        String cpf,
        String email,
        String ddd,
        String telefone,
        String cidade,
        String rua,
        String numero,
        String referencia
    ){
        if(nome == null){
            throw new RuntimeException("Nome do cliente não informado");
        }

        String sqlProcedure = ("CALL cadastrarCliente(?, ?, ?, ?, ?, ?, ?, ?, ?, ?);");
        Connection conn = null;
        
        try{
            conn = DB.getConnection();
            conn.setAutoCommit(false);
            
            int clienteId = 0;

            try(CallableStatement st = conn.prepareCall(sqlProcedure)){
                st.setString(1, nome);

                if (!cpf.isEmpty()){
                    st.setString(2, cpf);
                } else{
                    st.setNull(2, Types.CHAR);
                }

                if (!email.isEmpty()){
                    st.setString(3, email);
                } else {
                    st.setNull(3, Types.VARCHAR);
                }

                if (!ddd.isEmpty()){
                    st.setString(4, ddd);
                } else{
                    st.setNull(4, Types.CHAR);
                }
                
                if(!telefone.isEmpty()){
                    st.setString(5, telefone);
                } else{
                    st.setNull(5, Types.CHAR);
                }
                
                if(!cidade.isEmpty()){
                    st.setString(6, cidade);
                    st.setString(7, rua);
                    st.setString(8, numero);
                    st.setString(9, referencia);

                } else{
                    st.setNull(6, Types.VARCHAR);
                    st.setNull(7, Types.VARCHAR);
                    st.setNull(8, Types.VARCHAR);
                    st.setNull(9, Types.VARCHAR);
                }

                st.registerOutParameter(10, Types.INTEGER);

                st.execute();

                clienteId = st.getInt(10);
            }

            if(clienteId == 0){
                throw new RuntimeException("Não foi possível obter o ID do cliente gerado");
            }

            conn.commit();
            return clienteId;

        } catch (SQLException e){
            if(conn != null) {
                try{
                    conn.rollback();
                } catch(SQLException rollbackEx){
                    throw new RuntimeException(rollbackEx.getMessage(), rollbackEx);
                }
            }
            throw new RuntimeException( e.getMessage(), e);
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
                
                Cliente c = new Cliente(
                    rs.getInt("idCliente"), 
                    rs.getString("nome"), 
                    rs.getString("cpf"), 
                    rs.getString("email"), 
                    rs.getString("ddd"), 
                    rs.getString("telefone"),
                    rs.getString("cidade"),
                    rs.getString("rua"),
                    rs.getString("numero"),
                    rs.getString("referencia")
                );
                lista.add(c);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar clientes: " + e.getMessage());
        }
        return lista;
    }
}
