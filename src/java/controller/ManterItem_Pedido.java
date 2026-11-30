/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import br.com.commandfactory.controller.ICommand;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author thais
 */
@WebServlet(name = "ManterItem_Pedido", urlPatterns = {"/ManterItem_Pedido", "/Manteritem_pedido"})
public class ManterItem_Pedido extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            try {
                String paramAction = obterAcao(request);

                String nomeDaClasse = "br.com.commandfactory.controller." + paramAction + "ItemAction";
                Class classAction = Class.forName(nomeDaClasse);
                ICommand commandAction = (ICommand) classAction.newInstance();

                String pageAction = commandAction.executar(request, response);
                response.sendRedirect(pageAction);
            } catch (Exception e) {
                e.printStackTrace();
                out.println("<script>alert('Erro no item: " + e.getMessage() + "'); window.history.back();</script>");
            }
        }
    }

    private String obterAcao(HttpServletRequest request) {
        String paramAction = request.getParameter("btnop");
        if (paramAction != null && !paramAction.isEmpty()) {
            return paramAction;
        }
        return "inserir";
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}