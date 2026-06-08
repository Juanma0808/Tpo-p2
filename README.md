# Tpo-p2
Trabajo Practico de Programacion 2 
Red Social Profesional IT
Integrantes
Nombre: Nofal, Juan Martin y Larre, Santiago
LU: 1156759, 1158242
Profesora: Leon María Angela
Materia: Programación II — Grupo 4 
Universidad: Universidad Argentina de la Empresa (UADE)

Alternativa elegida
Alternativa A: Ecosistema de red social profesional
Plataforma orientada al sector IT que permite gestionar perfiles laborales, conexiones profesionales, habilidades técnicas y postulaciones a ofertas de trabajo.

Estructuras de datos utilizadas
HashMap (Diccionario)RedProfesionalRecuperación inmediata de perfiles en O(1) por ID
Grafo no dirigidoRedProfesionalRed de conexiones profesionales entre usuarios
BFSRedProfesionalCálculo del grado de separación entre usuarios
Stack (Pila LIFO)UsuarioHistorial de cambios de perfil con soporte de deshacer
Árbol generalHabilidadOrganización jerárquica de habilidades técnicas
LinkedList (Cola FIFO)OfertaLaboralGestión de postulaciones en orden de llegada

Funcionalidades implementadas en esta segunda etapa

Registro y búsqueda de usuarios mediante identificador único
Conexión bidireccional entre profesionales (grafo no dirigido)
Cálculo de grado de separación entre usuarios usando BFS
Recomendación de contactos de segundo grado
Eliminación de usuarios y limpieza de conexiones en el grafo
Edición de perfil con historial de cambios (pila LIFO)
Operación de deshacer sobre la última modificación del perfil
Organización jerárquica de habilidades técnicas (árbol general con DFS)
Publicación de ofertas laborales por empresas
Postulaciones a ofertas con procesamiento en orden de llegada (cola FIFO)
Interfaces IGestorRed e IGestorEmpleo como contratos del sistema


Estructura del proyecto
src/
├── entidades/
│   ├── CambioPerfil.java       — Unidad del historial de cambios
│   ├── Empresa.java            — Empresa que publica ofertas
│   ├── Habilidad.java          — Nodo del árbol de habilidades
│   ├── OfertaLaboral.java      — Oferta con cola FIFO de postulaciones
│   ├── Postulacion.java        — Postulación de un usuario a una oferta
│   └── Usuario.java            — Perfil profesional con pila y árbol
├── interfaces/
│   ├── IGestorEmpleo.java      — Contrato de gestión de empleo
│   └── IGestorRed.java         — Contrato de gestión de la red
├── sistema/
│   └── RedProfesional.java     — Controlador central con HashMap y grafo
└── Main.java                   — Prueba integral de todas las estructuras

Actividades realizadas por cada integrante
Juan Martin Nofal

Configuración inicial del repositorio en GitHub
Implementación de Usuario con pila LIFO manual y árbol de habilidades
Implementación de Empresa y OfertaLaboral con cola FIFO
Implementación de RedProfesional con diccionario y grafo
Eliminación de estructuras previas refactorizadas

Santiago Larre

Implementación de interfaces IGestorRed e IGestorEmpleo
Implementación de CambioPerfil, Habilidad y Postulacion
Implementación de RedProfesional con Hashtable/Dictionary e IGestorRed
Desarrollo del Main con prueba integral de todas las estructuras


Link del repositorio
https://github.com/Juanma0808/Tpo-p2
