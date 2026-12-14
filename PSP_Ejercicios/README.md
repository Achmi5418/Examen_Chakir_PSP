# Ejercicios Examen

## Ejercicio 1

Tres corredores (dorsales 1, 2 y 3) se tienen que ir pasando un testigo. El testigo tiene un turno que empieza en 1. Cada corredor espera con `wait()` hasta que le toca, corre durante un segundo con `Thread.sleep(1000)` y después avanza el turno con `notifyAll()`.

Salida esperada:

```
Corredor 1 corriendo...
Corredor 1 entrega el testigo.
Corredor 2 corriendo...
Corredor 2 entrega el testigo.
Corredor 3 corriendo...
Corredor 3 entrega el testigo.
```

## Ejercicio 2

Una cuenta con 1.000 € de saldo inicial que varios clientes usan a la vez. Los métodos `ingresar` y `retirar` son `synchronized` para que no se mezclen las operaciones. Un retiro no se hace si no hay saldo suficiente.

- `CuentaBancaria`: guarda el saldo y tiene los métodos de ingresar y retirar.
- `ClienteBanco`: Hace cinco operaciones aleatorias de entre 100 y 400 euros, con 200 ms de espera entre operaciones.
- `Main`: crea cuatro clientes que comparten la misma cuenta, espera a que terminen con `join()` y muestra el saldo final.


Si un cliente intenta retirar más de lo que hay, aparece:

```
Saldo insuficiente para Cliente-3 (intento de retirar 319,00 €)
```


Salida de ejemplo (las operaciones son aleatorias, así que cada ejecución es distinta):

```
Cliente-2 ingresa 154,00 € | Saldo actual: 1154,00 €
Cliente-4 retira 280,00 € | Saldo actual: 874,00 €
Cliente-3 ingresa 337,00 € | Saldo actual: 1211,00 €
Cliente-1 retira 213,00 € | Saldo actual: 998,00 €
...
Operaciones finalizadas. Saldo final: 149,00 €
```

## Ejercicio 3

Un servidor que hace operaciones matemáticas y un cliente que las pide por teclado. Se comunican por TCP en el puerto 6000.

- `ServidorCalculadora`: escucha en el puerto 6000, lee cada línea con `BufferedReader` y responde con `PrintWriter`. Si recibe `FIN` responde `BYE` y termina.
- `ClienteCalculadora`: lee la operación del teclado, la envía al servidor y muestra la respuesta.


Salida esperada en el cliente:

```
Conectado a la calculadora en localhost:6000
Operación (OPERACION NUM1 NUM2, o FIN para terminar): SUMA 10 5
Resultado: 15.0
Operación (OPERACION NUM1 NUM2, o FIN para terminar): RESTA 20 8
Resultado: 12.0
Operación (OPERACION NUM1 NUM2, o FIN para terminar): MULT 4 6
Resultado: 24.0
Operación (OPERACION NUM1 NUM2, o FIN para terminar): DIV 10 2
Resultado: 5.0
Operación (OPERACION NUM1 NUM2, o FIN para terminar): DIV 10 0
Resultado: ERROR: División por cero
Operación (OPERACION NUM1 NUM2, o FIN para terminar): FIN
Resultado: BYE
```