import java.util.Scanner;

/**
 * Clase principal del juego "Tu Propia Aventura".
 * Esqueleto para la Misión 1 (UD1-UD3).
 * VUESTRO TRABAJO es rellenar todos los TODO
 */
public class Juego {

    // --- NÚCLEO: Definición de Datos (FASE 1) ---
    // Esta parte os la damos HECHA. Es el "contrato" del núcleo.
    static Scanner teclado = new Scanner(System.in);

    private static String descripcionJuego = "Nuestro intrépida protagonista despierta en una sala, ha sido secuestrada por una malvada inteligencia artificial" +
            "\nllamada Anton IA. A sus pies, hay una pistola futurista con un papel pegado: 'Encuentra los tres pavo para salir'";

    // El mapa de habitaciones.
    // TODO: (Skin) ¡Rellenad esto con vuestras descripciones!
    private static String[] habitaciones = {
            "La habitación esta vacía, a excepción de un cubo desproporcionado a un lado, un paVo y una puerta a la derecha",
            "Una habitación ruinosa con un paVo, una puerta a la derecha y otra a la izquierda",
            "Una habitación con la salida a la derecha, pero solo podrás cruzar con los tres pavos, un paVo, una nota y una puerta a la izquierda",
            "¡Enhorabuena!, has llegado a la última habitación. Bermudo te aplaude y te aprueba el proyecto y te dice que 'eres un puto crack'." +
                    "\n Acto seguido te despiertas en tu cama, todo era un sueño, estás donde empezaste con una pistola de vórtices y una nota"

    };

    // Los objetos que hay en cada habitación.
    // TODO: (Skin) Rellenad esto con vuestros objetos
    private static String[][] objetosMapa = {
            {"pavo", "cubo"},           // Objetos en Habitación 0
            {null, "pavo"},           // Objetos en Habitación 1
            {"nota", "pavo"},      // Objetos en Habitación 2
    };

    // El inventario del jugador. Tamaño fijo.
    private static String[] inventario = new String[5];

    // Variable que guarda la posición actual del jugador
    private static int habitacionActual = 0; // Empezamos en la primera habitación

    /**
     * Aqui preparamos el código para que puedas guirar a la derecha
     * @return //devuelve un mensasje de la siguiente habitación y en caso de que tengas los pavos podrás salir por la derecha
     */
    private static boolean Derecha () {
        int salida = 0;
        for (int i = 0; i < inventario.length; i++) {
            if (inventario[i] != null) {
                if (inventario[i].equals("pavo")) {
                    salida++;
                }
            }
        }
        if (habitacionActual < 2 || salida == 3) {
            habitacionActual++;
            System.out.print("habitacion " + habitacionActual);
            if (habitacionActual == 3 && salida == 3) {
                System.out.println("\n"+habitaciones[habitacionActual]);
                return false;
            }
        } else {
            System.out.print("No hay salida");
        }
        return true;
    }

    /**
     *
     * Aquí preparamos el código para que puedas guirar a la izquierda.
     * Devuelve un mensasje de la siguiente habitación
     *
     */
    private static void Izquierda() {
        if (habitacionActual > 0) {
            habitacionActual--;
            System.out.print("habitación " + habitacionActual);
        } else {
            System.out.print("No hay salida");
        }
    }

    /**
     *
     * Aquí preparamos el código para que puedas coger un objeto y almacenarlo en el inventario.
     * Te indica los objetos que hay para que puedas escribir cuál quieres, en caso de que no haya nada te lo dice
     *
     */
    private static void Coger() {
        int nada = 0;
        System.out.println("en la habitación hay los siguientes objetos:");
        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
            if (objetosMapa[habitacionActual][i] != null) {
                System.out.println("-un " + objetosMapa[habitacionActual][i]);
            } else {
                nada++;
            }
        }
        if (nada < objetosMapa[habitacionActual].length) {
            System.out.print("\n> ");
            String coger = teclado.nextLine().toLowerCase();
            for (int j = 0; j < objetosMapa[habitacionActual].length; j++) {
                if (objetosMapa[habitacionActual][j] == null) {
                    continue;
                }
                if (objetosMapa[habitacionActual][j].equals(coger)) {
                    objetosMapa[habitacionActual][j] = null;
                    for (int k = 0; k < inventario.length; k++) {
                        if (inventario[k] == null) {
                            inventario[k] = coger;
                            System.out.print("cogiste el " + inventario[k]);
                            break;
                        }
                    }
                }
            }
        } else {
            System.out.print("- no hay nada");
        }
    }

    /**
     * Abres tu inventario para ver los objetos que tienes.
     * En caso de no haber nada te lo dice
     */
    private static void Inventario() {
        boolean vacio=true;
        for (int i = 0; i < inventario.length; i++) {
            if (inventario[i] != null) {
                System.out.print(inventario[i] + " ");
                vacio=false;
            }
        }
        if (vacio){
            System.out.print("no tienes nada");
        }
    }
    // --- FIN DE LA DEFINICIÓN DE DATOS ---


    public static void main(String[] args) {
        // Puedes utilizar la clase MiEntradaSalida, que viviría en el paquete io
        Scanner scanner = new Scanner(System.in);
        boolean jugando = true;

        System.out.println("¡Bienvenido a 'TU PROPIA AVENTURA'!");
        System.out.println("------------------------------------------");

        // TODO 1a: Muestra la descripción general del juego
        System.out.println(descripcionJuego);
        // TODO 1b: Muestra la descripción de la primera habitación
        // Pista:
        System.out.print(habitaciones[0]);


        // TODO 2: Iniciar el bucle principal del juego (game loop)
        while (jugando) {

            // TODO 3: Leer el comando del usuario por teclado
            System.out.print("\n> ");
            String comando = teclado.nextLine().toLowerCase();
            switch (comando) {
                case "derecha":
                    jugando = Derecha();
                    break;
                case "izquierda":
                    Izquierda();
                    break;
                case "mirar":
                    System.out.println(habitaciones[habitacionActual]);
                    break;
                case "coger":
                    Coger();
                    break;
                case "inventario":
                    Inventario();
                    break;
                case "ayuda":
                    System.out.println("Los comandos son 'Salir' = salimos directamente, 'Ayuda' = nos muestra los comandos, 'Inventario' = te dice qué tienes en el inventario, 'Derecha' = giras a la derecha, " +
                            "\n'Izquierda' = giras a la izquierda, 'Mirar' = describe el objeto, 'Coger' = agarra el objeto");
                    break;
                case "salir":
                    jugando = false;
                    break;
                default:
                    System.out.println("Ese comando no sirve, escribe 'Ayuda' para ver las opciones");
            }
                    /*
            TODO 4: Crear un 'switch' o una estructura 'if-else if'
             para procesar el 'comando' del usuario.
             Debe gestionar como mínimo: "ayuda", "mirar", "inventario",
             "ir derecha", "ir izquierda", "coger [objeto]" y "salir".
             */


            }

            System.out.println("¡Gracias por jugar!");
            scanner.close();
        }

    /*
    (Opcional - Buenas Prácticas)
    Si el 'switch' se vuelve muy grande, podéis crear métodos privados
    para organizar el código, por ejemplo:
    private static void procesarComandoCoger(String comando) { ... }
    private static void mostrarInfoHabitacion() { ... }
    */
    }