# Pharmacie

- frontend/ : JSP, CSS, JS
- backend/  : servlets, services, model, config
- database/ : sql/ (scripts) et dao/ (accès JDBC)

Liaison : pom.xml relie les dossiers, config/AppContext.java relie les couches.

1. Exécuter database/sql : schema.sql, create_user.sql, data.sql
2. Mettre le mot de passe dans frontend/META-INF/context.xml
3. Adapter le chemin de Tomcat dans lancer.bat, puis le lancer
