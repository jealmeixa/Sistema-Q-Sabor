package br.com.commandfactory.controller;

import Model.DAO.item_pedidoDAO;
import Model.DAO.pedidoDAO;
import Model.cliente;
import Model.croissant;
import Model.frangocomcatupiri;
import Model.item_pedido;
import Model.paodequeijo;
import Model.pedido;
import Model.presuntoequeijo;
import Model.quatroqueijos;
import Model.requeijao;
import Model.DAO.adicionalDAO;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class registrarPedidoAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) {
        try {
            HttpSession session = request.getSession();
            cliente usuario = (cliente) session.getAttribute("usuario");

            if (usuario == null) {
                return "acesso2.html";
            }

            int idItem = Integer.parseInt(request.getParameter("id_item"));
            int quantidade = 1;
            if (request.getParameter("quantidade") != null) {
                quantidade = Integer.parseInt(request.getParameter("quantidade"));
            }

            double precoBase = Double.parseDouble(request.getParameter("valor_prod")); // ou vindo do banco

            item_pedido item = new paodequeijo(precoBase);
            if (idItem == 1) {
                item = new croissant(precoBase);
            }

            String[] adicionais = request.getParameterValues("adicional");
            adicionalDAO adDao = new adicionalDAO();
            if (adicionais != null) {
                for (int i = 0; i < adicionais.length; i++) {
                    double precoAd = adDao.buscarPreco(adicionais[i]);
                    if (adicionais[i].equals("quatroqueijos")) {
                        item = new quatroqueijos(item, precoAd);
                    }
                    if (adicionais[i].equals("presuntoequeijo")) {
                        item = new presuntoequeijo(item, precoAd);
                    }
                    if (adicionais[i].equals("requeijao")) {
                        item = new requeijao(item, precoAd);
                    }
                    if (adicionais[i].equals("frangocomcatupiry")) {
                        item = new frangocomcatupiri(item, precoAd);
                    }
                }
            }
            //calculo:
            double valorTotal = item.custo() * quantidade;

            pedido ped = new pedido();
            ped.setCpf(usuario.getCpf());
            ped.setData(new Date());
            ped.setQuantidade(quantidade);
            ped.setValor_total(valorTotal);

            item.setId_item(idItem);
            item.setTipo(item.getDescricao());
            item.setQuantidade(quantidade);
            item.setValor_total(valorTotal);
            ped.adicionarItem(item);

            pedidoDAO dao = new pedidoDAO();
            int idPedidoGerado = dao.registrarPedido(ped);

            if (idPedidoGerado > 0) {
                ped.setId_ped(idPedidoGerado);
                item_pedidoDAO itemDao = new item_pedidoDAO();
                for (item_pedido it : ped.getItens()) {
                    it.setPed(ped);
                    itemDao.inserirItem(it);
                }
                //Aqui ele manda o resultado do valor:
                return "pagamento.jsp?valor=" + valorTotal + "&idped=" + idPedidoGerado;
            }

            return "item_pedido.html";
        } catch (Exception e) {
            return "item_pedido.html";
        }
    }
}