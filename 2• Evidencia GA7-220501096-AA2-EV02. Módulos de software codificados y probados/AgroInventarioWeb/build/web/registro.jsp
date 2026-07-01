<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registro - AgroInventario</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

<div class="container">

    <div class="form-card">

        <h2>Crear Cuenta</h2>

        <form action="RegistroServlet" method="post">

            <input type="text"
                   name="nombre"
                   placeholder="Nombre completo"
                   required>

            <input type="email"
                   name="correo"
                   placeholder="Correo electrónico"
                   required>

            <input type="password"
                   name="contrasena"
                   placeholder="Contraseña"
                   required>

            <button type="submit">
                Registrarse
            </button>

        </form>

        <br>

        <a href="index.jsp">Volver al inicio de sesión</a>

    </div>

</div>

</body>
</html>
