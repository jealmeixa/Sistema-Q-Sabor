<%-- 
    Document   : acesso
    Created on : 27 de nov. de 2025, 00:39:32
    Author     : SAMSUNG
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    if (request.getAttribute("javax.servlet.forward.request_uri") == null) {
        request.getRequestDispatcher("ManterCliente").forward(request, response);
    }
%>