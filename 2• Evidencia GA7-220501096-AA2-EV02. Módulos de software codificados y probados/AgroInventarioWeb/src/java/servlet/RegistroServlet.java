package servlet;

import dao.UsuarioDAO;
import modelo.Usuario;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegistroServlet")
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        // Corregido: contraseña -> contrasena
        String contrasena = request.getParameter("contrasena");

        Usuario usuario = new Usuario();

        usuario.setNombre(nombre);
        usuario.setCorreo(correo);
        // Corregido: setContraseña -> setContrasena
        usuario.setContrasena(contrasena);

        UsuarioDAO dao = new UsuarioDAO();

        boolean registrado = dao.registrarUsuario(usuario);

        if (registrado) {
            response.sendRedirect("index.jsp");
        } else {
            response.getWriter().println("Error al registrar el usuario");
        }
    }
}