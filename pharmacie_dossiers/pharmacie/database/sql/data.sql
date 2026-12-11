
USE pharmacie_db;
SET NAMES utf8mb4;

INSERT INTO utilisateur (nom, email, mot_de_passe, role, actif) VALUES
('Dr. Salma Benali', 'admin@pharmacie.ma', 'admin123', 'ADMIN', TRUE),
('Youssef El Mansouri', 'vendeur@pharmacie.ma', 'vendeur123', 'VENDEUR', TRUE),
('Khadija Tazi', 'k.tazi@pharmacie.ma', 'vendeur123', 'VENDEUR', TRUE),
('Omar Berrada', 'o.berrada@pharmacie.ma', 'vendeur123', 'VENDEUR', TRUE);

INSERT INTO utilisateur (nom, email, mot_de_passe, role, actif) VALUES
('Sara Amrani', 's.amrani@pharmacie.ma', 'vendeur123', 'VENDEUR', TRUE),
('Hamza Idrissi', 'h.idrissi@pharmacie.ma', 'vendeur123', 'VENDEUR', TRUE),
('Nadia Chraibi', 'n.chraibi@pharmacie.ma', 'vendeur123', 'VENDEUR', TRUE),
('Mehdi Alaoui', 'm.alaoui@pharmacie.ma', 'vendeur123', 'VENDEUR', TRUE),
('Imane Fassi', 'i.fassi@pharmacie.ma', 'vendeur123', 'VENDEUR', FALSE),
('Karim Bennis', 'k.bennis@pharmacie.ma', 'admin123', 'ADMIN', TRUE);

INSERT INTO fournisseur (nom, telephone, email, adresse) VALUES
('PharmaDistrib Maroc', '0522441101', 'contact@pharmadistrib.ma', 'Zone Industrielle Sidi Bernoussi, Casablanca'),
('Atlas Santé Labo', '0537772202', 'commandes@atlassante.ma', 'Quartier Industriel Takaddoum, Rabat'),
('MedPlus Grossiste', '0524334403', 'ventes@medplus.ma', 'Route de Safi, Marrakech'),
('BioCare Distribution', '0535665504', 'info@biocare.ma', 'Avenue Hassan II, Fès'),
('VitaNord Pharma', '0539996605', 'service@vitanord.ma', 'Zone Franche, Tanger'),
('Souss Médical', '0528887706', 'commercial@soussmedical.ma', 'Quartier Dakhla, Agadir'),
('Oriental Pharmaceutique', '0536558807', 'contact@orientalpharma.ma', 'Boulevard Mohammed V, Oujda'),
('Meknès Santé Plus', '0535449908', 'gestion@meknessante.ma', 'Hamria, Meknès'),
('Rif Pharma Supply', '0539221109', 'support@rifpharma.ma', 'Centre Ville, Tétouan'),
('Gharb Médicaments', '0537112210', 'commandes@gharbmed.ma', 'Zone Industrielle, Kénitra');

INSERT INTO medicament (code_barre, nom, forme, dosage, prix_unitaire, stock_actuel, date_expiration, id_fournisseur) VALUES
('6111001000011', 'Doliprane', 'Comprimé', '1000 mg', 22.50, 120, '2027-11-30', 1),
('6111001000028', 'Augmentin', 'Poudre suspension', '1000 mg / 125 mg', 78.00, 45, '2027-06-15', 2),
('6111001000035', 'Spasfon', 'Comprimé enrobé', '80 mg', 34.00, 80, '2028-01-20', 1),
('6111001000042', 'Amoxicilline Biogaran', 'Gélule', '500 mg', 41.50, 60, '2027-09-10', 4),
('6111001000059', 'Ventoline', 'Suspension pour inhalation', '100 µg/dose', 56.00, 35, '2027-04-05', 3),
('6111001000066', 'Kardegic', 'Poudre orale', '75 mg', 29.00, 95, '2028-03-01', 2),
('6111001000073', 'Smecta', 'Poudre suspension buvable', '3 g', 38.50, 70, '2027-12-20', 5),
('6111001000080', 'Gaviscon', 'Suspension buvable', '250 ml', 49.00, 50, '2027-08-18', 6),
('6111001000097', 'Advil', 'Comprimé pelliculé', '200 mg', 27.50, 85, '2027-10-25', 1),
('6111001000103', 'Zyrtec', 'Comprimé pelliculé', '10 mg', 45.00, 40, '2028-02-14', 7),
('6111001000110', 'Levothyrox', 'Comprimé sécable', '50 µg', 36.00, 55, '2027-07-01', 8),
('6111001000127', 'Sirop Toux Sèche Périmé', 'Sirop', '150 ml', 32.00, 15, '2025-05-01', 9);

INSERT INTO vente (date_vente, montant_total, statut, id_utilisateur) VALUES
('2026-11-10 09:15:00', 79.00, 'VALIDEE', 2),
('2026-11-12 10:30:00', 78.00, 'VALIDEE', 2),
('2026-11-15 11:45:00', 102.00, 'VALIDEE', 3),
('2026-11-18 14:20:00', 83.00, 'VALIDEE', 2),
('2026-11-20 16:05:00', 112.00, 'VALIDEE', 4),
('2026-11-22 10:10:00', 58.00, 'VALIDEE', 3),
('2026-11-25 15:40:00', 77.00, 'VALIDEE', 2),
('2026-11-28 17:00:00', 98.00, 'VALIDEE', 4),
('2026-12-01 09:50:00', 82.50, 'VALIDEE', 3),
('2026-12-05 11:25:00', 90.00, 'VALIDEE', 2);

-- 5. Lignes de vente (10+ lignes cohérentes avec les ventes ci-dessus)
INSERT INTO ligne_vente (id_vente, id_medicament, quantite, prix_unitaire) VALUES
(1, 1, 2, 22.50),
(1, 3, 1, 34.00),
(2, 2, 1, 78.00),
(3, 3, 3, 34.00),
(4, 4, 2, 41.50),
(5, 5, 2, 56.00),
(6, 6, 2, 29.00),
(7, 7, 2, 38.50),
(8, 8, 2, 49.00),
(9, 9, 3, 27.50),
(10, 10, 2, 45.00);