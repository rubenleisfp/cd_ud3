# Gestor de salidas

Estas clases se añaden al proyecto en el paquete `com.parking`, dentro de `src/main/java/com/parking/`.

**No necesitas entender cómo están programadas las clases**: basta con conocer su comportamiento y saber qué hacen.

## Especificación de `GestorSalidas.cobrarSalida(matricula, minutos, telefono)`

| Situación | Resultado esperado |
|---|---|
| Minutos negativos | Lanza `IllegalArgumentException`. No se llama a ningún servicio. |
| Importe igual a 0 (estancia gratuita) | Devuelve `true`. No se realiza ningún cobro ni se envía ningún SMS. |
| Importe mayor que 0 | Se llama a `pasarela.cobrar(matricula, importe)`. |
| La pasarela devuelve `false` | Devuelve `false`. No se envía ningún SMS. |
| La pasarela devuelve `true` | Se envía un SMS al teléfono indicado con un mensaje que incluye el importe cobrado. Devuelve `true`. |
| El envío del SMS falla (`IllegalStateException`) | La excepción se ignora y el método devuelve `true`. |
| La pasarela lanza una excepción | La excepción se propaga al llamador y no se envía ningún SMS. |