/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;

import Model.DAO.pagamentoDAO;
import Model.pagamento;
import Model.pedido;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author thais
 */
public class pagamentoPagamentoAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) {
        try {
            String dataStr = request.getParameter("data_pagamento");
            String valorStr = request.getParameter("valor_total");
            String idPedStr = request.getParameter("id_ped");

            if (valorStr == null || valorStr.isEmpty()) {
                valorStr = "0.0";
            }

            Date dataPagamento = new Date();
            if (dataStr != null && !dataStr.isEmpty()) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                dataPagamento = sdf.parse(dataStr);
            }

            pagamento pg = new pagamento();
            pg.setData_pagamento(dataPagamento);
            pg.setValor_total(Double.parseDouble(valorStr));

            if (idPedStr != null && !idPedStr.isEmpty()) {
                pedido ped = new pedido();
                ped.setId_ped(Integer.parseInt(idPedStr));
                pg.setPed(ped);
            }

            pagamentoDAO dao = new pagamentoDAO();
            if (dao.pagamento(pg)) {
                return "pedido_confirmado.jsp";
            }

            return "pagamento.jsp";
        } catch (Exception e) {
            return "pagamento.jsp";
        }
    }
}