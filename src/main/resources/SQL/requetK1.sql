SELECT mv.marque, mv.modele, COUNT(r.id) AS nbre_reparation
FROM Modele_voiture mv
         LEFT JOIN Reparation r ON mv.id = r.id_modele_voiture
GROUP BY mv.marque, mv.modele;
***
SELECT
    ROUND(100.0 * SUM(CASE WHEN mv.modele = 'RANGER' THEN 1 ELSE 0 END) / COUNT(r.id), 2) AS nbre_reparation_ranger,
    ROUND(100.0 * SUM(CASE WHEN mv.modele = 'EVEREST' THEN 1 ELSE 0 END) / COUNT(r.id), 2) AS nbre_reparation_everest,
    ROUND(100.0 * SUM(CASE WHEN mv.modele = 'YUKON' THEN 1 ELSE 0 END) / COUNT(r.id), 2) AS nbre_reparation_yukon,
    ROUND(100.0 * SUM(CASE WHEN mv.modele = 'RAM' THEN 1 ELSE 0 END) / COUNT(r.id), 2) AS nbre_reparation_ram
FROM Reparation r
         JOIN Modele_voiture mv ON r.id_modele_voiture = mv.id;
***
SELECT m.marque, m.nom AS nom_mecanicien, COALESCE(SUM(r.cout), 0) AS cout_reparation
FROM Mecanicien m
         LEFT JOIN Reparation r ON m.id = r.id_mecanicien
GROUP BY m.marque, m.nom;
***
SELECT m.nom AS mecanicien, SUM(r.cout) AS cout_reparation_rapporte
FROM Mecanicien m
         JOIN Reparation r ON m.id = r.id_mecanicien
GROUP BY m.id, m.nom
ORDER BY cout_reparation_rapporte ASC
    LIMIT 1;