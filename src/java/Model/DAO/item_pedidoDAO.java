package Model.DAO;

import java.sql.*;
import Model.item_pedido;
import Config.ConectaDB;
import Model.pedido;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author SAMSUNG
 */
public class item_pedidoDAO {

    public boolean inserirItem(item_pedido item) throws ClassNotFoundException {
        Connection conn = null;
        PreparedStatement stmt = null;

        String sql = "INSERT INTO item_pedido (Id_item, Id_ped, Tipo, Quantidade, valor_total) VALUES (?, ?, ?, ?, ?)";

        try {
            conn = ConectaDB.conectar();
            stmt = conn.prepareStatement(sql);

            stmt.setInt(1, item.getId_item());
            stmt.setInt(2, item.getPed().getId_ped());
            stmt.setString(3, item.getTipo());
            stmt.setInt(4, item.getQuantidade());
            stmt.setDouble(5, item.getValor_total());

            stmt.executeUpdate();
            return true;
        } catch (SQLException ex) {
            System.out.println("Erro Item: " + ex.getMessage());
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

    public List consulta() throws ClassNotFoundException, ParseException {
        List lst = new ArrayList<>();
        Connection conn = null;
        try {
            conn = ConectaDB.conectar();
            Statement stmt = conn.createStatement();
            String sql = "select * from item_pedido order by id_item asc;";
            ResultSet rs = stmt.executeQuery(sql);

            int n_reg = 0;
            while (rs.next()) {
                item_pedido pe = new item_pedido();
                pe.setId_item(Integer.parseInt(rs.getString("id_item")));
                pe.setTipo(rs.getString("tipo"));
                pe.setQuantidade(Integer.parseInt(rs.getString("quantidade")));
                pe.setValor_total(Double.parseDouble(rs.getString("valor_total")));

                pedido ped = new pedido();
                ped.setId_ped(Integer.parseInt(rs.getString("id_ped")));
                pe.setPed(ped);

                lst.add(pe);
                n_reg++;
            }
            conn.close();
            if (n_reg == 0) {
                return null;
            } else {
                return lst;
            }
        } catch (SQLException ex) {
            System.out.println("Erro - SQL: " + ex);
            return null;
        }
    }
}