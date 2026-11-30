package controller;

import br.com.commandfactory.controller.ICommand;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ManterCliente", urlPatterns = {"/ManterCliente", "/Mantercliente"})
public class ManterCliente extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            try {
                String paramAction = request.getParameter("btnop");

                if (paramAction == null || paramAction.isEmpty()) {
                    paramAction = "logar";
                    if (request.getParameter("nome") != null) {
                        paramAction = "cadastrar";
                    }
                }

                String nomeDaClasse = "br.com.commandfactory.controller." + paramAction + "clienteAction";
                Class classAction = Class.forName(nomeDaClasse);
                ICommand commandAction = (ICommand) classAction.newInstance();

                String pageAction = commandAction.executar(request, response);
                response.sendRedirect(pageAction);
            } catch (Exception e) {
                e.printStackTrace();
                out.println("<script>alert('Erro no cadastro/login: " + e.getMessage() + "'); window.history.back();</script>");
            }
        }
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