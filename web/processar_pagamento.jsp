<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Processando Pagamento...</title>
    </head>
    <body>
        <%
            if (request.getAttribute("javax.servlet.forward.request_uri") == null) {
                request.getRequestDispatcher("ManterPagamento").forward(request, response);
            }
        %>
    </body>
</html>