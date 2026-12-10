import java.util.Scanner;

/*
 * Autor: Xavier Alexander Pozo Guevara
 * Fecha: 20/10/2026
 * Actividad: M1S7 - Refactorizacion de codigo fuente mediante metodos modulares
 * Archivo: BodegaDespues.java
 *
 * Declaracion de uso de IA:
 * - Herramienta utilizada: Gemini (Google)
 * - Prompt utilizado: "Ayudame a revisar la extraccion de metodos static, constantes static final y
 * comentarios Javadoc en mi programa de bodega manteniendo las mismas salidas."
 * - Justificacion de uso: Se empleo como apoyo para verificar la modularidad, revisar firmas de metodos
 * y validar que las salidas coincidan con la version anterior.
 * - Verificacion: Se compilo y ejecuto en IntelliJ IDEA aplicando los 5 casos de prueba de regresion
 * (CP-01 a CP-05) y comparando resultados con BodegaAntes.java.
 */
public class BodegaDespues {

    // Constantes que reemplazan los numeros magicos del programa original
    private static final int CAPACIDAD_MAXIMA = 20;
    private static final int STOCK_MINIMO_ALERTA = 5;
    private static final int NO_ENCONTRADO = -1;
    private static final int ERROR_LECTURA = Integer.MIN_VALUE;

    private static final int OPCION_LISTAR = 1;
    private static final int OPCION_INGRESAR = 2;
    private static final int OPCION_DESPACHAR = 3;
    private static final int OPCION_ALERTAS = 4;
    private static final int OPCION_SALIR = 5;

    /**
     * Metodo principal que coordina el ciclo del menu y delega cada operacion a su metodo modular.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] codigos = new String[CAPACIDAD_MAXIMA];
        String[] nombres = new String[CAPACIDAD_MAXIMA];
        int[] stocks = new int[CAPACIDAD_MAXIMA];
        int total = 3;

        // Carga inicial de bienes donados en la bodega
        codigos[0] = "A01";
        nombres[0] = "Arroz (kg)";
        stocks[0] = 12;

        codigos[1] = "A02";
        nombres[1] = "Leche en polvo";
        stocks[1] = 4;

        codigos[2] = "A03";
        nombres[2] = "Aceite vegetal (L)";
        stocks[2] = 8;

        int opcion = 0;

        while (opcion != OPCION_SALIR) {
            mostrarMenu();
            opcion = leerEnteroValidado(sc, "Seleccione una opcion: ");

            if (opcion == ERROR_LECTURA) {
                opcion = 0;
                continue;
            }

            switch (opcion) {
                case OPCION_LISTAR:
                    listarInventario(codigos, nombres, stocks, total);
                    break;
                case OPCION_INGRESAR:
                    total = ingresarDonacion(sc, codigos, nombres, stocks, total);
                    break;
                case OPCION_DESPACHAR:
                    despacharAyuda(sc, codigos, nombres, stocks, total);
                    break;
                case OPCION_ALERTAS:
                    generarAlertasStock(codigos, nombres, stocks, total);
                    break;
                case OPCION_SALIR:
                    System.out.println("Saliendo del sistema de bodega...");
                    break;
                default:
                    System.out.println("Opcion no valida. Intente del 1 al 5.");
                    break;
            }
        }

        sc.close();
    }

    /**
     * Muestra en consola el menu principal de opciones de la bodega.
     */
    public static void mostrarMenu() {
        System.out.println("\n=== BODEGA CENTRO UNA FAMILIA DE FAMILIAS ===");
        System.out.println("1. Listar inventario");
        System.out.println("2. Ingresar donacion");
        System.out.println("3. Despachar ayuda");
        System.out.println("4. Generar alertas de stock bajo");
        System.out.println("5. Salir");
    }

    /**
     * Solicita y lee un numero entero desde consola validando que la entrada sea numerica.
     *
     * @param sc      objeto Scanner para leer la entrada del usuario
     * @param mensaje texto que se imprime antes de leer el numero
     * @return el entero ingresado o ERROR_LECTURA si el usuario escribio un valor no numerico
     */
    public static int leerEnteroValidado(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        if (sc.hasNextInt()) {
            int valor = sc.nextInt();
            sc.nextLine();
            return valor;
        } else {
            System.out.println("Error: debe ingresar un numero entero.");
            sc.nextLine();
            return ERROR_LECTURA;
        }
    }

    /**
     * Busca la posicion de un producto en el arreglo de codigos.
     *
     * @param codigos       arreglo con los codigos de los productos
     * @param total         cantidad actual de productos registrados
     * @param codigoBuscado codigo del producto que se desea localizar
     * @return indice del producto si existe, o NO_ENCONTRADO (-1) si no esta registrado
     */
    public static int buscarProducto(String[] codigos, int total, String codigoBuscado) {
        for (int i = 0; i < total; i++) {
            if (codigos[i].equals(codigoBuscado)) {
                return i;
            }
        }
        return NO_ENCONTRADO;
    }

    /**
     * Imprime en consola el listado completo de productos almacenados en bodega.
     *
     * @param codigos arreglo de codigos de productos
     * @param nombres arreglo de nombres de productos
     * @param stocks  arreglo de cantidades disponibles
     * @param total   cantidad actual de productos registrados
     */
    public static void listarInventario(String[] codigos, String[] nombres, int[] stocks, int total) {
        System.out.println("\n--- INVENTARIO ACTUAL ---");
        if (total == 0) {
            System.out.println("No hay productos registrados.");
        } else {
            for (int i = 0; i < total; i++) {
                System.out.println(codigos[i] + " | " + nombres[i] + " | Stock: " + stocks[i]);
            }
        }
    }

    /**
     * Registra una donacion sumando stock a un producto existente o agregando uno nuevo.
     *
     * @param sc      objeto Scanner para lectura de datos
     * @param codigos arreglo de codigos de productos
     * @param nombres arreglo de nombres de productos
     * @param stocks  arreglo de cantidades disponibles
     * @param total   cantidad actual de productos registrados
     * @return el nuevo total de productos registrados en bodega
     */
    public static int ingresarDonacion(Scanner sc, String[] codigos, String[] nombres, int[] stocks, int total) {
        System.out.print("Ingrese el codigo del producto: ");
        String codigo = sc.nextLine().trim().toUpperCase();
        int posicion = buscarProducto(codigos, total, codigo);

        int cantidad = leerEnteroValidado(sc, "Ingrese la cantidad a sumar: ");
        if (cantidad == ERROR_LECTURA) {
            return total;
        }

        if (cantidad <= 0) {
            System.out.println("Error: la cantidad debe ser mayor que cero.");
        } else if (posicion != NO_ENCONTRADO) {
            stocks[posicion] = stocks[posicion] + cantidad;
            System.out.println("Stock actualizado. Nuevo stock de " + nombres[posicion] + ": " + stocks[posicion]);
        } else {
            if (total < CAPACIDAD_MAXIMA) {
                System.out.print("Producto nuevo. Ingrese el nombre: ");
                String nombreNuevo = sc.nextLine().trim();
                codigos[total] = codigo;
                nombres[total] = nombreNuevo;
                stocks[total] = cantidad;
                total++;
                System.out.println("Producto registrado correctamente.");
            } else {
                System.out.println("Error: la bodega alcanzo su capacidad maxima.");
            }
        }
        return total;
    }

    /**
     * Despacha una cantidad solicitada de un producto si existe stock suficiente.
     *
     * @param sc      objeto Scanner para lectura de datos
     * @param codigos arreglo de codigos de productos
     * @param nombres arreglo de nombres de productos
     * @param stocks  arreglo de cantidades disponibles
     * @param total   cantidad actual de productos registrados
     * @return true si el despacho se realizo con exito, false en caso contrario
     */
    public static boolean despacharAyuda(Scanner sc, String[] codigos, String[] nombres, int[] stocks, int total) {
        System.out.print("Ingrese el codigo del producto a despachar: ");
        String codigo = sc.nextLine().trim().toUpperCase();
        int posicion = buscarProducto(codigos, total, codigo);

        if (posicion == NO_ENCONTRADO) {
            System.out.println("Error: producto no encontrado.");
            return false;
        }

        int cantidad = leerEnteroValidado(sc, "Ingrese la cantidad a despachar: ");
        if (cantidad == ERROR_LECTURA) {
            return false;
        }

        if (cantidad <= 0) {
            System.out.println("Error: la cantidad debe ser mayor que cero.");
            return false;
        } else if (cantidad > stocks[posicion]) {
            System.out.println("Error: stock insuficiente. Disponible: " + stocks[posicion]);
            return false;
        } else {
            stocks[posicion] = stocks[posicion] - cantidad;
            System.out.println("Despacho realizado. Stock restante de " + nombres[posicion] + ": " + stocks[posicion]);
            if (stocks[posicion] <= STOCK_MINIMO_ALERTA) {
                System.out.println("Aviso: el producto quedo con stock bajo.");
            }
            return true;
        }
    }

    /**
     * Recorre el inventario y muestra alertas para los productos con stock menor o igual al minimo.
     *
     * @param codigos arreglo de codigos de productos
     * @param nombres arreglo de nombres de productos
     * @param stocks  arreglo de cantidades disponibles
     * @param total   cantidad actual de productos registrados
     * @return cantidad total de productos que se encuentran en alerta de stock bajo
     */
    public static int generarAlertasStock(String[] codigos, String[] nombres, int[] stocks, int total) {
        System.out.println("\n--- ALERTAS DE STOCK BAJO (<= " + STOCK_MINIMO_ALERTA + ") ---");
        int alertas = 0;
        for (int i = 0; i < total; i++) {
            if (stocks[i] <= STOCK_MINIMO_ALERTA) {
                System.out.println("ALERTA -> " + codigos[i] + " | " + nombres[i] + " | Stock: " + stocks[i]);
                alertas++;
            }
        }
        if (alertas == 0) {
            System.out.println("No existen productos con stock bajo.");
        } else {
            System.out.println("Total de productos en alerta: " + alertas);
        }
        return alertas;
    }
}
