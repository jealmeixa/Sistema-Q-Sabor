/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;
import Model.DAO.clienteDAO;
import Model.cliente;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
/**
 *
 * @author thais
 */

public class logarclienteAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) {
        try {
            String rgm = request.getParameter("rgm");
            String senha = request.getParameter("senha");

            clienteDAO dao = new clienteDAO();
            cliente usuarioLogado = dao.logar(rgm, senha);

            if (usuarioLogado != null) {
                HttpSession session = request.getSession();
                session.setAttribute("usuario", usuarioLogado);
                return "lanchonetes.html";
            }

            request.setAttribute("msg", "RGM ou Senha inválidos!");
            return "acesso2.html";
        } catch (Exception e) {
            request.setAttribute("msg", "Erro ao logar: " + e.getMessage());
            return "acesso2.html";
        }
    }
}  

