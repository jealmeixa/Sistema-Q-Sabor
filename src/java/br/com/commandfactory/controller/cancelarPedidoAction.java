/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;
import Model.DAO.pedidoDAO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
/**
 *
 * @author thais
 */

public class cancelarPedidoAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) {
        try {
            String id_PedStr = request.getParameter("idped");

            if (id_PedStr != null && !id_PedStr.isEmpty()) {
                int idPed = Integer.parseInt(id_PedStr);
                pedidoDAO dao = new pedidoDAO();
                dao.excluirPedido(idPed);
            }
        } catch (Exception e) {
            System.out.println("Erro ao cancelar pedido: " + e.getMessage());
        }
        return "item_pedido.html";
    }
}
