@echo off
javac -cp "lib/*" -d out src\modelo\*.java src\descuento\*.java src\datos\*.java src\vista\*.java
java -cp "out;lib/*" vista.VentanaPrincipal