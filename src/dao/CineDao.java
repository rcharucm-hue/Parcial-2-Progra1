/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.CreateConnection;
import model.CineModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CineDao {
    private final CreateConnection connFactory = new CreateConnection();

    public List<CineModel> obtenerTodos() {
        List<CineModel> lista = new ArrayList<>();
        String sql = "SELECT * From pelicula";

        try (Connection conn = connFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()){
                CineModel cm = new CineModel(
                        rs.getInt("id"), 
                        rs.getString("titulo"), 
                        rs.getString("director"), 
                        rs.getInt("lanzamiento"), 
                        rs.getInt("duracion"), 
                        rs.getString("genero"), 
                        rs.getString("idioma"), 
                        rs.getString("descripcion"), 
                        rs.getDouble("recaudacion"), 
                        rs.getString("estudiante"), 
                        rs.getInt("stock"));
                lista.add(cm);
            }
            ps.close();
            conn.close();
        }catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public boolean guardar(CineModel cm) {
        String sql = "INSERT INTO pelicula (int id, String titulo, String director, int lanzamiento, int duracion, String genero, String idioma, String descripcion, double recaudacion, String estudiante, int stock) VALUES (?,?,?,?,?,?,?,?,?,?,?)";

        try (
            Connection conn = connFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cm.getId());
            ps.setString(2, cm.getTitulo());
            ps.setString(3, cm.getDirector());
            ps.setInt(4, cm.getLanzamiento());
            ps.setInt(5, cm.getDuracion());
            ps.setString(6, cm.getGenero());
            ps.setString(7, cm.getIdioma());
            ps.setString(8, cm.getDescripcion());
            ps.setDouble(9, cm.getRecaudacion());
            ps.setString(10, cm.getEstudiante());
            ps.setInt(11, cm.getStock());
         

            ps.executeQuery();
           
           ps.close();
           conn.close();
           
            return true;
           
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

     
}

