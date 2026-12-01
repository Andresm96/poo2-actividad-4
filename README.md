# Cafetería: descuentos en pedidos (AA4 – POO II)

Proyecto integrador de **Programación Orientada a Objetos II** (IU Digital, 2026).
Aplicación de escritorio en Java que calcula el descuento de un pedido de la cafetería:
si el total es mayor a **$10.000** (pesos colombianos) se descuenta el **15 %**; si no, el 0 %.

Autor: Andrés Felipe Murillo Cardona (`Andresm96`).

## Cómo ejecutarlo (Windows)

Necesita el JDK 17 o superior.

- Doble clic en **`ejecutar.bat`**: compila y abre la ventana.
- Doble clic en **`ejecutar_sin_bd.bat`**: abre la ventana con una ruta de base de datos que no existe, para ver el mensaje de error de conexión.

También se puede abrir la carpeta en Visual Studio Code y ejecutar `src/cafeteria/App.java`.

## Estructura

```
src/cafeteria/
  App.java                      punto de entrada: une modelo, base de datos y ventana
  modelo/       Producto (abstracta), Bebida, Comida, Menu
  logica/       ReglaDescuento (@FunctionalInterface), ReglasDescuento (lambda), CalculadoraDescuentos
  persistencia/ ConexionBD (JDBC + SQLite, try-with-resources)
  vista/        VentanaDescuentos (Swing: JFrame, JPanel, JTextField, JButton, JTextArea)
lib/            sqlite-jdbc-3.47.1.0.jar (driver de SQLite)
docs/           diagrama-clases.png
```

## Qué se aplicó

| Tema | Dónde |
|---|---|
| Herencia y polimorfismo | `Bebida` y `Comida` heredan de `Producto` y sobrescriben `getTipo()` y `getDetalle()` |
| Principio abierto/cerrado (SOLID) | `CalculadoraDescuentos` recibe una lista de `ReglaDescuento`; una regla nueva no cambia la calculadora |
| Bajo acoplamiento | La ventana no calcula nada: llama a `CalculadoraDescuentos` y a `ConexionBD` |
| Interfaz funcional y lambda | `ReglaDescuento` + `total -> total > 10000 ? total * 0.15 : 0` |
| JDBC y excepciones | `ConexionBD` usa try-with-resources; la ventana captura `SQLException` y muestra el error |
| Eventos | El `ActionListener` del botón lee el monto, aplica la lambda y muestra el total |
