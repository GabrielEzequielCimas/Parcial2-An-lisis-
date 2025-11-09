<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Simulador de Inversión</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<h1>Simulador de Inversión</h1>
<p>Ingresá el capital inicial y las tasas anuales para cada banco.</p>

<form action="simuladorServlet" method="post">

    <label for="capital">Capital a invertir:</label>
    <input type="number" name="capital" id="capital" step="0.01" required>
    <br><br>

    <table border="1">
        <tr>
            <th>Banco</th>
            <th>2022</th>
            <th>2023</th>
            <th>2024</th>
        </tr>
        <tr>
            <td>Banco Provincia</td>
            <td><input type="number" step="0.01" name="prov_a1" required></td>
            <td><input type="number" step="0.01" name="prov_a2" required></td>
            <td><input type="number" step="0.01" name="prov_a3" required></td>
        </tr>
        <tr>
            <td>Banco Nación</td>
            <td><input type="number" step="0.01" name="nac_a1" required></td>
            <td><input type="number" step="0.01" name="nac_a2" required></td>
            <td><input type="number" step="0.01" name="nac_a3" required></td>
        </tr>
        <tr>
            <td>Banco Hipotecario</td>
            <td><input type="number" step="0.01" name="hip_a1" required></td>
            <td><input type="number" step="0.01" name="hip_a2" required></td>
            <td><input type="number" step="0.01" name="hip_a3" required></td>
        </tr>
    </table>

    <br>
    <button type="submit">Calcular</button>
</form>

</body>
</html>
