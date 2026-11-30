/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;


import Model.DAO.clienteDAO;
import Model.cliente;
import Model.clientebuilder;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class cadastrarclienteAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) {
        try {
            cliente cli = new clientebuilder()
                    .comNome(request.getParameter("nome"))
                    .comEmail(request.getParameter("email"))
                    .comCpf(request.getParameter("cpf"))
                    .comRgm(request.getParameter("rgm"))
                    .comSenha(request.getParameter("senha"))
                    .constroi();

            clienteDAO cliDAO = new clienteDAO();

            if (cliDAO.cadastrar(cli)) {
                request.setAttribute("msg", "Cadastro realizado com sucesso!");
                return "acesso2.html";
            } else {
                request.setAttribute("msg", "Erro ao cadastrar. Verifique os dados.");
                return "cliente.jsp";
            }
        } catch (Exception e) {
            request.setAttribute("msg", "Erro: " + e.getMessage());
            return "cliente.jsp";
        }
    }
}
