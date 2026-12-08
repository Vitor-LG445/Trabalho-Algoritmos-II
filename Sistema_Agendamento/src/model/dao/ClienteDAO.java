package model.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import model.entities.Cliente;
import java.util.List;

public class ClienteDAO implements IClienteDAO{

    @Override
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

                if (cpf != null && !cpf.isEmpty()){
                    st.setString(2, cpf);
                } else{
                    st.setNull(2, Types.CHAR);
                }

                if (email != null && !email.isEmpty()){
                    st.setString(3, email);
                } else {
                    st.setNull(3, Types.VARCHAR);
                }

                if (ddd != null && !ddd.isEmpty() && !ddd.isBlank()){
                    st.setString(4, ddd);
                } else{
                    st.setNull(4, Types.CHAR);
                }
                
                if(telefone != null && !telefone.isEmpty() && !telefone.isBlank()){
                    st.setString(5, telefone);
                } else{
                    st.setNull(5, Types.CHAR);
                }
                
                if(cidade != null && !cidade.isEmpty() && !cidade.isBlank()){
                    st.setString(6, cidade);

                } else{
                    st.setNull(6, Types.VARCHAR);
                }

                if(rua != null && !rua.isEmpty() && !rua.isBlank()){
                    st.setString(7, rua);
                } else{
                    st.setNull(7, Types.VARCHAR);
                }

                if(numero != null && !numero.isEmpty() && !numero.isBlank()){
                    st.setString(8, numero);
                } else{
                    st.setNull(8, Types.VARCHAR);
                }

                if(referencia != null && !referencia.isEmpty() && !referencia.isBlank()){
                    st.setString(9, referencia);
                } else{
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

    @Override 
    public List<Cliente> listarTodos() {
        List<Cliente> lista = new java.util.ArrayList<>();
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
