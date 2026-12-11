@echo off
rem Modifier ce chemin selon votre installation de Tomcat 10
set TOMCAT=C:\apache-tomcat-10
call mvn clean package || exit /b 1
copy /Y target\pharmacie.war "%TOMCAT%\webapps\" || exit /b 1
call "%TOMCAT%\bin\startup.bat"
