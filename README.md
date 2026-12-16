# Sistema de quesos

Programa de consola en Java para administrar el inventario de una quesería: registrar quesos, venderlos por kilo y consultar estadísticas.

## Funciones
- **Listar:** muestra todos los quesos con su precio por kilo y su stock.
- **Agregar queso:** registra un queso nuevo (máximo 10).
- **Vender queso:** descuenta los kilos vendidos y muestra el total a pagar. Valida que el queso exista y que haya stock suficiente.
- **Buscar:** muestra los datos de un queso por su nombre.
- **Estadísticas:** muestra el queso más caro y el valor total del inventario.
- **Eliminar queso:** borra un queso por su nombre.

## Estructura
- `model`: `Cheese` y `CheeseShop` (datos y lógica).
- `view`: `ConsoleView` (menú, entrada y mensajes).
- `runner`: `Runner` (punto de entrada).

## Cómo ejecutarlo
1. Clonar el repositorio e importarlo en Eclipse (*File → Import → Existing Projects into Workspace*).
2. Ejecutar `runner.Runner` (*Run As → Java Application*).

Requiere Java 25.

## Autora
Sofía Rivera