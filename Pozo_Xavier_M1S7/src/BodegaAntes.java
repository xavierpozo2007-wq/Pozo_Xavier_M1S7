import java.util.Scanner;

/*
 * Autor: Xavier Alexander Pozo Guevara
 * Fecha: 20/10/2026
 * Actividad: M1S7 - Refactorizacion de codigo fuente mediante metodos modulares
 * Archivo: BodegaAntes.java
 *
 * Declaracion de uso de IA:
 * - Herramienta utilizada: Gemini (Google)
 * - Prompt utilizado: "Ayudame a revisar la estructura base del programa de bodega con arreglos paralelos
 * y switch para compararlo antes y despues de refactorizar."
 * - Justificacion de uso: Se empleo como apoyo para ordenar el codigo base de la unidad anterior y
 * verificar casos de prueba antes de extraer metodos.
 * - Verificacion: Se compilo y ejecuto en IntelliJ IDEA comprobando manualmente cada opcion del menu y
 * las salidas en consola.
 */
public class BodegaAntes {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Arreglos paralelos para el inventario del Centro "Una Familia de Familias"
        String[] codigos = new String[20];
        String[] nombres = new String[20];
        int[] stocks = new int[20];
        int total = 3;

        // Datos iniciales de bodega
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

        while (opcion != 5) {
            System.out.println("\n=== BODEGA CENTRO UNA FAMILIA DE FAMILIAS ===");
            System.out.println("1. Listar inventario");
            System.out.println("2. Ingresar donacion");
            System.out.println("3. Despachar ayuda");
            System.out.println("4. Generar alertas de stock bajo");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Error: debe ingresar un numero entero.");
                sc.nextLine();
                opcion = 0;
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.println("\n--- INVENTARIO ACTUAL ---");
                    if (total == 0) {
                        System.out.println("No hay productos registrados.");
                    } else {
                        for (int i = 0; i < total; i++) {
                            System.out.println(codigos[i] + " | " + nombres[i] + " | Stock: " + stocks[i]);
                        }
                    }
                    break;

                case 2:
                    System.out.print("Ingrese el codigo del producto: ");
                    String codIng = sc.nextLine().trim().toUpperCase();

                    int posIng = -1;
                    for (int i = 0; i < total; i++) {
                        if (codigos[i].equals(codIng)) {
                            posIng = i;
                            break;
                        }
                    }

                    System.out.print("Ingrese la cantidad a sumar: ");
                    int cantIng;
                    if (sc.hasNextInt()) {
                        cantIng = sc.nextInt();
                        sc.nextLine();
                    } else {
                        System.out.println("Error: debe ingresar un numero entero.");
                        sc.nextLine();
                        break;
                    }

                    if (cantIng <= 0) {
                        System.out.println("Error: la cantidad debe ser mayor que cero.");
                    } else if (posIng != -1) {
                        stocks[posIng] = stocks[posIng] + cantIng;
                        System.out.println("Stock actualizado. Nuevo stock de " + nombres[posIng] + ": " + stocks[posIng]);
                    } else {
                        if (total < 20) {
                            System.out.print("Producto nuevo. Ingrese el nombre: ");
                            String nomNuevo = sc.nextLine().trim();
                            codigos[total] = codIng;
                            nombres[total] = nomNuevo;
                            stocks[total] = cantIng;
                            total++;
                            System.out.println("Producto registrado correctamente.");
                        } else {
                            System.out.println("Error: la bodega alcanzo su capacidad maxima.");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el codigo del producto a despachar: ");
                    String codDesp = sc.nextLine().trim().toUpperCase();

                    int posDesp = -1;
                    for (int i = 0; i < total; i++) {
                        if (codigos[i].equals(codDesp)) {
                            posDesp = i;
                            break;
                        }
                    }

                    if (posDesp == -1) {
                        System.out.println("Error: producto no encontrado.");
                        break;
                    }

                    System.out.print("Ingrese la cantidad a despachar: ");
                    int cantDesp;
                    if (sc.hasNextInt()) {
                        cantDesp = sc.nextInt();
                        sc.nextLine();
                    } else {
                        System.out.println("Error: debe ingresar un numero entero.");
                        sc.nextLine();
                        break;
                    }

                    if (cantDesp <= 0) {
                        System.out.println("Error: la cantidad debe ser mayor que cero.");
                    } else if (cantDesp > stocks[posDesp]) {
                        System.out.println("Error: stock insuficiente. Disponible: " + stocks[posDesp]);
                    } else {
                        stocks[posDesp] = stocks[posDesp] - cantDesp;
                        System.out.println("Despacho realizado. Stock restante de " + nombres[posDesp] + ": " + stocks[posDesp]);
                        if (stocks[posDesp] <= 5) {
                            System.out.println("Aviso: el producto quedo con stock bajo.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- ALERTAS DE STOCK BAJO (<= 5) ---");
                    int alertas = 0;
                    for (int i = 0; i < total; i++) {
                        if (stocks[i] <= 5) {
                            System.out.println("ALERTA -> " + codigos[i] + " | " + nombres[i] + " | Stock: " + stocks[i]);
                            alertas++;
                        }
                    }
                    if (alertas == 0) {
                        System.out.println("No existen productos con stock bajo.");
                    } else {
                        System.out.println("Total de productos en alerta: " + alertas);
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del sistema de bodega...");
                    break;

                default:
                    System.out.println("Opcion no valida. Intente del 1 al 5.");
                    break;
            }
        }

        sc.close();
    }
}
