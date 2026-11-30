/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import Model.DAO.pagamentoDAO;
import Model.pagamento;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
/**
 *
 * @author thais
 */

@WebServlet(name = "ApiPagamentos", urlPatterns = {"/api/pagamentos"})
public class ApiPagamentos extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try {
            pagamentoDAO dao = new pagamentoDAO();
            List<pagamento> lista = dao.consulta();

            if (lista == null) {
                response.setStatus(404);
                out.print("{\"mensagem\": \"Nenhum pagamento encontrado\"}");
                return;
            }

            response.setStatus(200);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String json = "[";
            for (int i = 0; i < lista.size(); i++) {
                pagamento p = lista.get(i);
                json += "{\"id_pg\":" + p.getId_pg() + ",\"data\":\"" + sdf.format(p.getData_pagamento()) + "\",\"valor_total\":" + p.getValor_total() + "}";
                if (i < lista.size() - 1) {
                    json += ",";
                }
            }
            json += "]";
            out.print(json);
        } catch (Exception e) {
            response.setStatus(500);
            out.print("{\"erro\": \"" + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try {
            String dataStr = request.getParameter("data_pagamento");
            String valorStr = request.getParameter("valor_total");

            if (dataStr == null || valorStr == null) {
                response.setStatus(400);
                out.print("{\"erro\": \"Campos obrigatorios ausentes\"}");
                return;
            }

            pagamento pg = new pagamento();
            pg.setData_pagamento(new SimpleDateFormat("yyyy-MM-dd").parse(dataStr));
            pg.setValor_total(Double.parseDouble(valorStr));

            pagamentoDAO dao = new pagamentoDAO();
            if (dao.pagamento(pg)) {
                response.setStatus(201);
                out.print("{\"mensagem\": \"Pagamento registrado\"}");
                return;
            }

            response.setStatus(400);
            out.print("{\"erro\": \"Erro ao salvar\"}");
        } catch (Exception e) {
            response.setStatus(500);
            out.print("{\"erro\": \"" + e.getMessage() + "\"}");
        }
    }
}   

