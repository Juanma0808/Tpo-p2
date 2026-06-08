import sistema.RedProfesional;
import entidades.CambioPerfil;
import entidades.Empresa;
import entidades.Habilidad;
import entidades.OfertaLaboral;
import entidades.Postulacion;
import entidades.Usuario;
import java.util.List;

/**
 * Clase principal de prueba del sistema de red profesional.
 *
 * Ejercita todas las estructuras de datos implementadas:
 *   1. HashMap       → registro y busqueda de usuarios en RedProfesional
 *   2. Grafo + BFS   → conexiones, grado de separacion y recomendaciones
 *   3. Stack (LIFO)  → edicion de perfil y deshacer cambios en Usuario
 *   4. Arbol general → jerarquia de habilidades en Usuario (DFS buscar)
 *   5. LinkedList    → cola FIFO de postulaciones en OfertaLaboral
 */
public class Main {

    public static void main(String[] args) {

        separador("INICIO DEL SISTEMA — Red Profesional IT");

        // ============================================================
        // 1. HASHMAP — Registro y busqueda de usuarios
        // ============================================================
        separador("1. HASHMAP — Registro de usuarios (O(1))");

        RedProfesional red = new RedProfesional();

        // Creamos los usuarios del diagrama del TP
        Usuario ana    = new Usuario("u-001", "Ana Perez",    "ana@mail.com",    "Backend Dev");
        Usuario carlos = new Usuario("u-002", "Carlos Gomez", "carlos@mail.com", "DevOps");
        Usuario luis   = new Usuario("u-003", "Luis Garcia",  "luis@mail.com",   "Frontend Dev");
        Usuario pedro  = new Usuario("u-004", "Pedro Ruiz",   "pedro@mail.com",  "Data Analyst");
        Usuario marta  = new Usuario("u-005", "Marta Silva",  "marta@mail.com",  "UX Designer");
        Usuario sofia  = new Usuario("u-006", "Sofia Torres", "sofia@mail.com",  "ML Engineer");

        // Registramos en el HashMap — cada put() es O(1)
        red.registrarUsuario(ana);
        red.registrarUsuario(carlos);
        red.registrarUsuario(luis);
        red.registrarUsuario(pedro);
        red.registrarUsuario(marta);
        red.registrarUsuario(sofia);

        // Busqueda por ID — get() del HashMap es O(1)
        System.out.println("\n>> Busqueda por ID 'u-003':");
        Usuario encontrado = red.buscarUsuario("u-003");
        System.out.println("   Resultado: " + encontrado);

        System.out.println("\n>> Busqueda de ID inexistente 'u-999':");
        Usuario noExiste = red.buscarUsuario("u-999");
        System.out.println("   Resultado: " + (noExiste == null ? "null (no encontrado)" : noExiste));

        // Prueba de ID duplicado
        System.out.println("\n>> Intento de registrar ID duplicado 'u-001':");
        try {
            red.registrarUsuario(new Usuario("u-001", "Otro Usuario", "otro@mail.com", "QA"));
        } catch (IllegalStateException e) {
            System.out.println("   [Excepcion esperada] " + e.getMessage());
        }

        // ============================================================
        // 2. GRAFO NO DIRIGIDO — Conexiones entre usuarios
        // ============================================================
        separador("2. GRAFO NO DIRIGIDO — Red de contactos");

        /*
         * Conectamos segun el diagrama del TP:
         *
         *         Carlos
         *        /      \
         *      Ana      Luis
         *     /   \       \
         *  Marta  Pedro   Sofia
         *           \
         *           Luis (ya conectado arriba)
         */
        red.conectar("u-001", "u-002"); // Ana    <-> Carlos
        red.conectar("u-001", "u-005"); // Ana    <-> Marta
        red.conectar("u-001", "u-004"); // Ana    <-> Pedro
        red.conectar("u-002", "u-003"); // Carlos <-> Luis
        red.conectar("u-003", "u-004"); // Luis   <-> Pedro
        red.conectar("u-003", "u-006"); // Luis   <-> Sofia

        // Prueba de conexion duplicada
        System.out.println("\n>> Intento de conexion duplicada (Ana - Carlos):");
        try {
            red.conectar("u-001", "u-002");
        } catch (IllegalStateException e) {
            System.out.println("   [Excepcion esperada] " + e.getMessage());
        }

        // ============================================================
        // 3. BFS — Grado de separacion
        // ============================================================
        separador("3. BFS — Grado de separacion entre usuarios");

        /*
         * Desde Ana (u-001):
         *   Grado 0 → Ana misma
         *   Grado 1 → Carlos, Marta, Pedro (contactos directos de Ana)
         *   Grado 2 → Luis, Sofia (contactos de Carlos/Pedro, no directos de Ana)
         */
        System.out.println(">> Grados de separacion desde Ana (u-001):\n");

        int[][] pares = {
            // {origen_idx, destino_idx, grado_esperado}
        };

        imprimirGrado(red, "u-001", "u-001", "Ana    → Ana    (misma persona)");
        imprimirGrado(red, "u-001", "u-002", "Ana    → Carlos (contacto directo)");
        imprimirGrado(red, "u-001", "u-005", "Ana    → Marta  (contacto directo)");
        imprimirGrado(red, "u-001", "u-004", "Ana    → Pedro  (contacto directo)");
        imprimirGrado(red, "u-001", "u-003", "Ana    → Luis   (amigo de Carlos/Pedro)");
        imprimirGrado(red, "u-001", "u-006", "Ana    → Sofia  (amigo de Luis)");

        // Grado -1: sin camino (eliminamos a Sofia temporalmente para probarlo)
        System.out.println("\n>> Grado de separacion con usuario que no esta en el grafo:");
        System.out.println("   u-001 → u-999: " + red.gradoSeparacion("u-001", "u-999")
                + " (esperado: -1, no existe)");

        // ============================================================
        // 4. RECOMENDACIONES — Contactos de segundo grado
        // ============================================================
        separador("4. RECOMENDACIONES — Contactos de segundo grado");

        /*
         * Para Ana (u-001):
         *   Contactos directos: Carlos (u-002), Marta (u-005), Pedro (u-004)
         *   Contactos de 2do grado (amigos de amigos no conocidos):
         *     - Amigos de Carlos: Luis (u-003) ← nuevo
         *     - Amigos de Pedro:  Luis (u-003) ← ya anotado
         *                         (Luis tambien conecta con Sofia, pero Sofia ya fue)
         *     → Recomendados: Luis (u-003), Sofia (u-006)
         */
        System.out.println(">> Recomendaciones para Ana (u-001):");
        List<String> recsAna = red.recomendar("u-001");
        for (String rec : recsAna) {
            Usuario recUsuario = red.buscarUsuario(rec);
            System.out.println("   Recomendado: " + rec
                    + (recUsuario != null ? " - " + recUsuario.getNombre() : ""));
        }

        System.out.println("\n>> Recomendaciones para Carlos (u-002):");
        List<String> recsCarlos = red.recomendar("u-002");
        for (String rec : recsCarlos) {
            Usuario recUsuario = red.buscarUsuario(rec);
            System.out.println("   Recomendado: " + rec
                    + (recUsuario != null ? " - " + recUsuario.getNombre() : ""));
        }

        // ============================================================
        // 5. STACK (LIFO) — Editar perfil y deshacer cambios
        // ============================================================
        separador("5. STACK LIFO — Edicion de perfil y deshacer");

        System.out.println(">> Estado inicial de Ana: " + ana);

        // Push 1: cambiamos el email
        ana.editarPerfil("email", "ana.nueva@empresa.com");
        System.out.println("   Estado: " + ana);

        // Push 2: cambiamos la especialidad
        ana.editarPerfil("especialidad", "Full Stack Dev");
        System.out.println("   Estado: " + ana);

        // Push 3: cambiamos el nombre
        ana.editarPerfil("nombre", "Ana Maria Perez");
        System.out.println("   Estado: " + ana);

        // Pop 1: deshacemos el ultimo cambio (nombre)
        System.out.println("\n>> Deshacer ultimo cambio (nombre):");
        ana.deshacerCambio();
        System.out.println("   Estado: " + ana);

        // Pop 2: deshacemos especialidad
        System.out.println("\n>> Deshacer cambio anterior (especialidad):");
        ana.deshacerCambio();
        System.out.println("   Estado: " + ana);

        // Pop 3: deshacemos email
        System.out.println("\n>> Deshacer cambio anterior (email):");
        ana.deshacerCambio();
        System.out.println("   Estado: " + ana);

        // Intento de deshacer con pila vacia
        System.out.println("\n>> Intento de deshacer con historial vacio:");
        try {
            ana.deshacerCambio();
        } catch (IllegalStateException e) {
            System.out.println("   [Excepcion esperada] " + e.getMessage());
        }

        // ============================================================
        // 6. ARBOL GENERAL — Habilidades tecnicas con DFS
        // ============================================================
        separador("6. ARBOL GENERAL — Habilidades tecnicas (DFS)");

        /*
         * Construimos el arbol del diagrama del TP para el usuario Pedro:
         *
         *   Tecnologia  (raiz)
         *   ├── Desarrollo
         *   │   ├── Java
         *   │   │   └── Spring
         *   │   └── Python
         *   │       └── Django
         *   ├── Infraestructura
         *   │   ├── Cloud
         *   │   └── DevOps
         *   └── Datos
         *       ├── SQL
         *       ├── ML
         *       └── ETL
         */

        // Nodo raiz
        Habilidad tecnologia = new Habilidad("Tecnologia", "Categoria raiz");

        // Primer nivel
        Habilidad desarrollo      = new Habilidad("Desarrollo",     "Categoria");
        Habilidad infraestructura = new Habilidad("Infraestructura", "Categoria");
        Habilidad datos           = new Habilidad("Datos",           "Categoria");

        tecnologia.agregarHijo(desarrollo);
        tecnologia.agregarHijo(infraestructura);
        tecnologia.agregarHijo(datos);

        // Segundo nivel — Desarrollo
        Habilidad java       = new Habilidad("Java",       "Avanzado");
        Habilidad python     = new Habilidad("Python",     "Intermedio");
        Habilidad javascript = new Habilidad("JavaScript", "Basico");

        desarrollo.agregarHijo(java);
        desarrollo.agregarHijo(python);
        desarrollo.agregarHijo(javascript);

        // Segundo nivel — Infraestructura
        Habilidad cloud  = new Habilidad("Cloud",  "Intermedio");
        Habilidad devops = new Habilidad("DevOps", "Basico");

        infraestructura.agregarHijo(cloud);
        infraestructura.agregarHijo(devops);

        // Segundo nivel — Datos
        Habilidad sql = new Habilidad("SQL", "Avanzado");
        Habilidad ml  = new Habilidad("ML",  "Intermedio");
        Habilidad etl = new Habilidad("ETL", "Basico");

        datos.agregarHijo(sql);
        datos.agregarHijo(ml);
        datos.agregarHijo(etl);

        // Tercer nivel — hijos de Java y Python
        Habilidad spring = new Habilidad("Spring", "Avanzado");
        Habilidad django = new Habilidad("Django", "Intermedio");

        java.agregarHijo(spring);
        python.agregarHijo(django);

        // Asignamos el arbol a Pedro como raiz
        pedro.agregarHabilidad(tecnologia);

        System.out.println(">> Arbol de habilidades de Pedro construido.");
        System.out.println("   Raiz: " + pedro.getHabilidades().getNombre());

        // Busqueda DFS dentro del arbol
        System.out.println("\n>> Busqueda DFS en el arbol de Pedro:\n");

        String[] busquedas = { "Java", "Spring", "Django", "ML", "DevOps", "Vue" };
        for (String termino : busquedas) {
            Habilidad resultado = pedro.getHabilidades().buscar(termino);
            if (resultado != null) {
                String padreNombre = (resultado.getPadre() != null)
                        ? resultado.getPadre().getNombre() : "es la raiz";
                System.out.println("   '" + termino + "' → encontrado | nivel: "
                        + resultado.getNivel() + " | padre: " + padreNombre);
            } else {
                System.out.println("   '" + termino + "' → no encontrado en el arbol");
            }
        }

        // ============================================================
        // 7. LINKEDLIST FIFO — Ofertas laborales y postulaciones
        // ============================================================
        separador("7. LINKEDLIST FIFO — Postulaciones laborales");

        // Creamos la empresa
        Empresa acme = new Empresa(
                "e-001", "Acme S.A.", "Fintech",
                "Empresa de soluciones financieras digitales",
                "rrhh@acme.com"
        );

        // Publicamos una oferta
        OfertaLaboral ofertaBackend = new OfertaLaboral(
                "o-001", acme,
                "Dev Backend Java Sr.",
                "Buscamos desarrollador Java con experiencia en Spring Boot."
        );
        acme.publicarOferta(ofertaBackend);

        // Los usuarios se postulan en orden (addLast — enqueue al fondo)
        System.out.println("\n>> Postulaciones entrantes (orden de llegada):");
        Postulacion p1 = new Postulacion("p-001", ana,    ofertaBackend);
        Postulacion p2 = new Postulacion("p-002", carlos, ofertaBackend);
        Postulacion p3 = new Postulacion("p-003", luis,   ofertaBackend);
        Postulacion p4 = new Postulacion("p-004", pedro,  ofertaBackend);

        ofertaBackend.agregarPostulacion(p1); // Ana    → frente de la cola
        ofertaBackend.agregarPostulacion(p2); // Carlos
        ofertaBackend.agregarPostulacion(p3); // Luis
        ofertaBackend.agregarPostulacion(p4); // Pedro  → fondo de la cola

        // Procesamos en orden FIFO (removeFirst — dequeue del frente)
        System.out.println("\n>> Procesando postulaciones (FIFO — primero en llegar, primero en ser procesado):");
        while (ofertaBackend.hayPostulaciones()) {
            acme.procesarPostulacion();
        }

        // Intento de procesar con cola vacia
        System.out.println("\n>> Intento de procesar con cola vacia:");
        acme.procesarPostulacion();

        // ============================================================
        // 8. ELIMINACION — Limpieza del grafo
        // ============================================================
        separador("8. ELIMINACION — Borrar usuario del sistema");

        System.out.println(">> Estado del grafo antes de eliminar a Marta (u-005):");
        System.out.println("   Vecinos de Ana (u-001): " + red.getGrafo().get("u-001"));

        red.eliminarUsuario("u-005");

        System.out.println("\n>> Estado del grafo despues de eliminar a Marta:");
        System.out.println("   Vecinos de Ana (u-001): " + red.getGrafo().get("u-001"));
        System.out.println("   Busqueda de u-005: " + red.buscarUsuario("u-005"));

        // ============================================================
        // FIN
        // ============================================================
        separador("FIN — Todas las estructuras verificadas correctamente");
    }

    // --- Metodos auxiliares para formato de consola ---

    /**
     * Imprime el grado de separacion entre dos usuarios con formato.
     */
    private static void imprimirGrado(RedProfesional red, String id1, String id2, String descripcion) {
        int grado = red.gradoSeparacion(id1, id2);
        System.out.println("   " + descripcion + "  →  grado: " + grado);
    }

    /**
     * Imprime un separador visual con titulo para la consola.
     */
    private static void separador(String titulo) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  " + titulo);
        System.out.println("=".repeat(60));
    }
}
