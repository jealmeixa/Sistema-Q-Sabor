/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.DAO;

import java.sql.*;
import Model.cliente;
import Model.clientebuilder;
import Config.ConectaDB;
import Config.SegurancaUtil;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SAMSUNG
 */
public class clienteDAO {

    public boolean cadastrar(cliente cli) throws ClassNotFoundException {
        Connection conn = null;
        PreparedStatement stmt = null;
        String sql = "INSERT INTO cliente (nome, email, rgm, senha, cpf) VALUES (?, ?, ?, ?, ?)";

        try {
            conn = ConectaDB.conectar();
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, cli.getNome());
            stmt.setString(2, cli.getEmail());
            stmt.setString(3, cli.getRgm());
            stmt.setString(4, SegurancaUtil.gerarHash(cli.getSenha()));
            stmt.setString(5, cli.getCpf());

            stmt.executeUpdate();
            return true;
        } catch (SQLException ex) {
            System.out.println("Erro no cadastro: " + ex.getMessage());
            return false;
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
            }
        }
    }

    
    public cliente logar(String rgm, String senha) throws ClassNotFoundException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM cliente WHERE rgm = ? AND senha = ?";

        try {
            conn = ConectaDB.conectar();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, rgm);
            stmt.setString(2, SegurancaUtil.gerarHash(senha));

            rs = stmt.executeQuery();

           if (rs.next()) {
            cliente cli = new clientebuilder()
                    .comNome(rs.getString("Nome"))
                    .comEmail(rs.getString("Email"))
                    .comRgm(rs.getString("RGM"))
                    .comCpf(rs.getString("CPF"))
                    .constroi();
            return cli;
        }
        } catch (SQLException ex) {
            System.out.println("Erro no login: " + ex.getMessage());
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
            }
        }
        return null;
    }

}
