package database;

import model.Kandidat;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KandidatDAO implements CRUDInterface {

    @Override
    public boolean tambah(Kandidat kandidat) {
        String sql = "INSERT INTO kandidat (name, path, writing, coding, interview, score, status) VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kandidat.getName());
            ps.setString(2, kandidat.getPath());
            ps.setDouble(3, kandidat.getWriting());
            ps.setDouble(4, kandidat.getCoding());
            ps.setDouble(5, kandidat.getInterview());
            ps.setDouble(6, kandidat.hitungScore());
            ps.setString(7, kandidat.getStatus());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error tambah kandidat: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Kandidat> getAll() {
        List<Kandidat> list = new ArrayList<>();
        String sql = "SELECT * FROM kandidat";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Kandidat k = new Kandidat(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("path"),
                    rs.getDouble("writing"),
                    rs.getDouble("coding"),
                    rs.getDouble("interview")
                );
                list.add(k);
            }
        } catch (SQLException e) {
            System.err.println("Error getAll kandidat: " + e.getMessage());
        }
        return list;
    }

    @Override
    public boolean update(Kandidat kandidat) {
        String sql = "UPDATE kandidat SET name=?, path=?, writing=?, coding=?, interview=?, score=?, status=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kandidat.getName());
            ps.setString(2, kandidat.getPath());
            ps.setDouble(3, kandidat.getWriting());
            ps.setDouble(4, kandidat.getCoding());
            ps.setDouble(5, kandidat.getInterview());
            ps.setDouble(6, kandidat.hitungScore());
            ps.setString(7, kandidat.getStatus());
            ps.setInt(8, kandidat.getId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error update kandidat: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM kandidat WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error delete kandidat: " + e.getMessage());
            return false;
        }
    }
}
