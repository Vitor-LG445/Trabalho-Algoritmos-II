package model.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.entities.Prestador;
import model.entities.Servico;

public class PrestadorDAO {
    public int cadastrarPrestador(
        String nome, 
        String cpf, 
        String email, 
        String ddd,
        String numero,
        Boolean disponibilidade, 
        ArrayList<Servico> servicos
    ){

        if(nome == null){
            throw new RuntimeException("Nome do prestador não informado");
        }
        if(cpf == null){
            throw new RuntimeException("CPF do prestador não informado");
        }

        String sqlProcedure = ("CALL cadastrarPrestador(?, ?, ?, ?, ?, ?);");
        String sqlServico = ("INSERT INTO servicosprestadores VALUES (? ?);");
        Connection conn = null;

        try{
            conn = DB.getConnection();
            conn.setAutoCommit(false);

            int prestadorID = 0;

            try(CallableStatement st = conn.prepareCall(sqlProcedure)){
                st.setString(1, nome);
                st.setString(2, cpf);
                st.setString(3, email);
                st.setString(4, ddd);
                st.setString(5, numero);
                st.setString(6, Boolean.TRUE.equals(disponibilidade) ? "SIM" : "NÃo");

                boolean hasResultSet = st.execute();
                if(hasResultSet){
                    try(ResultSet rs = st.getResultSet()){
                        if(rs.next()){
                            prestadorID = rs.getInt(1);
                        }
                    }
                }
            }

            if(prestadorID == 0){
                throw new RuntimeException("Não foi possível obter o ID do prestador gerado");
            }

            if(servicos != null && !servicos.isEmpty()){
                try (PreparedStatement stSer = conn.prepareStatement(sqlServico)){
                    for(Servico ser : servicos){
                        stSer.setInt(2, ser.getIdServico());
                        stSer.setInt(1, prestadorID);
                    }
                    stSer.executeBatch();
                }
            }

            conn.commit();
            return prestadorID;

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

    public java.util.List<Prestador> listarTodos() {
    java.util.List<Prestador> lista = new java.util.ArrayList<>();
    String sql = "SELECT * FROM prestador";
    
    try (Connection conn = DB.getConnection();
         PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {
         
        while (rs.next()) {
            Prestador p = new Prestador(
                rs.getInt("id"), 
                rs.getString("nome"), 
                rs.getString("cpf"), 
                rs.getString("email"), 
                rs.getString("ddd"), 
                rs.getString("numero")
            );
            lista.add(p);
        }
    } catch (SQLException e) {
        throw new RuntimeException("Erro ao listar prestadores: " + e.getMessage());
    }
    return lista;
}
}
