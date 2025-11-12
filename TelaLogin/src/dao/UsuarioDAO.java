/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import model.ConnectionFactory;
import model.Usuario;

/**
 *
 * @author PCFernando
 */
public class UsuarioDAO {
    
    public Usuario verificarLogin(String login, String senha) { //Uma função que espera um objeto Usuario recebendo como parametros login e senha
        String sql = "SELECT * FROM t_usuarios WHERE login = ? AND senha = ?";
        
        Usuario usuario = null; //Inicializa o Usuario como null e da erro no login caso não encontre o login e senha informado

        try (Connection conn = (Connection) ConnectionFactory.getConnection(); //Pede o connection factory para abrir a conexão 
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, login); //Subistitui os dados na consulta do SQL
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) { //Caso tudo ocorra bem ele instancia esse usuario que antes era null e preenche todas as suas informações que estão no banco
                if (rs.next()) {
                    usuario = new Usuario(); //O que antes era null agora recebe um novo objeto Usuario
                    usuario.setId(rs.getInt("id")); //Pega cada valor das colunas e coloca dentro do objeto usuario 
                    usuario.setNome(rs.getString("nome"));
                    usuario.setLogin(rs.getString("login"));
                    usuario.setSenha(rs.getString("senha"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao verificar o login: " + e.getMessage());
            e.printStackTrace();
        }
        
        return usuario;
    }
}
