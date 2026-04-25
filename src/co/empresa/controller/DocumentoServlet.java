package co.empresa.controller;

import co.empresa.dao.DocumentoDAO;
import co.empresa.model.Documento;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class DocumentoServlet extends HttpServlet {

    private DocumentoDAO dao = new DocumentoDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String accion = req.getParameter("accion");

        if (accion == null) {
            List<Documento> lista = dao.listar();
            req.setAttribute("documentos", lista);
            req.getRequestDispatcher("listar.jsp").forward(req, res);

        } else if ("editar".equals(accion)) {
            int id = Integer.parseInt(req.getParameter("id"));
            req.setAttribute("doc", dao.obtener(id));
            req.getRequestDispatcher("editar.jsp").forward(req, res);

        } else if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.eliminar(id);
            res.sendRedirect("documento");
        } else {
            res.sendRedirect("documento");
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String id = req.getParameter("id");
        String nombre = req.getParameter("nombre");
        String tipo = req.getParameter("tipo");

        if (id == null || id.isEmpty()) {
            dao.insertar(new Documento(nombre, tipo));
        } else {
            dao.actualizar(new Documento(Integer.parseInt(id), nombre, tipo));
        }

        res.sendRedirect("documento");
    }
}
