SELECT mv.marque, SUM(v.quantite) AS nbrePiece
FROM Modele_voiture mv
         JOIN Piece_auto pa ON mv.id = pa.id_modele_voiture
         JOIN Vente v ON pa.id = v.id_piece_auto
GROUP BY mv.marque;
***
SELECT
    SUM(CASE WHEN mv.modele = 'GETZ' THEN v.quantite ELSE 0 END) AS nbre_getz,
    SUM(CASE WHEN mv.modele = 'PRIDE' THEN v.quantite ELSE 0 END) AS nbre_pride,
    SUM(CASE WHEN mv.modele = 'LACETTI' THEN v.quantite ELSE 0 END) AS nbre_lacetti
FROM Modele_voiture mv
         JOIN Piece_auto pa ON mv.id = pa.id_modele_voiture
         JOIN Vente v ON pa.id = v.id_piece_auto;
***
SELECT SUM(v.quantite * pa.prix) AS prix_total_kia
FROM Vente v
         JOIN Piece_auto pa ON v.id_piece_auto = pa.id
         JOIN Modele_voiture mv ON pa.id_modele_voiture = mv.id
WHERE mv.marque = 'KIA';
