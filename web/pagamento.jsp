<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Q.Sabor - Pagamento</title>
        <meta charset="UTF-8">
        <link rel="stylesheet" href="style.css">
    </head>
    <body class="centralizado">

        <%
            String valor = request.getParameter("valor");
            String idPed = request.getParameter("idped");
            if (valor == null) {
                valor = "0.00";
            }
            if (idPed == null) {
                idPed = "0";
            }
        %>

        <div class="container-form largo">
            <img src="imagem/logoc.png" alt="" class="logo-flutuante"/>

            <h3>PAGAMENTO</h3>

            <form id="formPagamento" method="post" action="ManterPagamento">
                <input type="hidden" name="id_ped" value="<%= idPed%>">

                <label>Data do Pagamento:</label>
                <input type="date" name="data_pagamento" required>

                <div style="margin: 20px 0;">
                    <label>Forma de Pagamento:</label>
                    <div style="display: flex; justify-content: center; gap: 30px;">
                        <label style="display: inline-flex; align-items: center; gap: 5px;">
                            <input type="radio" name="forma_pagamento" value="credito" checked style="width: auto; height: auto; margin:0;"> Crédito
                        </label>
                        <label style="display: inline-flex; align-items: center; gap: 5px;">
                            <input type="radio" name="forma_pagamento" value="pix" style="width: auto; height: auto; margin:0;"> Pix
                        </label>
                    </div>
                </div>

                <div class="row">
                    <div class="col">
                        <label>Número do Cartão:</label>
                        <input type="text" name="num_cartao" placeholder="0000 0000 0000 0000">
                    </div>
                    <div class="col" style="display: flex; align-items: flex-end;">
                        <img src="imagem/cartão.png" alt="Cartões" style="height: 40px; margin-bottom: 15px;"/>
                    </div>
                </div>

                <div class="row">
                    <div class="col">
                        <label>Vencimento:</label>
                        <input type="text" name="vencimento" placeholder="MM/AA">
                    </div>
                    <div class="col">
                        <label>CVV:</label>
                        <input type="text" name="cvv" placeholder="123">
                    </div>
                </div>

                <label>Chave Pix (Opcional):</label>
                <input type="text" name="chave_pix">

                <div style="background: white; padding: 15px; border-radius: 10px; margin-top: 20px;">
                    <h3>Total: <span style="color: green;">R$ <%= valor%></span></h3>
                    <input type="hidden" name="valor_total" value="<%= valor%>">
                </div>

                <div class="btn-container">
                    <button type="button" onclick="pedidoPago = true; window.location.href='ManterPedido?btnop=cancelar&idped=<%= idPed%>'" class="btn btn-voltar">Voltar</button>
                    <button type="submit" class="btn">Finalizar Pagamento</button>
                </div>

                <div style="margin-top: 15px;">
                    <a href="ManterPedido?btnop=cancelar&idped=<%= idPed%>" 
                        onclick="pedidoPago = true;" 
                        style="display:inline-block; padding:10px 20px; background:#d9534f; color:#fff; text-decoration:none; border-radius:5px;">
                        Desistir do Pedido
                    </a>
                </div>
            </form>
        </div>

        <script>
                    let pedidoPago = false;

                    document.getElementById("formPagamento").addEventListener("submit", function () {
                        pedidoPago = true;
                    });

                    window.addEventListener("beforeunload", function () {
                        if (!pedidoPago) {
                            const idPedidoAtual = "<%= idPed%>";
                            if (idPedidoAtual && idPedidoAtual !== "0") {
                                navigator.sendBeacon("ManterPedido?btnop=cancelar&idped=" + idPedidoAtual);
                            }
                        }
                    });
        </script>

    </body>
</html>