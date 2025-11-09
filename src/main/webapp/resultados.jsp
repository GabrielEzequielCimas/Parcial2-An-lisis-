<%@page import="dominio.Inversion"%>
<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%
    // Taigo las variables
    dominio.Inversion[] inversiones = (dominio.Inversion[]) request.getAttribute("inversiones");
    dominio.Inversion mejor = (dominio.Inversion) request.getAttribute("mejor");
    double capital = (double) request.getAttribute("capital");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Resultados</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<h1>Resultados:</h1>



<h2>Opción recomendada</h2>
<p>

    La mejor opción es invertir en <strong><%= mejor.getBanco().getNombre() %></strong> con modalidad
    <strong><%= mejor.getModalidad().getNombre() %></strong>.<br>
    Capital inicial: <strong>$<%= String.format("%.2f", capital) %></strong><br>
    Capital final: <strong>$<%= String.format("%.2f", mejor.getCapitalFinal()) %></strong><br>
    Rendimiento: <strong>$<%= String.format("%.2f", (mejor.getCapitalFinal() - capital)) %></strong>.
</p>

<table border="1">
    <tr>
        <th>Banco</th>
        <th>Tasa promedio</th>
        <th>Modalidad</th>
        <th>Capital final</th>
        <th>Rendimiento</th>
    </tr>
    <%

        for (dominio.Inversion inv : inversiones) {
    %>
    <tr>
        <td><%= inv.getBanco().getNombre() %></td>
        <td><%= String.format("%.2f", inv.getBanco().getTasaPromedio()) %></td>
        <td><%= inv.getModalidad().getNombre() %></td>
        <td>$<%= String.format("%.2f", inv.getCapitalFinal()) %></td>
        <td>$<%= String.format("%.2f", inv.getRendimiento()) %></td>
    </tr>
    <%
        }
    %>
</table>

<br>
<a href="Inicio.jsp">Volver al inicio</a>

</body>
</html>