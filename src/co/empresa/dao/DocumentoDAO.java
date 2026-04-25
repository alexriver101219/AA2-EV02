package co.empresa.dao;

import co.empresa.model.Documento;
import co.empresa.util.Conexion;

import java.sql.*;
import java.util.*;

public class DocumentoDAO {

    public void insertar(Documento d) {
        String sql = "INSERT INTO documentos(nombre,tipo) VALUES(?,?)";

        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, d.getNombre());
            ps.setString(2, d.getTipo());
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Documento> listar() {
        List<Documento> lista = new ArrayList<>();

        String sql = "SELECT * FROM documentos";

        try (Connection c = Conexion.getConexion();
             Statement stmt = c.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Documento(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("tipo")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }

        return lista;
    }

    public Documento obtener(int id) {
        String sql = "SELECT * FROM documentos WHERE id=?";

        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Documento(
                        id,
                        rs.getString("nombre"),
                        rs.getString("tipo")
                );
            }

        } catch (Exception e) { e.printStackTrace(); }

        return null;
    }

    public void actualizar(Documento d) {
        String sql = "UPDATE documentos SET nombre=?, tipo=? WHERE id=?";

        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, d.getNombre());
            ps.setString(2, d.getTipo());
            ps.setInt(3, d.getId());
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM documentos WHERE id=?";

        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }
}
