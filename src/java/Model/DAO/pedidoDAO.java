/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.DAO;

import Config.ConectaDB;
import java.sql.*;
import Model.pedido;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.text.SimpleDateFormat;

/**
 *
 * @author SAMSUNG
 */
public class pedidoDAO {

    public int registrarPedido(pedido ped) throws ClassNotFoundException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        String sql = "INSERT INTO pedido (CPF, Quantidade, Data, valor_total) VALUES (?, ?, ?, ?)";

        try {
            conn = ConectaDB.conectar();
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            stmt.setString(1, ped.getCpf());
            stmt.setInt(2, ped.getQuantidade());
            stmt.setDate(3, new java.sql.Date(ped.getData().getTime()));
            stmt.setDouble(4, ped.getValor_total());

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1); 
                }
            }
        } catch (SQLException ex) {
            System.out.println("Erro Pedido: " + ex.getMessage());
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
        return 0; // Falha
    }

    public List consulta() throws ClassNotFoundException, ParseException {
        List lst = new ArrayList<>();
        Connection conn = null;
        try {
            conn = ConectaDB.conectar();
            Statement stmt = conn.createStatement();
            String sql = "select * from pedido order by id_ped asc;";
            ResultSet rs = stmt.executeQuery(sql); //Select

            int n_reg = 0;
            while (rs.next()) {
                pedido ped = new pedido();
                ped.setId_ped(Integer.parseInt(rs.getString("id_ped")));
                ped.setQuantidade(Integer.parseInt(rs.getString("quantidade")));
                ped.setData(new SimpleDateFormat("yyyy-MM-dd").parse(rs.getString("data")));
                ped.setValor_total(Double.valueOf(rs.getString("valor_total")));
                lst.add(ped);
                n_reg++;
            }
            conn.close();
            if (n_reg == 0) {
                return null;
            } else 
                return lst;
            
        } catch (SQLException ex) {
            System.out.println("Erro - SQL: " + ex);
            return null;
        }
    }

    public boolean excluirPedido(int id_ped) throws ClassNotFoundException {
        Connection conn = null;
        PreparedStatement stmtItens = null;
        PreparedStatement stmtPedido = null;

        try {
            conn = ConectaDB.conectar();
            Statement st = conn.createStatement();
            st.execute("SET FOREIGN_KEY_CHECKS=0");
            st.close();

            String sqlItens = "DELETE FROM item_pedido WHERE id_ped = ?";
            stmtItens = conn.prepareStatement(sqlItens);
            stmtItens.setInt(1, id_ped);
            stmtItens.executeUpdate();

            String sqlPedido = "DELETE FROM pedido WHERE id_ped = ?";
            stmtPedido = conn.prepareStatement(sqlPedido);
            stmtPedido.setInt(1, id_ped);
            int linhasAfetadas = stmtPedido.executeUpdate();

            Statement st2 = conn.createStatement();
            st2.execute("SET FOREIGN_KEY_CHECKS=1");
            st2.close();

            System.out.println("Pedido excluido: " + id_ped + " - " + linhasAfetadas);
            return linhasAfetadas > 0;
        } catch (SQLException ex) {
            System.out.println("Erro ao cancelar pedido: " + ex.getMessage());
            return false;
        } finally {
            try {
                if (stmtItens != null) {
                    stmtItens.close();
                }
                if (stmtPedido != null) {
                    stmtPedido.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
            }
        }
    }
}
