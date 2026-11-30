/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.DAO;

import java.sql.*;
import Model.pagamento;
import Model.pedido;
import Config.ConectaDB;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SAMSUNG
 */
public class pagamentoDAO {

    public boolean pagamento(pagamento pg) throws ClassNotFoundException {
        Connection conn = null;
        PreparedStatement stmt = null;

        String sql = "INSERT INTO pagamento (data_pagamento, valor_total, id_ped) VALUES (?, ?, ?)";

        try {
            conn = ConectaDB.conectar();
            stmt = conn.prepareStatement(sql);

            stmt.setDate(1, new java.sql.Date(pg.getData_pagamento().getTime()));
            stmt.setDouble(2, pg.getValor_total());

            if (pg.getPed() != null && pg.getPed().getId_ped() > 0) {
                stmt.setInt(3, pg.getPed().getId_ped());
            } else {
                stmt.setNull(3, java.sql.Types.INTEGER);
            }

            stmt.executeUpdate();
            return true;

        } catch (SQLException ex) {
            System.out.println("Erro - SQL: " + ex);
            return false;
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                System.out.println("Erro ao fechar conexão: " + e);
            }
        }
    }

    public List consulta() throws ClassNotFoundException, ParseException {
        List lst = new ArrayList<>();
        Connection conn = null;
        try {
            conn = ConectaDB.conectar();
            Statement stmt = conn.createStatement();
            String sql = "select * from pagamento order by id_pg asc;";
            ResultSet rs = stmt.executeQuery(sql);

            int n_reg = 0;
            while (rs.next()) {
                pagamento pg = new pagamento();
                pg.setId_pg(Integer.parseInt(rs.getString("id_pg")));
                pg.setData_pagamento(new SimpleDateFormat("yyyy-MM-dd").parse(rs.getString("data_pagamento")));
                pg.setValor_total(Double.valueOf(rs.getString("valor_total")));

                if (rs.getString("id_ped") != null) {
                    pedido ped = new pedido();
                    ped.setId_ped(Integer.parseInt(rs.getString("id_ped")));
                    pg.setPed(ped);
                }

                lst.add(pg);
                n_reg++;
            }
            conn.close();
            if (n_reg == 0) {
                return null;
            }
            return lst;

        } catch (SQLException ex) {
            System.out.println("Erro - SQL: " + ex);
            return null;
        }
    }
}