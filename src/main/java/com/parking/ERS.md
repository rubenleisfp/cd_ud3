# Especificación (contrato)

## 1. Clase `Tarifa`

### Método `calcular(minutos)`

- Hasta **10 minutos (inclusive)**: el importe es **0 €**.
- A partir de ahí, se aplica una tarifa de **0,03 € por minuto**.
- El importe máximo diario es de **18 €**.
- Si los minutos son negativos, lanza `IllegalArgumentException`.

### Método `calcular(minutos, esMoto)`

- Calcula la tarifa anterior.
- Si `esMoto` es `true`, aplica una reducción del 50 % (la mitad del importe).
- Si `esMoto` es `false`, aplica la tarifa normal.

## 2. Clase `Aparcamiento`

### Constructor `Aparcamiento(capacidad)`

- La capacidad debe ser mayor que 0.
- Si la capacidad es menor o igual a 0, lanza `IllegalArgumentException`.

### Método `entrar(matricula)`

- La matrícula no puede ser `null` ni estar en blanco. En caso contrario, lanza `IllegalArgumentException`.
- Normaliza la matrícula:
  - Elimina los espacios al principio y al final.
  - Convierte todos los caracteres a mayúsculas.
- Si el vehículo ya está dentro, lanza `IllegalStateException`.
- Si el aparcamiento está completo, lanza `IllegalStateException` con el mensaje `"Aparcamiento completo"`.

### Método `salir(matricula, minutos)`

- Devuelve el importe que debe pagar el vehículo.
- Si el vehículo no está dentro, lanza `IllegalStateException`.
- Si los minutos son negativos:
  - Lanza `IllegalArgumentException`.
  - El vehículo debe permanecer dentro del aparcamiento.

### Métodos de consulta

| Método | Comportamiento |
|---|---|
| `plazasLibres()` | Devuelve el número de plazas disponibles. |
| `estaCompleto()` | Devuelve `true` si no quedan plazas libres; `false` en caso contrario. |
| `contiene(matricula)` | Devuelve `true` si el vehículo está dentro; `false` en caso contrario. |