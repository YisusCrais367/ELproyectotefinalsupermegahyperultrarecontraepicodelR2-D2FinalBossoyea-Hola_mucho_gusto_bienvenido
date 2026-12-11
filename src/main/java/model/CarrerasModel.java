package model;

import com.mycompany.controldeasistencia.Carrera;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CarrerasModel {

    // cambia aqui el nombre de tu bd, usuario y contraseña
    String url = "jdbc:mysql://localhost:3306/controldeasistencia";
    String user = "root";
    String pass = "";

    public List<Carrera> listar() {
        List<Carrera> lista = new ArrayList<>();
        String sql = "SELECT * FROM carreras";
        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Carrera c = new Carrera(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("campus"),
                    rs.getString("telefono")
                );
                lista.add(c);
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    public boolean insertar(Carrera c) {
        String sql = "INSERT INTO carreras (nombre, campus, telefono) VALUES (?, ?, ?)";
        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getCampus());
            ps.setString(3, c.getTelefono());
            ps.executeUpdate();
            con.close();
            return true;
        } catch (Exception e) {
            System.out.println("Error al guardar: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Carrera c) {
        String sql = "UPDATE carreras SET nombre = ?, campus = ?, telefono = ? WHERE id = ?";
        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getCampus());
            ps.setString(3, c.getTelefono());
            ps.setInt(4, c.getId());
            ps.executeUpdate();
            con.close();
            return true;
        } catch (Exception e) {
            System.out.println("Error al editar: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM carreras WHERE id = ?";
        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            con.close();
            return true;
        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }
}