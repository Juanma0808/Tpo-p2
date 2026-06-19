# Casos de prueba — Red Social Profesional IT

Los casos verifican las funcionalidades principales del sistema y sus TDA propios
(Diccionario, Grafo, Pila, Árbol general y Cola). Todos se ejecutan desde la clase
`view.Main`, que corre la batería completa e imprime los resultados en consola.
Se incluyen tanto casos válidos como casos de error esperados (robustez).

| ID | Funcionalidad | TDA / Estructura |
|----|---------------|------------------|
| CP-01 | Registro de usuarios | Diccionario |
| CP-02 | Búsqueda de usuario existente | Diccionario |
| CP-03 | Búsqueda de usuario inexistente | Diccionario |
| CP-04 | Registro de ID duplicado (error) | Diccionario |
| CP-05 | Conexión entre usuarios | Grafo |
| CP-06 | Conexión duplicada (error) | Grafo |
| CP-07 | Grado de separación | Grafo + BFS |
| CP-08 | Grado de separación sin camino | Grafo + BFS |
| CP-09 | Recomendación de contactos de 2.º grado | Grafo |
| CP-10 | Edición de perfil | Pila (LIFO) |
| CP-11 | Deshacer cambios | Pila (LIFO) |
| CP-12 | Deshacer con historial vacío (error) | Pila (LIFO) |
| CP-13 | Construcción y búsqueda de habilidades | Árbol general + DFS |
| CP-14 | Postulaciones en orden de llegada | Cola (FIFO) |
| CP-15 | Procesar con cola vacía | Cola (FIFO) |
| CP-16 | Eliminación de usuario | Diccionario + Grafo |

---

## CP-01 — Registro de usuarios
- **Funcionalidad evaluada:** Alta de usuarios en el diccionario interno.
- **Datos de entrada:** 6 usuarios con IDs `u-001` a `u-006` (Ana, Carlos, Luis, Pedro, Marta, Sofía).
- **Resultado esperado:** Los 6 usuarios quedan registrados, con un mensaje de confirmación por cada uno.
- **Resultado obtenido:** `[Sistema] Usuario registrado: u-001 - Ana Perez` (… ídem para los 6 IDs).
- **Observaciones:** El alta se realiza sobre el TDA `Diccionario` propio (clave = ID, valor = Usuario).

## CP-02 — Búsqueda de usuario existente
- **Funcionalidad evaluada:** Recuperar un usuario por su ID.
- **Datos de entrada:** `buscarUsuario("u-003")`.
- **Resultado esperado:** El usuario Luis Garcia.
- **Resultado obtenido:** `[Usuario] id=u-003 | nombre=Luis Garcia | email=luis@mail.com | especialidad=Frontend Dev`.
- **Observaciones:** —

## CP-03 — Búsqueda de usuario inexistente
- **Funcionalidad evaluada:** Búsqueda de un ID que no existe.
- **Datos de entrada:** `buscarUsuario("u-999")`.
- **Resultado esperado:** `null` (sin resultado).
- **Resultado obtenido:** `null (no encontrado)`.
- **Observaciones:** El diccionario retorna `null` en lugar de lanzar excepción.

## CP-04 — Registro de ID duplicado
- **Funcionalidad evaluada:** Robustez ante alta de un ID ya existente.
- **Datos de entrada:** Registrar nuevamente un usuario con ID `u-001`.
- **Resultado esperado:** Excepción `IllegalStateException` y que no se duplique el usuario.
- **Resultado obtenido:** `[Excepcion esperada] Ya existe un usuario con id: u-001`.
- **Observaciones:** La excepción se captura y se reporta; el estado del sistema no cambia.

## CP-05 — Conexión entre usuarios
- **Funcionalidad evaluada:** Crear conexiones profesionales bidireccionales.
- **Datos de entrada:** `conectar` de los pares: (u-001,u-002), (u-001,u-005), (u-001,u-004), (u-002,u-003), (u-003,u-004), (u-003,u-006).
- **Resultado esperado:** 6 aristas no dirigidas creadas en el grafo.
- **Resultado obtenido:** `[Red] Conectados: u-001 <-> u-002` (… ídem para los 6 pares).
- **Observaciones:** Cada arista se agrega en ambos sentidos en el TDA `Grafo`.

## CP-06 — Conexión duplicada
- **Funcionalidad evaluada:** Robustez ante una conexión ya existente.
- **Datos de entrada:** `conectar("u-001", "u-002")` (ya conectados).
- **Resultado esperado:** Excepción `IllegalStateException`.
- **Resultado obtenido:** `[Excepcion esperada] Los vertices u-001 y u-002 ya estan conectados.`
- **Observaciones:** El grafo valida duplicados antes de agregar la arista.

## CP-07 — Grado de separación
- **Funcionalidad evaluada:** Camino mínimo entre dos usuarios mediante BFS.
- **Datos de entrada:** Pares desde Ana (u-001): a u-001, u-002, u-005, u-004, u-003 y u-006.
- **Resultado esperado:** 0 (misma persona), 1 (contacto directo), 2 y 3 según distancia.
- **Resultado obtenido:** Ana→Ana: 0 · Ana→Carlos: 1 · Ana→Marta: 1 · Ana→Pedro: 1 · Ana→Luis: 2 · Ana→Sofia: 3.
- **Observaciones:** El BFS se resuelve dentro del TDA `Grafo` usando `Cola` y `Diccionario` propios.

## CP-08 — Grado de separación sin camino
- **Funcionalidad evaluada:** Grado de separación contra un vértice inexistente.
- **Datos de entrada:** `gradoSeparacion("u-001", "u-999")`.
- **Resultado esperado:** `-1` (no existe camino).
- **Resultado obtenido:** `-1`.
- **Observaciones:** —

## CP-09 — Recomendación de contactos de 2.º grado
- **Funcionalidad evaluada:** Sugerir amigos de amigos que no sean contactos directos.
- **Datos de entrada:** `recomendar("u-001")` y `recomendar("u-002")`.
- **Resultado esperado:** Ana → Luis (u-003); Carlos → Marta (u-005), Pedro (u-004) y Sofía (u-006).
- **Resultado obtenido:** Ana → `u-003 - Luis Garcia`; Carlos → `u-005 - Marta Silva`, `u-004 - Pedro Ruiz`, `u-006 - Sofia Torres`.
- **Observaciones:** Se excluyen el propio usuario, sus contactos directos y los duplicados.

## CP-10 — Edición de perfil (apilar cambios)
- **Funcionalidad evaluada:** Modificar campos del perfil registrando cada cambio en la pila.
- **Datos de entrada:** Sobre Ana: email → `ana.nueva@empresa.com`, especialidad → `Full Stack Dev`, nombre → `Ana Maria Perez`.
- **Resultado esperado:** Los tres campos se actualizan y cada cambio queda apilado.
- **Resultado obtenido:** Estado final `nombre=Ana Maria Perez | email=ana.nueva@empresa.com | especialidad=Full Stack Dev`.
- **Observaciones:** Cada modificación apila un `CambioPerfil` en el TDA `Pila`.

## CP-11 — Deshacer cambios (desapilar)
- **Funcionalidad evaluada:** Revertir las modificaciones en orden LIFO.
- **Datos de entrada:** Tres `deshacerCambio()` consecutivos.
- **Resultado esperado:** Se revierte primero el nombre, luego la especialidad y por último el email, volviendo al estado inicial.
- **Resultado obtenido:** nombre → `Ana Perez`, especialidad → `Backend Dev`, email → `ana@mail.com`.
- **Observaciones:** Confirma el comportamiento LIFO de la pila (último cambio, primero en deshacerse).

## CP-12 — Deshacer con historial vacío
- **Funcionalidad evaluada:** Robustez al deshacer sin cambios pendientes.
- **Datos de entrada:** `deshacerCambio()` con la pila vacía.
- **Resultado esperado:** Excepción `IllegalStateException`.
- **Resultado obtenido:** `[Excepcion esperada] No hay cambios para deshacer.`
- **Observaciones:** —

## CP-13 — Construcción y búsqueda de habilidades (DFS)
- **Funcionalidad evaluada:** Armar el árbol de habilidades y buscar nodos por nombre.
- **Datos de entrada:** Árbol de Pedro con raíz `Tecnologia` y descendientes (Desarrollo, Infraestructura, Datos, Java, Spring, etc.). Búsquedas: `Java`, `Spring`, `Django`, `ML`, `DevOps`, `Vue`.
- **Resultado esperado:** Encuentra todos salvo `Vue`, indicando nivel y padre de cada uno.
- **Resultado obtenido:** `Java`→padre Desarrollo · `Spring`→padre Java · `Django`→padre Python · `ML`→padre Datos · `DevOps`→padre Infraestructura · `Vue`→no encontrado.
- **Observaciones:** La búsqueda recorre el árbol general con DFS recursivo.

## CP-14 — Postulaciones en orden de llegada (FIFO)
- **Funcionalidad evaluada:** Encolar postulaciones y procesarlas en orden de llegada.
- **Datos de entrada:** 4 postulaciones a la oferta `o-001` en el orden: Ana, Carlos, Luis, Pedro. Luego se procesan todas.
- **Resultado esperado:** Se procesan en el mismo orden de llegada (Ana → Carlos → Luis → Pedro), cambiando su estado a `EN_REVISION`.
- **Resultado obtenido:** Procesadas en orden: Ana Perez, Carlos Gomez, Luis Garcia, Pedro Ruiz → `EN_REVISION`.
- **Observaciones:** Confirma el comportamiento FIFO del TDA `Cola`.

## CP-15 — Procesar con cola vacía
- **Funcionalidad evaluada:** Robustez al procesar postulaciones sin pendientes.
- **Datos de entrada:** `procesarPostulacion()` con la cola ya vaciada.
- **Resultado esperado:** Mensaje informativo, sin error.
- **Resultado obtenido:** `[Empresa] 'Acme S.A.': no hay postulaciones pendientes.`
- **Observaciones:** —

## CP-16 — Eliminación de usuario
- **Funcionalidad evaluada:** Eliminar un usuario del diccionario y sus aristas del grafo.
- **Datos de entrada:** `eliminarUsuario("u-005")` (Marta). Vecinos de Ana antes: `[u-002, u-005, u-004]`.
- **Resultado esperado:** Marta se elimina del diccionario y desaparece de las listas de adyacencia; vecinos de Ana quedan `[u-002, u-004]`; su búsqueda devuelve `null`.
- **Resultado obtenido:** Vecinos de Ana después: `[u-002, u-004]`; `buscarUsuario("u-005")` → `null`.
- **Observaciones:** La eliminación limpia tanto el vértice como todas las referencias a él en el grafo.
