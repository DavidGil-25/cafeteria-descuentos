# Cafetería - Gestión de descuentos (POO 2)

Java + Swing + JDBC (SQLite).

## Ejecutar
1. Descargar `sqlite-jdbc-X.jar` (https://github.com/xerial/sqlite-jdbc/releases) y ponerlo en `lib/`.
2. Compilar: `javac -cp "lib/*" -d out $(find src -name "*.java")`
3. Ejecutar: `java -cp "out:lib/*" vista.VentanaPrincipal` (en Windows usar `;` en vez de `:`)

Si el driver no está, la app abre igual y muestra el error de conexión en el JTextArea.
