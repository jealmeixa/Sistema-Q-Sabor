/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;
import Model.DAO.pagamentoDAO;
import Model.pagamento;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
/**
 *
 * @author thais
 */


public class consultaPagamentoAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) {
        try {
            pagamentoDAO dao = new pagamentoDAO();
            List<pagamento> listaPagamentos = dao.consulta();

            if (listaPagamentos != null) {
                request.setAttribute("listaPagamentos", listaPagamentos);
                return "pedido_confirmado.jsp";
            }

            request.setAttribute("msg", "Nenhum pagamento encontrado.");
            return "pedido_confirmado.jsp";
        } catch (Exception e) {
            request.setAttribute("msg", "Erro ao consultar pagamentos: " + e.getMessage());
            return "pedido_confirmado.jsp";
        }
    }
}   

