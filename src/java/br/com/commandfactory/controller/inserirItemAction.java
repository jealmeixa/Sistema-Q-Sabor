/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;

import Model.DAO.item_pedidoDAO;
import Model.item_pedido;
import Model.pedido;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
/**
 *
 * @author thais
 */



public class inserirItemAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) {
        try {
            item_pedido item = new item_pedido();
            item.setId_item(Integer.parseInt(request.getParameter("id_item")));
            item.setTipo(request.getParameter("nome_prod"));
            item.setQuantidade(Integer.parseInt(request.getParameter("quantidade")));
            item.setValor_total(Double.parseDouble(request.getParameter("valor_prod")));

            int idPedido = Integer.parseInt(request.getParameter("id_ped"));
            pedido ped = new pedido();
            ped.setId_ped(idPedido);
            item.setPed(ped);

            item_pedidoDAO dao = new item_pedidoDAO();
            boolean inserido = dao.inserirItem(item);

            request.setAttribute("msg", "Erro ao inserir item.");
            return "item_pedido.html";
        } catch (Exception e) {
            request.setAttribute("msg", "Erro: " + e.getMessage());
            return "item_pedido.html";
        }
    }
}   

