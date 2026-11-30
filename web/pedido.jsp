<%-- 
    Document   : pedido
    Created on : 27 de nov. de 2025, 17:40:25
    Author     : SAMSUNG
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Pedido</title>
    </head>
    <body>
        <%
            if (request.getAttribute("javax.servlet.forward.request_uri") == null) {
                request.getRequestDispatcher("ManterPedido?acao=consultarPedido").forward(request, response);
                return;
            }
        %>

        <h1>Pedido</h1>
        <h2>Verifique os dados do seu pedido:</h2>

        <p><b>CPF:</b> ${cpf}</p>
        <p><b>Quantidade:</b> ${quantidade}</p>
        <p><b>Data:</b> ${data}</p>
        <p><b>Valor Total:</b> R$ ${valorTotal}</p>
    </body>
</html>