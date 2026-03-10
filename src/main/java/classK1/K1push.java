package classK1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class K1push {
    private Connection connection;


    public List<StatCoutMarqueMecanicien> getCoutParMarqueEtMecanicien() throws SQLException {
        String sql = "SELECT m.marque, m.nom AS nom_mecanicien, COALESCE(SUM(r.cout), 0) AS cout_reparation " +
                "FROM Mecanicien m " +
                "LEFT JOIN Reparation r ON m.id = r.id_mecanicien " +
                "GROUP BY m.marque, m.nom";

        List<StatCoutMarqueMecanicien> results = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                results.add(new StatCoutMarqueMecanicien(
                        rs.getString("marque"),
                        rs.getString("nom_mecanicien"),
                        rs.getDouble("cout_reparation")
                ));
            }
        }
        return results;
    }
    public TopFaibleMecanicien getMecanicienLeMoinsRentable() throws SQLException {
        String sql = "SELECT m.nom AS mecanicien, SUM(r.cout) AS cout_reparation_rapporte " +
                "FROM Mecanicien m " +
                "JOIN Reparation r ON m.id = r.id_mecanicien " +
                "GROUP BY m.id, m.nom " +
                "ORDER BY cout_reparation_rapporte ASC " +
                "LIMIT 1";

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {
            if (rs.next()) {
                return new TopFaibleMecanicien(
                        rs.getString("mecanicien"),
                        rs.getDouble("cout_reparation_rapporte")
                );
            }
        }
        return null;
    }
}
