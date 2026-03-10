package classK2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class K2push {private Connection connection; // Supposée déjà établie
    public List<StatVenteMarque> getVentesParMarque() throws SQLException {
        String sql = "SELECT mv.marque, SUM(v.quantite) AS nbrePiece " +
                "FROM Modele_voiture mv JOIN Piece_auto pa ON mv.id = pa.id_modele_voiture " +
                "JOIN Vente v ON pa.id = v.id_piece_auto GROUP BY mv.marque";
        List<StatVenteMarque> liste = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                liste.add(new StatVenteMarque(rs.getString("marque"), rs.getInt("nbrePiece")));
            }
        }
        return liste;
    }
    public StatVenteModeleUnique getStatsModelesGlobales() throws SQLException {
        String sql = "SELECT SUM(CASE WHEN mv.modele = 'GETZ' THEN v.quantite ELSE 0 END) AS nbre_getz, " +
                "SUM(CASE WHEN mv.modele = 'PRIDE' THEN v.quantite ELSE 0 END) AS nbre_pride, " +
                "SUM(CASE WHEN mv.modele = 'LACETTI' THEN v.quantite ELSE 0 END) AS nbre_lacetti " +
                "FROM Modele_voiture mv JOIN Piece_auto pa ON mv.id = pa.id_modele_voiture " +
                "JOIN Vente v ON pa.id = v.id_piece_auto";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return new StatVenteModeleUnique(
                        rs.getInt("nbre_getz"), rs.getInt("nbre_pride"), rs.getInt("nbre_lacetti")
                );
            }
        }
        return null;
    }
    public double getTotalPrixKia() throws SQLException {
        String sql = "SELECT SUM(v.quantite * pa.prix) AS prix_total_kia " +
                "FROM Vente v JOIN Piece_auto pa ON v.id_piece_auto = pa.id " +
                "JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id WHERE mv.marque = 'KIA'";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getDouble("prix_total_kia");
            }
        }
        return 0.0;
    }
}

