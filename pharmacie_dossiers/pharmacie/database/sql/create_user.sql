CREATE USER IF NOT EXISTS 'pharmacie_user'@'localhost' IDENTIFIED BY 'CHANGE_MOI';
GRANT SELECT, INSERT, UPDATE, DELETE ON pharmacie_db.* TO 'pharmacie_user'@'localhost';
FLUSH PRIVILEGES;