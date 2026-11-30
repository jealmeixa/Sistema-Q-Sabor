/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;
import Model.DAO.pedidoDAO;
import Model.pedido;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
/**
 *
 * @author thais
 */

public class consultaPedidoAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) {
        try {
            pedidoDAO dao = new pedidoDAO();
            List<pedido> listaPedidos = dao.consulta();

            if (listaPedidos != null) {
                request.setAttribute("listaPedidos", listaPedidos);
                return "item_pedido.html";
            }

            request.setAttribute("msg", "Nenhum pedido encontrado.");
            return "item_pedido.html";
        } catch (Exception e) {
            request.setAttribute("msg", "Erro ao consultar pedidos: " + e.getMessage());
            return "item_pedido.html";
        }
    }
}    

