# Tpo-p2 — Red Social Profesional IT

Trabajo Práctico de Programación II

## Integrantes
- Nofal, Juan Martín — LU 1156759
- Larre, Santiago — LU 1158242

Profesora: León, María Ángela
Materia: Programación II — Grupo 4
Universidad: Universidad Argentina de la Empresa (UADE)

## Alternativa elegida
**Alternativa A: Ecosistema de red social profesional.**
Plataforma orientada al sector IT que permite gestionar perfiles laborales,
conexiones profesionales, habilidades técnicas y postulaciones a ofertas de trabajo.

## TDA implementados (estructuras propias, sin java.util)

Todas las estructuras de datos fueron desarrolladas por el grupo en el paquete `tda`,
cada una con su interfaz. **No se utilizan las implementaciones nativas de Java.**

| TDA | Interfaz | Uso en el sistema |
|-----|----------|-------------------|
| `Lista<T>` | `ILista<T>` | Lista enlazada genérica (hijos del árbol, ofertas, resultados) |
| `Pila<T>` | `IPila<T>` | Historial de cambios de perfil con "deshacer" (LIFO) en `Usuario` |
| `Cola<T>` | `ICola<T>` | Cola FIFO de postulaciones en `OfertaLaboral` |
| `Diccionario<K,V>` | `IDiccionario<K,V>` | Registro y búsqueda de usuarios por ID en `RedProfesional` |
| `Grafo<T>` | `IGrafo<T>` | Red de contactos + grado de separación (BFS) en `RedProfesional` |
| Árbol general | — | Jerarquía de habilidades técnicas en `Habilidad` (autorreferencial, DFS) |

> El `Grafo` se construye encadenando otros TDA propios: usa un `Diccionario<T, Lista<T>>`
> para las adyacencias, y `Cola` + `Diccionario` para el recorrido BFS.
> El único tipo de `java.util` empleado es `Date` (marca temporal), que no es una estructura de datos.

## Funcionalidades implementadas
- Registro y búsqueda de usuarios mediante identificador único (Diccionario)
- Conexión bidireccional entre profesionales (Grafo no dirigido)
- Cálculo del grado de separación entre usuarios (BFS sobre el Grafo)
- Recomendación de contactos de segundo grado
- Eliminación de usuarios y limpieza de conexiones del grafo
- Edición de perfil con historial de cambios y operación de deshacer (Pila LIFO)
- Organización jerárquica de habilidades técnicas (Árbol general con búsqueda DFS)
- Publicación de ofertas laborales por empresas
- Postulaciones procesadas en orden de llegada (Cola FIFO)
- Interfaces `IGestorRed` e `IGestorEmpleo` como contratos del sistema

## Estructura del proyecto

```
src/
├── tda/                       — Estructuras de datos propias (TDA)
│   ├── ILista.java / Lista.java
│   ├── IPila.java / Pila.java
│   ├── ICola.java / Cola.java
│   ├── IDiccionario.java / Diccionario.java
│   └── IGrafo.java / Grafo.java
├── interfaces/                — Contratos de los gestores
│   ├── IGestorRed.java
│   └── IGestorEmpleo.java
├── model/                     — Entidades del dominio
│   ├── CambioPerfil.java
│   ├── Empresa.java
│   ├── Habilidad.java
│   ├── OfertaLaboral.java
│   ├── Postulacion.java
│   └── Usuario.java
├── controller/                — Controlador central de la red
│   └── RedProfesional.java
└── view/                      — Punto de entrada / prueba integral
    └── Main.java
```

## Cómo compilar, ejecutar y probar

### Opción 1 — Eclipse
1. **File → Open Projects from File System** y seleccionar la carpeta del proyecto.
2. Asegurarse de que `src` esté marcada como *source folder*
   (clic derecho en el proyecto → Properties → Java Build Path → Source).
3. Clic derecho en `src/view/Main.java` → **Run As → Java Application**.
4. La salida aparece en la consola de Eclipse.

> Si se ven mal las tildes en consola, configurar el encoding del proyecto en UTF-8:
> Properties → Resource → Text file encoding → UTF-8.

### Opción 2 — Línea de comandos (requiere JDK 8 o superior)
Desde la raíz del proyecto:

```bash
# Compilar (el punto de entrada arrastra todas las clases por sus imports)
javac -encoding UTF-8 -d out -sourcepath src src/view/Main.java

# Ejecutar
java -cp out view.Main
```

### Pruebas
La clase `Main` ejecuta una **prueba integral** que ejercita los seis TDA y todas las
funcionalidades, imprimiendo en consola: registro/búsqueda, conexiones, grado de
separación, recomendaciones, deshacer cambios, recorrido del árbol de habilidades,
cola de postulaciones y eliminación de usuarios. Incluye casos de error esperados
(IDs duplicados, conexiones duplicadas, deshacer con historial vacío, búsquedas
inexistentes) que se capturan y reportan.

## Repositorio
https://github.com/Juanma0808/Tpo-p2
