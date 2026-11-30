package Model.DAO;

import Config.ConectaDB;
import java.sql.*;

public class adicionalDAO {

    public double buscarPreco(String nome) throws ClassNotFoundException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        String sql = "SELECT preco FROM adicional WHERE nome = ?";

        try {
            conn = ConectaDB.conectar();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, nome);
            rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("preco");
            }
        } catch (SQLException ex) {
            System.out.println("Erro Adicional: " + ex.getMessage());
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
        return 0.0;
    }
}