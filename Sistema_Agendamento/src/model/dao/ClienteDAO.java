package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.dao.EnderecoDAO;
import model.dao.TelefoneDAO;
import model.entities.Endereco;
import model.entities.Telefone;


public class ClienteDAO {

    public void cadastrarCliente(String nome, String cpf, String email, ArrayList<Telefone> telefones, Endereco endereco){

        String sql =  ("CALL cadastrarCliente(?, ?, ?);");
        try (Connection conn = DB.getConnection(); PreparedStatement st = conn.prepareStatement(sql)) {
            
            st.setString(1, nome);
            st.setString(2, cpf);
            st.setString(3, email);
            st.executeUpdate();

            ResultSet rs = st.getGeneratedKeys();
            int cliID = rs.getInt(1);

            // Depois criar TelefoneDAO e EnderecoDAO para que facam essa parte
            if(telefones != null){
                
                for(Telefone tel : telefones ){
                    conn.prepareStatement("CALL cadastrarTelefone(" + tel.getDDD() + ", " + tel.getNumero() + ", "+ cliID +");");
                }
                
            }

            if(endereco != null){
                conn.prepareStatement("CALL cadastrarEndereco(" + endereco.getCidade() + ", " + endereco.getRua() + ", " + endereco.getNumero() + ", " + endereco.getReferencia() + ");");
            }

        } catch(SQLException e) {
            throw new RuntimeException("Erro ao cadastrar cliente: " + e.getMessage());
        }
    }
}
