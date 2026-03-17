package org.example.jdbc;

import lombok.extern.log4j.Log4j2;
import org.example.model.Release;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Log4j2
public class ReleaseDAO {

    public void save(Release release) {
        String sql = "INSERT INTO lanzamientos (nombre, fecha_lanzamiento, genero, isrc, portada_ruta, duracion_minutos, ingresos) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps =conn.prepareStatement(sql)

        ) {
            log.info("Peparando inserción para: {}", release.getName());

            ps.setString(1, release.getName());
            ps.setObject(2, release.getReleaseDate());
            ps.setString(3, release.getGenre());
            ps.setString(4, release.getIsrc());
            ps.setString(5, release.getCoverArtPath());
            ps.setDouble(6, release.getDuration());
            ps.setBigDecimal(7, release.getEarnings());

            ps.executeUpdate();
            log.info("Lanzamiento guardado correctamente en la base de datos");
        } catch (SQLException e) {
            log.error("Error en la base de datos al guardar '{}': {}", release.getName(), e.getMessage());
        }

    }

    public void update(Release release) {
        String sql = """
                 UPDATE lanzamientos 
                 SET nombre = ?, fecha_lanzamiento = ?, genero = ?, 
                     isrc = ?, portada_ruta = ?, duracion_minutos = ?, ingresos = ?
                 WHERE id = ?
                 """;

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, release.getName());
            ps.setObject(2, release.getReleaseDate());
            ps.setString(3, release.getGenre());
            ps.setString(4, release.getIsrc());
            ps.setString(5, release.getCoverArtPath());
            ps.setDouble(6, release.getDuration());
            ps.setBigDecimal(7, release.getEarnings());
            ps.setInt(8, release.getId());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                log.info("Lanzamiento con ID {} actualizado.", release.getId());
            }
        } catch (SQLException e) {
            log.error("Error al actualizar: {}", e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FORM lanzamientos WHERE id = ?";

        try (
                Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            ps.executeUpdate();
            log.info("Lanzamiento con ID {} eliminado de La Bóveda.", id);

        } catch (SQLException e) {
            log.error("Error al eliminar: {}", e.getMessage());
        }
    }

    public List<Release> findAll() {
        List<Release> releases = new ArrayList<>();

        String sql = "SELECT * FROM lanzamientos";

        try(
                Connection conn = DatabaseConnection.getConnection();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql);
        ) {
            while (rs.next()) {
                Release release = new Release(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getObject("fecha_lanzamiento", LocalDate.class),
                        rs.getString("genero"),
                        rs.getString("isrc"),
                        rs.getString("portada_ruta"),
                        rs.getDouble("duracion_minutos"),
                        rs.getBigDecimal("ingresos")
                );
                releases.add(release);
            }
        } catch (SQLException e) {
            log.error("Error al listar lanzamientos: {}", e.getMessage());
        }

        return releases;
    }
}
