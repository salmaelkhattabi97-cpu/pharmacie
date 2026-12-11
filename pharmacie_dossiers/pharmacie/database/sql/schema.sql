
CREATE DATABASE IF NOT EXISTS pharmacie_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE pharmacie_db;

CREATE TABLE utilisateur (
    id_utilisateur INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    mot_de_passe VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'VENDEUR') NOT NULL DEFAULT 'VENDEUR',
    actif BOOLEAN NOT NULL DEFAULT TRUE,
    date_creation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;


CREATE TABLE fournisseur (
    id_fournisseur INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(120) NOT NULL UNIQUE,
    telephone VARCHAR(30) NOT NULL,
    email VARCHAR(150) NOT NULL,
    adresse VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

-- Table des médicaments
CREATE TABLE medicament (
    id_medicament INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    code_barre VARCHAR(50) NOT NULL UNIQUE,
    nom VARCHAR(150) NOT NULL,
    forme VARCHAR(60) NOT NULL,
    dosage VARCHAR(60) NOT NULL,
    prix_unitaire DECIMAL(10, 2) NOT NULL,
    stock_actuel INT NOT NULL DEFAULT 0,
    date_expiration DATE NOT NULL,
    id_fournisseur INT UNSIGNED NOT NULL,
    CONSTRAINT fk_medicament_fournisseur
        FOREIGN KEY (id_fournisseur) REFERENCES fournisseur(id_fournisseur)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_medicament_prix CHECK (prix_unitaire > 0),
    CONSTRAINT chk_medicament_stock CHECK (stock_actuel >= 0)
) ENGINE=InnoDB;

CREATE TABLE vente (
    id_vente INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    date_vente DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    montant_total DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    statut ENUM('VALIDEE', 'ANNULEE') NOT NULL DEFAULT 'VALIDEE',
    id_utilisateur INT UNSIGNED NOT NULL,
    CONSTRAINT fk_vente_utilisateur
        FOREIGN KEY (id_utilisateur) REFERENCES utilisateur(id_utilisateur)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_vente_montant CHECK (montant_total >= 0)
) ENGINE=InnoDB;

CREATE TABLE ligne_vente (
    id_vente INT UNSIGNED NOT NULL,
    id_medicament INT UNSIGNED NOT NULL,
    quantite INT NOT NULL,
    prix_unitaire DECIMAL(10, 2) NOT NULL,
    PRIMARY KEY (id_vente, id_medicament),
    CONSTRAINT fk_ligne_vente
        FOREIGN KEY (id_vente) REFERENCES vente(id_vente)
        ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_ligne_medicament
        FOREIGN KEY (id_medicament) REFERENCES medicament(id_medicament)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_ligne_quantite CHECK (quantite > 0),
    CONSTRAINT chk_ligne_prix CHECK (prix_unitaire > 0)
) ENGINE=InnoDB;

CREATE INDEX idx_medicament_nom ON medicament(nom);
CREATE INDEX idx_medicament_expiration ON medicament(date_expiration);
CREATE INDEX idx_vente_date ON vente(date_vente);