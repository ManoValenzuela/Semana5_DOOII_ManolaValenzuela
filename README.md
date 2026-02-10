# 📦 Simulación de Entregas Concurrentes – DOO II (Semana 5)

Proyecto desarrollado para la asignatura **Desarrollo Orientado a Objetos II**, enfocado en el uso de **programación concurrente en Java**, sincronización de hilos y manejo de recursos compartidos.

---

## 🧠 Descripción general

El sistema simula una **zona de carga de pedidos**, desde la cual **varios repartidores (hilos)** retiran pedidos de forma concurrente para entregarlos.

Todos los repartidores comparten un mismo recurso (`ZonaDeCarga`), por lo que se implementa **sincronización** para evitar que un pedido sea retirado por más de un hilo al mismo tiempo.

Cada pedido pasa por distintos **estados**, permitiendo observar su ciclo de vida durante la ejecución.

---

## 🧱 Componentes principales

### 📌 Pedido
Representa un pedido a entregar.

**Atributos:**
- `id`
- `direccionEntrega`
- `estado`

**Estados posibles (`EstadoPedido`):**
- `PENDIENTE`
- `EN_REPARTO`
- `ENTREGADO`

---

### 📌 ZonaDeCarga
Recurso compartido entre los repartidores.

- Implementada con una `Queue<Pedido>`
- Métodos sincronizados (`synchronized`)
- Uso de `wait()` y `notifyAll()` para coordinar acceso concurrente
- Permite cerrar la zona cuando no se agregarán más pedidos

---

### 📌 Repartidor
Representa un repartidor que trabaja en un hilo independiente.

- Implementa `Runnable`
- Retira pedidos desde la `ZonaDeCarga`
- Cambia el estado del pedido y simula el tiempo de entrega

---

### 📌 Main
Clase principal del sistema.

- Inicializa la zona de carga
- Agrega al menos 5 pedidos
- Crea un pool de 3 hilos (`ExecutorService`)
- Ejecuta la simulación concurrente y espera su finalización

---

## ⚙️ Tecnologías utilizadas

- Java
- `ExecutorService`
- `synchronized`
- `wait()` / `notifyAll()`
- Programación concurrente

---

## ▶️ Ejecución

Ejecutar la clase `Main`.

La consola mostrará cómo los repartidores retiran y entregan pedidos en paralelo, junto con los cambios de estado.

---

## 🖥️ Resultados esperados en consola

Al ejecutar la aplicación, se espera observar en la consola una salida similar a la siguiente:

- Inicialización de la zona de carga
- Registro de los pedidos agregados
- Inicio de los repartidores trabajando en paralelo
- Retiro de pedidos desde la zona de carga por distintos repartidores
- Cambio de estado de los pedidos (`PENDIENTE → EN_REPARTO → ENTREGADO`)
- Finalización ordenada de los repartidores

**Ejemplo de salida (referencial):**

```text
[Zona de carga inicializada]

Pedido #1 agregado. Destino: Santiago Centro
Pedido #2 agregado. Destino: Providencia
Pedido #3 agregado. Destino: Ñuñoa
Pedido #4 agregado. Destino: Recoleta
Pedido #5 agregado. Destino: Las Condes

[Repartidor - Juan] Retirando pedido #1...
[Repartidor - Juan] Estado: EN_REPARTO
[Repartidor - Camila] Retirando pedido #2...
[Repartidor - Pedro] Retirando pedido #3...

[Repartidor - Juan] Estado: ENTREGADO
[Repartidor - Camila] Estado: ENTREGADO
[Repartidor - Pedro] Estado: ENTREGADO

[Zona de carga vacía]
Todos los pedidos han sido entregados correctamente ✅

```

El orden exacto de los mensajes puede variar debido a la ejecución concurrente de los hilos, lo cual es esperado.

✅ Objetivo cumplido

Este proyecto demuestra:

Uso de hilos en Java

Acceso seguro a un recurso compartido

Coordinación entre hilos

Manejo de estados en un entorno concurrente