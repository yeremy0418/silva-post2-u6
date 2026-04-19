# Laboratorio Post 2 - Unidad 6

## Nombre esperado del repositorio
silva-post2-u6

Nota: el directorio actual es `spaghetti-lab`. Para cumplir el enunciado, el repositorio final en GitHub debe publicarse con el nombre `silva-post2-u6`.

## Objetivo
Refactorizar una solucion con codigo tipo spaghetti hacia un diseno con patrones **Strategy** y **Command**, manteniendo el comportamiento funcional del calculo de descuentos para pedidos.

## Arquitectura final

### Clases principales
- `Pedido`: entidad de dominio con id, tipo de cliente, total y codigo promocional.
- `EstrategiaDescuento`: interfaz del patron Strategy.
- `DescuentoVIP`: estrategia concreta para clientes VIP.
- `DescuentoPremium`: estrategia concreta para clientes PREMIUM.
- `DescuentoEstandar`: estrategia concreta para clientes ESTANDAR.
- `SelectorEstrategia`: punto unico de decision para mapear tipo de cliente -> estrategia.
- `ComandoPedido`: interfaz del patron Command.
- `ComandoProcesarPedido`: comando concreto que ejecuta el procesamiento de un pedido.
- `Main`: crea pedidos, selecciona estrategia y ejecuta comandos.

### Flujo de ejecucion
1. `Main` crea la lista de pedidos.
2. `Main` usa `SelectorEstrategia` para obtener la estrategia de cada pedido.
3. `Main` construye `ComandoProcesarPedido` por cada pedido.
4. Se ejecuta `ComandoPedido.ejecutar()` para procesar y registrar salida.

## Comparacion antes y despues (anidamiento)

### Antes (Spaghetti Code)
- La logica de descuento estaba concentrada en un solo metodo con condicionales anidados.
- Nivel de anidamiento alto (hasta 6 niveles), baja mantenibilidad.
- Regla de negocio + salida + alerta mezcladas en el mismo bloque de control.

### Despues (Strategy + Command)
- El calculo de descuento se separa por tipo de cliente en estrategias concretas.
- La ejecucion de cada operacion sobre pedidos se encapsula en comandos.
- `SelectorEstrategia` centraliza la seleccion de estrategia.
- Menor complejidad ciclomatica por clase y mejor trazabilidad.

## Validacion de funcionamiento

### Compilacion
```bash
mvn compile
```

### Ejecucion
```bash
mvn exec:java -Dexec.mainClass=com.universidad.antipatrones.Main
```

### Salida de ejemplo (referencia de salida)
```text
=== INICIO PRUEBAS DEL PROCESADOR ===

Procesando pedido: P001
 Estrategia: VIP | Descuento: 45%
 Total final: $660,00
 [ALERTA] Pedido de alto valor: P001
Pedido P001 procesado.

Procesando pedido: P002
 Estrategia: VIP | Descuento: 30%
 Total final: $420,00
Pedido P002 procesado.

Procesando pedido: P003
 Estrategia: PREMIUM | Descuento: 15%
 Total final: $255,00
Pedido P003 procesado.

Procesando pedido: P004
 Estrategia: ESTANDAR | Descuento: 8%
 Total final: $138,00
Pedido P004 procesado.

Procesando pedido: P005
 Estrategia: ESTANDAR | Descuento: 0%
 Total final: $80,00
Pedido P005 procesado.

=== FIN PRUEBAS DEL PROCESADOR ===
```

## Checklist de checkpoints
- Compila con `mvn compile`.
- Existe `EstrategiaDescuento` y sus 3 implementaciones.
- Existe `ComandoPedido` y `ComandoProcesarPedido`.
- Existe `SelectorEstrategia`.
- `Main` usa el nuevo diseno con comandos y selector.

## Orden de commits requerido (al publicar en GitHub)
1. `feat: implementar ProcesadorPedidos con Spaghetti Code (version inicial)`
2. `feat: crear interfaces y estrategias de descuento con patron Strategy`
3. `feat: implementar patron Command y SelectorEstrategia; refactorizar Main`

Si tu proyecto local no tiene historial Git, primero inicializa el repositorio y reconstruye estos commits en ese orden antes de subir a GitHub.

## Capturas incluidas en el repositorio
- Captura del comando de compilacion: [captures/01-comando-compilacion.png.png](captures/01-comando-compilacion.png.png)
- Captura de la salida de compilacion: [captures/02-salida-compile.png.png](captures/02-salida-compile.png.png)
- Captura del comando de ejecucion: [captures/03-comando-ejecucion.png.png](captures/03-comando-ejecucion.png.png)
- Captura de la salida de ejecucion de Main: [captures/04-salida-main.png.png](captures/04-salida-main.png.png)

Estas capturas en formato PNG documentan la compilacion y la ejecucion del proyecto para un repositorio publico.
