/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;
import Model.DAO.item_pedidoDAO;
import Model.item_pedido;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author thais
 */


public class consultaItemAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) {
        try {
            item_pedidoDAO dao = new item_pedidoDAO();
            List<item_pedido> listaItens = dao.consulta();

            if (listaItens != null) {
                request.setAttribute("listaItens", listaItens);
                return "consulta_item.jsp";
            }

            request.setAttribute("msg", "Nenhum item encontrado.");
            return "consulta_item.jsp";
        } catch (Exception e) {
            request.setAttribute("msg", "Erro ao consultar: " + e.getMessage());
            return "consulta_item.jsp";
        }
    }
}

