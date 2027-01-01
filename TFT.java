// Actualizado el 01/01/2027 a las 18:07
package tft;

import java.util.Scanner;
import java.io.*;

public class TFT
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        mostrarMenu(input);
        input.close();
    }

    // Clase Objeto 
    public static class Objeto implements Serializable {
        String nombre;
        int dañoBase;
        String calidad;
    }

    // Clase Campeon 
    public static class Campeon implements Serializable {
        int id;
        String nombre;
        String rol;
        int nivel;
        int vida;
        int dañoBase;
        int habilidadEspecial;
        int cantidadObjetos;
        Objeto[] objetos;
    }
    
    // Helpers

    // Lee un número entero validando el tipo de dato y que esté dentro del rango [min, max]
    public static int leerEnteroEnRango(Scanner input, int min, int max, String prompt)
    {
        int valorLeido = min;
        do
        {
            if (valorLeido < min || valorLeido > max)
            {
                System.out.println("ERROR: INTRODUCIR UN NUMERO EN RANGO");
            }
            System.out.print(prompt);
            while (!input.hasNextInt())
            {
                System.out.print("ERROR: INTRODUCE UN NUMERO ENTERO: ");
                input.next();
            }
            valorLeido = input.nextInt();
            input.nextLine();
        } while (valorLeido < min || valorLeido > max);
        return valorLeido;
    }

    // Lee una cadena de texto no vacía y sin espacios
    public static String leerCadenaSinEspacios(Scanner input, String prompt)
    {
        String texto = "";
        do
        {
            if (texto.contains(" "))
            {
                System.out.println("ERROR: LA CADENA NO PUEDE CONTENER ESPACIOS");
            }
            System.out.print(prompt);
            texto = input.nextLine();
        } while (texto.contains(" ") || texto.isEmpty());
        return texto;
    }

    // Imprime un encabezado en mayúsculas enmarcado con líneas decorativas
    public static void imprimirCabecera(String titulo)
    {
        System.out.println("=================================================");
        System.out.println(titulo.toUpperCase());
        System.out.println("=================================================");
    }
    
    // Manda un numero aleatorio dentro del rango seleccionado
    public static int numeroAleatorioEnRango(int min, int max)
    {
        return (int) (Math.random() * (max - min + 1)) + min;
    }
    
    // Muestra por consola las opciones para elegir entre el Equipo Rojo y el Equipo Azul
    public static int opcionesSeleccionDeEquipos(Scanner input)
    {
        final int EQUIPO_ROJO = 1;
        final int EQUIPO_AZUL = 2;
        
        int opcion;
        
        System.out.println("\n=== SELECCIONA EL EQUIPO ===");
        System.out.println("1. Equipo Rojo");
        System.out.println("2. Equipo Azul");
        opcion = leerEnteroEnRango(input, EQUIPO_ROJO, EQUIPO_AZUL, "Selecciona un equipo: ");
        switch (opcion)
        {
            case EQUIPO_ROJO ->
            {
                System.out.println("\n=== HAS SELECCIONADO EL EQUIPO ROJO ===");
                return EQUIPO_ROJO;
            }
            case EQUIPO_AZUL -> 
            {
                System.out.println("\n=== HAS SELECCIONADO EL EQUIPO AZUL ===");
                return EQUIPO_AZUL;
            }
            default -> System.out.println("Error: Opcion no valida.");
        }
        return 0;
    }
    
    // Muestra por consola las opciones para elegir entre los campones de un equipo
    public static int opcionesSeleccionDeCampeon(Scanner input, Campeon[] equipo, int tope)
    {
        final int MIN = 0;
        final int MAX = tope-1;

        System.out.println("\n=== SELECCIONA EL CAMPEON===\n");
        for (int i = 0; i < tope; i++)
        {
            System.out.println("ID " + equipo[i].id + " || "+ equipo[i].nombre + " || Nivel: "+equipo[i].nivel);
        }
        return (leerEnteroEnRango(input, MIN, MAX, "Selecciona un campeon: "));
    }
    
    // Imprime por consola todos los atributos de un campeón
    public static void mostrarFichaCampeon(Campeon campeon)
    {
        System.out.println("ID:                 " + campeon.id);
        System.out.println("Nombre:             " + campeon.nombre);
        System.out.println("Rol:                " + campeon.rol);
        System.out.println("Nivel:              " + campeon.nivel+"/3");
        System.out.println("Vida:               " + campeon.vida);
        System.out.println("Dano Base:          " + campeon.dañoBase);
        System.out.println("Habilidad Especial: " + campeon.habilidadEspecial);
        System.out.println("Objetos equipados:  " + campeon.cantidadObjetos + "/" + campeon.objetos.length);
        System.out.println("================================\n");
    }
    
    // Tabla de los posibles campeones
    public static void mostrarCampeonesDisponibles()
    {
        final String[] campeones = {"Ahri", "Zed", "Malphite", "Thresh", "Yasuo","Lux", "Akali", "Braum", "Ornn", "Darius"};
        final String[] roles = {"Mago", "Asesino", "Tanque", "Soporte", "Luchador","Mago", "Asesino", "Soporte", "Tanque", "Luchador"};

        System.out.println("CAMPEONES DISPONIBLES");
        System.out.println("+----+------------+-----------+");
        System.out.println("| #  | CAMPEON    | ROL       |");
        System.out.println("+----+------------+-----------+");

        for (int i = 0; i < campeones.length; i++)
        {
            System.out.printf("| %-2d | %-10s | %-9s |\n", (i + 1), campeones[i], roles[i]);
        }

        System.out.println("+----+------------+-----------+");
    }
    
    // Menú principal

    // Muestra por consola las 15 opciones disponibles del menú de Teamfight Tactics
    public static void opcionesMenu()
    {
        System.out.println("\n=== MENU DE OPCIONES - TEAMFIGHT TACTICS ===");
        System.out.println("1. Generar campeon");
        System.out.println("2. Subir nivel campeon");
        System.out.println("3. Modificar campeon");
        System.out.println("4. Buscar campeon");
        System.out.println("5. Eliminar campeon");
        System.out.println("6. Equipar objeto");
        System.out.println("7. Eliminar objeto");
        System.out.println("8. Mostrar equipos");
        System.out.println("9. Empezar combate");
        System.out.println("10. Reiniciar equipos");
        System.out.println("11. Guardar equipos en archivos binarios");
        System.out.println("12. Cargar equipos desde archivos binarios");
        System.out.println("13. Guardar nombres de campeones en archivo de texto");
        System.out.println("14. Mostrar nombres de campeones desde archivo de texto");
        System.out.println("15. Salir del juego");
    }

    // Gestiona el bucle principal del menú, las estructuras de datos locales y las llamadas a cada opción
    public static void mostrarMenu(Scanner input)
    {
        imprimirCabecera("           LEAGUE OF LEGENDS - TFT               ");
        final int MAX_CAMPEONES = 5;
        final int OPCION_MIN = 1;
        final int OPCION_SALIR = 15;

        final String FICHERO_ROJO = "equipo_rojo.dat";
        final String FICHERO_AZUL = "equipo_azul.dat";
        final String FICHERO_NOMBRES = "nombres_campeones.txt";

        Campeon[] equipoRojo = new Campeon[MAX_CAMPEONES];
        Campeon[] equipoAzul = new Campeon[MAX_CAMPEONES];
        int topeRojo = 0;
        int topeAzul = 0;

        int opcion;
        do
        {
            opcionesMenu();
            opcion = leerEnteroEnRango(input, OPCION_MIN, OPCION_SALIR, "Selecciona una opcion (1-15): ");

            switch (opcion)
            {
                case 1 ->
                {
                    // Usamos un array para devolver los 2 topes a la vez
                    int[] topes = generarCampeon(input, equipoRojo, equipoAzul, topeRojo, topeAzul);
                    topeRojo = topes[0];
                    topeAzul = topes[1];
                }
                case 2 -> subirNivelCampeon(input, equipoRojo, equipoAzul, topeRojo, topeAzul);
                case 3 -> modificarCampeon(input, equipoRojo, equipoAzul, topeRojo, topeAzul);
                case 4 -> buscarCampeon(input, equipoRojo, equipoAzul, topeRojo, topeAzul);
                case 5 -> 
                {
                    int[] topes = eliminarCampeon(input, equipoRojo, equipoAzul, topeRojo, topeAzul);
                    topeRojo = topes[0];
                    topeAzul = topes[1];
                }
                case 6 -> equiparObjeto(input);
                case 7 -> eliminarObjeto(input);
                case 8 -> mostrarEquipos(input);
                case 9 -> empezarCombate(input);
                case 10 -> 
                {                
                    if(reiniciarEquipos(input, equipoRojo, equipoAzul, topeRojo, topeAzul)[0]==0){
                        topeRojo=0;
                    }else if(reiniciarEquipos(input, equipoRojo, equipoAzul, topeRojo, topeAzul)[1]==0){
                        topeAzul=0;
                    }
                    
                }
                case 11 -> 
                {
                    guardarEquiposBinario(input, equipoRojo, equipoAzul);
                }
                case 12 -> 
                {
                    int [] topes = cargarEquiposBinario(input, equipoRojo, equipoAzul, topeRojo, topeAzul); 
                    topeRojo=topes[0];
                    topeAzul=topes[1];
                }
                case 13 -> guardarNombresTexto(input);
                case 14 -> mostrarNombresTexto(input);
                case 15 -> System.out.println("Saliendo del juego. ¡Hasta la proxima, invocador!");
                default -> System.out.println("Error: Opcion no valida.");
            }
        } while (opcion != OPCION_SALIR);
    }
    
    // Métodos de las opciones del menú

    // --- Opción 1: Crea un nuevo campeón y lo añade al equipo elegido ---
    public static int[] generarCampeon(Scanner input, Campeon[] equipoRojo, Campeon[] equipoAzul, int topeRojo, int topeAzul)
    {
        imprimirCabecera("                GENERAR CAMPEON                  ");
        final int EQUIPO_ROJO = 1;
        final int EQUIPO_AZUL = 2;
        final int MAX_TOPE = 5;
        
        int equipoSeleccionado = opcionesSeleccionDeEquipos(input);
        if(EQUIPO_ROJO == equipoSeleccionado && topeRojo < MAX_TOPE)
        {
            crearCampeonEnEquipo(input, equipoRojo, topeRojo);
            topeRojo++;
        }
        else if(EQUIPO_AZUL == equipoSeleccionado && topeAzul < MAX_TOPE)
        {
            crearCampeonEnEquipo(input, equipoAzul, topeAzul);
            topeAzul++;
        }
        else {System.out.println("\n=== EL EQUIPO SELECCIONADO ESTA LLENO ===");}
        return new int[]{topeRojo,topeAzul};
    }
    
    // Crea el campeon en el equipo seleccionado
    public static void crearCampeonEnEquipo(Scanner input, Campeon[] equipo, int tope)
    {
        final int MAX_OBJETOS = 3;
        final int NIVEL_INICIAL = 1;
        final int VIDA_MIN = 700;
        final int VIDA_MAX = 1000;
        final int DANO_MIN = 100;
        final int DANO_MAX = 150;
        final int HABILIDAD_MIN = 150;
        final int HABILIDAD_MAX = 200;
        final int MODO_PERSONALIZADO = 1;
        final int MODO_ALEATORIO = 2;

        int seleccionModo;
        int vida = 0;
        int danoBase = 0;
        int habilidadEspecial = 0;

        String[] nombreYRol = seleccionarCampeonDeTabla(input);
        String nombre = nombreYRol[0];
        String rol = nombreYRol[1];

        System.out.println("\n=== SELECCIONA EL MODO ===");
        System.out.println("1. Personalizado (Eliges las estadisticas de tu campeon)");
        System.out.println("2. Aleatorio (Tu campeon recibira estadisticas aleatorias)");
        seleccionModo = leerEnteroEnRango(input, MODO_PERSONALIZADO, MODO_ALEATORIO, "Selecciona un modo: ");
        switch (seleccionModo)
        {
            case MODO_PERSONALIZADO -> // Modo personalizado
            {
                System.out.println("\n=== HAS SELECCIONADO MODO PERSONALIZADO ===");
                vida = leerEnteroEnRango(input, VIDA_MIN, VIDA_MAX, "Introduce la vida (700-1000): ");
                danoBase = leerEnteroEnRango(input, DANO_MIN, DANO_MAX, "Introduce el dano base (100-150): ");
                habilidadEspecial = leerEnteroEnRango(input, HABILIDAD_MIN, HABILIDAD_MAX, "Introduce la habilidad especial (150-200): ");
            }
            case MODO_ALEATORIO -> // Modo aleatorio
            {
                System.out.println("\n=== HAS SELECCIONADO MODO ALEATORIO ===");
                vida = numeroAleatorioEnRango(VIDA_MIN, VIDA_MAX);
                danoBase = numeroAleatorioEnRango(DANO_MIN, DANO_MAX);
                habilidadEspecial = numeroAleatorioEnRango(HABILIDAD_MIN, HABILIDAD_MAX);
            }
        }

        equipo[tope] = new Campeon();
        equipo[tope].id = tope;
        equipo[tope].nombre = nombre;
        equipo[tope].rol = rol;
        equipo[tope].nivel = NIVEL_INICIAL;
        equipo[tope].vida = vida;
        equipo[tope].dañoBase = danoBase;
        equipo[tope].habilidadEspecial = habilidadEspecial;
        equipo[tope].cantidadObjetos = 0;
        equipo[tope].objetos = new Objeto[MAX_OBJETOS];

        System.out.println("\n=== CAMPEON CREADO CON EXITO ===");
        mostrarFichaCampeon(equipo[tope]);
    }
    
    // Muestra la tabla de campeones, valida la eleccion del usuario y devuelve {nombre, rol}
    public static String[] seleccionarCampeonDeTabla(Scanner input)
    {
        mostrarCampeonesDisponibles();

        String nombre = "";
        String rol = "";
        
        do
        {
            String campeonElegido = leerCadenaSinEspacios(input, "Cual va a ser tu campeon(nombre): ");

            switch (campeonElegido.toLowerCase())
            {
                case "ahri" -> { nombre = "Ahri"; rol = "Mago"; }
                case "zed" -> { nombre = "Zed"; rol = "Asesino"; }
                case "malphite" -> { nombre = "Malphite"; rol = "Tanque"; }
                case "thresh" -> { nombre = "Thresh"; rol = "Soporte"; }
                case "yasuo" -> { nombre = "Yasuo"; rol = "Luchador"; }
                case "lux" -> { nombre = "Lux"; rol = "Mago"; }
                case "akali" -> { nombre = "Akali"; rol = "Asesino"; }
                case "braum" -> { nombre = "Braum"; rol = "Soporte"; }
                case "ornn" -> { nombre = "Ornn"; rol = "Tanque"; }
                case "darius" -> { nombre = "Darius"; rol = "Luchador"; }
                default -> { System.out.println("ERROR: Ese campeon no existe."); }
            }
        } while (nombre.isEmpty());

        return new String[]{nombre, rol};
    }
    
    // --- Opción 2: Sube de nivel a un campeón seleccionado multiplicando sus stats por 1.2 ---
    public static void subirNivelCampeon(Scanner input, Campeon[] equipoRojo, Campeon[] equipoAzul, int topeRojo, int topeAzul)
    {
        imprimirCabecera("              SUBIR NIVEL CAMPEON                ");
        final int EQUIPO_ROJO = 1;
        final int EQUIPO_AZUL = 2;

        int equipoSeleccionado = opcionesSeleccionDeEquipos(input);

        if (equipoSeleccionado == EQUIPO_ROJO)
        {
            subirNivelEnEquipo(input, equipoRojo, topeRojo);
        }
        else if (equipoSeleccionado == EQUIPO_AZUL)
        {
            subirNivelEnEquipo(input, equipoAzul, topeAzul);
        }
    }
    
    // Valida que haya campeones y sube de nivel al campeon elegido del equipo
    public static void subirNivelEnEquipo(Scanner input, Campeon[] equipo, int tope)
    {
        final int NIVEL_MAXIMO = 3;

        if (tope <= 0)
        {
            System.out.println("\n=== NO HAY CAMPEONES EN ESTE EQUIPO ===");
            return;
        }

        int campeonElegido = opcionesSeleccionDeCampeon(input, equipo, tope);

        if (equipo[campeonElegido].nivel < NIVEL_MAXIMO)
        {
            multiplicarEstadisticas(equipo[campeonElegido]);
            System.out.println("\n=== LAS NUEVAS ESTADISTICAS DEL CAMPEON ===");
            mostrarFichaCampeon(equipo[campeonElegido]);
        }
        else
        {
            System.out.println("\n=== " + equipo[campeonElegido].nombre + " YA ESTA EN EL NIVEL MAXIMO ===");
        }
    }
    
    // Multiplica por 1.2 los atributos de vida, dano base y habilidad especial de un campeon
    public static void multiplicarEstadisticas(Campeon campeon)
    {
        final double MULTIPLICADOR_NIVEL = 1.2;

        campeon.vida = (int) (campeon.vida * MULTIPLICADOR_NIVEL);
        campeon.dañoBase = (int) (campeon.dañoBase * MULTIPLICADOR_NIVEL);
        campeon.habilidadEspecial = (int) (campeon.habilidadEspecial * MULTIPLICADOR_NIVEL);
        campeon.nivel++;
    }
    
    // --- Opción 3: Permite editar los atributos de un campeón existente sin restricciones de rango ---
    public static void modificarCampeon(Scanner input, Campeon[] equipoRojo, Campeon[] equipoAzul, int topeRojo, int topeAzul)
    {
        imprimirCabecera("               MODIFICAR CAMPEON                 ");
        
        final int EQUIPO_ROJO = 1;
        final int EQUIPO_AZUL = 2;

        int equipoSeleccionado = opcionesSeleccionDeEquipos(input);

        if (equipoSeleccionado == EQUIPO_ROJO)
        {
            modificarEnEquipo(input, equipoRojo, topeRojo);
        }
        else if (equipoSeleccionado == EQUIPO_AZUL)
        {
            modificarEnEquipo(input, equipoAzul, topeAzul);
        }
    }
    
    // Valida que haya campeones en el equipo y modifica los atributos del campeón elegido
    public static void modificarEnEquipo(Scanner input, Campeon[] equipo, int tope)
    {
        final int MIN_VIDA = 1;
        final int MIN_ESTADISTICA = 0;
        final int MAX_SIN_LIMITE = Integer.MAX_VALUE;
        
        if (tope <= 0)
        {
            System.out.println("\n=== NO HAY CAMPEONES EN ESTE EQUIPO ===");
            return;
        }

        int campeonElegido = opcionesSeleccionDeCampeon(input, equipo, tope);

        equipo[campeonElegido].nombre = leerCadenaSinEspacios(input, "Cual es el nuevo nombre de tu campeon: ");
        equipo[campeonElegido].rol = leerCadenaSinEspacios(input, "Cual es el nuevo rol de tu campeon: ");
        equipo[campeonElegido].vida = leerEnteroEnRango(input, MIN_VIDA, MAX_SIN_LIMITE, "Cual es la nueva vida de tu campeon: ");
        equipo[campeonElegido].dañoBase = leerEnteroEnRango(input, MIN_ESTADISTICA, MAX_SIN_LIMITE, "Cual es el nuevo dano base de tu campeon: ");
        equipo[campeonElegido].habilidadEspecial = leerEnteroEnRango(input, MIN_ESTADISTICA, MAX_SIN_LIMITE, "Cual es la nueva habilidad especial de tu campeon: ");
        
        System.out.println("\n=== CAMPEON MODIFICADO CON EXITO ===");
        mostrarFichaCampeon(equipo[campeonElegido]);
    }
    
    // --- Opción 4: Busca un campeón por nombre dentro de un equipo y muestra su posición y datos ---
    public static void buscarCampeon(Scanner input, Campeon[] equipoRojo, Campeon[] equipoAzul, int topeRojo, int topeAzul)
    {
        imprimirCabecera("                 BUSCAR CAMPEON                  ");
        final int EQUIPO_ROJO = 1;
        final int EQUIPO_AZUL = 2;

        int equipoSeleccionado = opcionesSeleccionDeEquipos(input);

        if (equipoSeleccionado == EQUIPO_ROJO)
        {
            buscarEnEquipo(input, equipoRojo, topeRojo);
        }
        else if (equipoSeleccionado == EQUIPO_AZUL)
        {
            buscarEnEquipo(input, equipoAzul, topeAzul);
        }
    }
    
    // Busca un campeón por nombre dentro del equipo y muestra su posición y ficha
    public static void buscarEnEquipo(Scanner input, Campeon[] equipo, int tope)
    {
        if (tope <= 0)
        {
            System.out.println("\n=== NO HAY CAMPEONES EN ESTE EQUIPO ===");
            return;
        }

        String campeonElegido = leerCadenaSinEspacios(input,"Que campeon estas buscando: ");
        boolean encontrado = false;
        for(int i=0;i<tope;i++)
        {
            if(equipo[i].nombre.toLowerCase().contains(campeonElegido.toLowerCase()))
            {
                System.out.println("\n=== CAMPEON ENCONTRADO EN LA POSICION " + (i + 1) + " (INDICE " + i + ") ===");
                mostrarFichaCampeon(equipo[i]);
                encontrado=true;
            }
        }
        if (!encontrado)
        {
            System.out.println("\n=== NO SE HA ENCONTRADO NINGUN CAMPEON CON ESE NOMBRE ===");
        }
    }
    
    // --- Opción 5: Elimina a un campeón seleccionado de su equipo ---
    public static int[] eliminarCampeon(Scanner input, Campeon[] equipoRojo, Campeon[] equipoAzul, int topeRojo, int topeAzul)
    {
        imprimirCabecera("                ELIMINAR CAMPEON                 ");
        final int EQUIPO_ROJO = 1;
        final int EQUIPO_AZUL = 2;

        int equipoSeleccionado = opcionesSeleccionDeEquipos(input);

        if (equipoSeleccionado == EQUIPO_ROJO)
        {
            return new int[]{eliminarEnEquipo(input, equipoRojo, topeRojo),topeAzul};
        }
        else if (equipoSeleccionado == EQUIPO_AZUL)
        {
            return new int[]{topeRojo,eliminarEnEquipo(input, equipoAzul, topeAzul)};
        }
        return new int[]{topeRojo,topeAzul};
    }
    
    // Valida que haya campeones, borra el elegido compactando el array, reasigna su ID
    public static int eliminarEnEquipo(Scanner input, Campeon[] equipo, int tope)
    {
        if (tope <= 0)
        {
            System.out.println("\n=== NO HAY CAMPEONES EN ESTE EQUIPO ===");
            return tope;
        }

        int indiceBorrar = opcionesSeleccionDeCampeon(input, equipo, tope);
        System.out.println("Has borrado al Campeon "+equipo[indiceBorrar].nombre);
        equipo[indiceBorrar] = equipo[tope - 1];
        equipo[tope - 1] = null;
        if (equipo[indiceBorrar] != null)
        {
            equipo[indiceBorrar].id = indiceBorrar;
            System.out.println("y ha ocupado su lugar el Campeon " + equipo[indiceBorrar].nombre + " (nuevo ID: " + equipo[indiceBorrar].id + ")");
        }    
        return tope - 1;
    }
    
    // Apartado 6. Equipar objeto
    public static void equiparObjeto(Scanner input, Campeon[] equipoRojo, Campeon[] equipoAzul, int topeRojo, int topeAzul) {
        imprimirCabecera("Equipar objeto");

        int elegido = opcionesSeleccionDeEquipos(input);
        Campeon[] equipo = equipoRojo;
        int tope = topeRojo;

        if (elegido == 2) {
            equipo = equipoAzul;
            tope = topeAzul;
        }

        if (tope == 0) {
            System.out.println("No hay campeones en este equipo.");
            return;
        }

        int posicionCampeon = opcionesSeleccionDeCampeon(input, equipo, tope);
        Campeon campeon = equipo[posicionCampeon];

        if (campeon.cantidadObjetos >= campeon.objetos.length) {
            System.out.println("El campeon ya tiene tres objetos.");
            return;
        }

        Objeto objeto = new Objeto();
        do {
            System.out.print("Nombre del objeto: ");
            objeto.nombre = input.nextLine().trim();
        } while (objeto.nombre.isEmpty());

        int tirada = numeroAleatorioEnRango(1, 100);
        objeto.dañoBase = 50;

        if (tirada <= 15) {
            objeto.calidad = "Horrible";
            objeto.dañoBase -= 20;
        }
        else if (tirada <= 35) {
            objeto.calidad = "Mala";
            objeto.dañoBase -= 10;
        }
        else if (tirada <= 65) {
            objeto.calidad = "Normal";
        }
        else if (tirada <= 85) {
            objeto.calidad = "Buena";
            objeto.dañoBase += 10;
        }
        else {
            objeto.calidad = "Extraordinaria";
            objeto.dañoBase += 20;
        }

        // Coloca el objeto por orden alfabetico
        int posicion = campeon.cantidadObjetos;
        while (posicion > 0 && campeon.objetos[posicion - 1].nombre.compareToIgnoreCase(objeto.nombre) > 0) {
            campeon.objetos[posicion] = campeon.objetos[posicion - 1];
            posicion--;
        }

        campeon.objetos[posicion] = objeto;
        campeon.cantidadObjetos++;
        System.out.println("Objeto equipado: " + objeto.nombre + " | " + objeto.calidad);
    }

    // --- Opción 7: Elimina un objeto equipado de un campeón indicando equipo, ID y nombre del objeto ---
    public static void eliminarObjeto(Scanner input) {
        imprimirCabecera("                ELIMINAR OBJETO                  ");
    }

    // --- Opción 8: Muestra por pantalla todos los campeones y objetos de los equipos Rojo y Azul ---
    public static void mostrarEquipos(Scanner input) {
        imprimirCabecera("                MOSTRAR EQUIPOS                  ");
    }

    // --- Opción 9: Ejecuta el combate por turnos entre ambos equipos hasta que uno se quede sin campeones ---
    public static void empezarCombate(Scanner input) {
        imprimirCabecera("                EMPEZAR COMBATE                  ");
    }

    // --- Opción 10: Vacía por completo ambos equipos eliminando campeones y objetos ---
    public static int [] reiniciarEquipos(Scanner input, Campeon[] equipoRojo, Campeon[] equipoAzul, int topeRojo, int topeAzul) {
        imprimirCabecera("               REINICIAR EQUIPOS                 ");
        final int EQUIPO_ROJO = 1;
        final int EQUIPO_AZUL = 2;
        int [] topes = new int [2];
        int equipoSeleccionado = opcionesSeleccionDeEquipos(input);

        if (equipoSeleccionado == EQUIPO_ROJO)
        {
            for(int i=0;i<topeRojo;i++){
                equipoRojo [i] = null;
            }
            topeRojo=0;
            System.out.println("HAS ELIMINADO EL EQUIPO ROJO");
            topes [0]=topeRojo;            
        }
        else if (equipoSeleccionado == EQUIPO_AZUL)
        {
            for(int i=0;i<topeAzul;i++){
                equipoAzul [i] = null;
            }
            topeAzul=0;
            System.out.println("HAS ELIMINADO EL EQUIPO AZUL");
            topes [1]=topeAzul;
        }
        
        return topes;
    }

    // --- Opción 11: Guarda los datos de ambos equipos en los ficheros binarios equipo_rojo.dat y equipo_azul.dat ---
    public static void guardarEquiposBinario(Scanner  input, Campeon[] equipoRojo, Campeon[] equipoAzul) {
        imprimirCabecera("          GUARDAR EQUIPOS EN BINARIO             ");
        final int EQUIPO_ROJO = 1;
        final int EQUIPO_AZUL = 2;

        int equipoSeleccionado = opcionesSeleccionDeEquipos(input);

        if (equipoSeleccionado == EQUIPO_ROJO)
        {            
            try{
                FileOutputStream out = new FileOutputStream("equipo_rojo.dat");
                ObjectOutputStream so = new ObjectOutputStream(out);
                    for(int i=0;i<equipoRojo.length;i++){
                        so.writeObject(equipoRojo[i]);
                    }
                so.close();
            
            } catch (IOException exc){
                System.out.println("Alguna excepcion");                      
            }
            System.out.println("Equipo Rojo guardado correctamente");
        }
        else if (equipoSeleccionado == EQUIPO_AZUL)
        {
            try{
                FileOutputStream out = new FileOutputStream("equipo_azul.dat");
                ObjectOutputStream so = new ObjectOutputStream(out);
                    for(int i=0;i<equipoAzul.length;i++){
                        so.writeObject(equipoAzul[i]);
                    }
                so.close();
            
            } catch (IOException exc){
                System.out.println("Alguna excepcion");                      
            }
            System.out.println("Equipo Azul guardado correctamente");
        }
    }
    
    // --- Opción 12: Carga los datos de ambos equipos desde equipo_rojo.dat y equipo_azul.dat ---
    public static int [] cargarEquiposBinario(Scanner input, Campeon[] equipoRojo, Campeon[] equipoAzul, int topeRojo, int topeAzul)
    {
        imprimirCabecera("          CARGAR EQUIPOS DESDE BINARIO           ");
        final int EQUIPO_ROJO = 1;
        final int EQUIPO_AZUL = 2;
        int [] topes = {topeRojo, topeAzul};
        int equipoSeleccionado = opcionesSeleccionDeEquipos(input);

        if (equipoSeleccionado == EQUIPO_ROJO)
        {
            try{
                FileInputStream in = new FileInputStream("equipo_rojo.dat");
                ObjectInputStream rea = new ObjectInputStream(in);
                Campeon c;                
                int nuevoTopeRojo = 0;
                c = (Campeon) rea.readObject();                      
                   while(c != null && nuevoTopeRojo < equipoRojo.length){
                       equipoRojo[nuevoTopeRojo]=c;
                       nuevoTopeRojo++;
                       c = (Campeon) rea.readObject();
                   }
                   rea.close();
                   topes[0]=nuevoTopeRojo;
                   System.out.println("Equipo Rojo cargado correctamente");


            }catch (FileNotFoundException e){
                System.out.println("Fichero no encontrado");
            }catch (IOException exc){
                System.out.println("Fichero bien leido");
            }catch (ClassNotFoundException c){
                System.out.println("Error de casting");
            }
        }
        else if (equipoSeleccionado == EQUIPO_AZUL)
        {
            try{
                FileInputStream in = new FileInputStream("equipo_azul.dat");
                ObjectInputStream rea = new ObjectInputStream(in);
                Campeon
                        c;
                int nuevoTopeAzul = 0;
                c = (Campeon) rea.readObject();                      
                   while(c != null && nuevoTopeAzul < equipoAzul.length){
                       equipoAzul[nuevoTopeAzul]=c;
                       nuevoTopeAzul++;
                       c = (Campeon) rea.readObject();
                   }
                   rea.close();
                   topes[1]=nuevoTopeAzul;
                   System.out.println("Equipo Azul cargado correctamente");


            }catch (FileNotFoundException e){
                System.out.println("Fichero no encontrado");
            }catch (IOException exc){
                System.out.println("Fichero bien leido");
            }catch (ClassNotFoundException c){
                System.out.println("Error de casting");
            }
        }
        return topes;
    }

    // Apartado 13. Guardar los nombres de los dos equipos
    public static void guardarNombresTexto(Campeon[] equipoRojo, Campeon[] equipoAzul, int topeRojo, int topeAzul) {
        imprimirCabecera("Guardar nombres en texto");

        try (BufferedWriter archivo = new BufferedWriter(new FileWriter("nombres_campeones.txt"))) {
            for (int i = 0; i < topeRojo; i++) {
                archivo.write(equipoRojo[i].nombre);
                archivo.newLine();
            }

            for (int i = 0; i < topeAzul; i++) {
                archivo.write(equipoAzul[i].nombre);
                archivo.newLine();
            }
        }
        catch (IOException e) {
            System.out.println("Error al guardar los nombres.");
            return;
        }

        System.out.println("Nombres guardados.");
    }

    // --- Opción 14: Lee y muestra por consola los nombres almacenados en nombres_campeones.txt ---
    public static void mostrarNombresTexto(Scanner input) {
        imprimirCabecera("          MOSTRAR NOMBRES DESDE TEXTO            ");
    }
}