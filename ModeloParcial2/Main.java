import decorador.decoradorConcreto.EncabezadoDecorador;
import decorador.decoradorConcreto.MarcaAguaDecorador;
import decorador.decoradorConcreto.PieConFechaDecorator;
import factory.reporte.Reporte;
import singleton.ConfiguracionSistema;
import factory.ReporteFactory;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ReporteFactory factory = new ReporteFactory();
        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();

        // CONFIGURACIÓN INICIAL DEL SISTEMA
        config.setDirectorioSalida("C:/reportes/");
        config.setFormatoPorDefecto("PDF");
        config.setMostrarMarcaAgua(true);

        Reporte reporte = null;
        int opcion;

        do {
            System.out.println("\n    MENÚ PRINCIPAL    ");
            System.out.println("1. Crear reporte");
            System.out.println("2. Decorar reporte");
            System.out.println("3. Mostrar reporte");
            System.out.println("4. Ver configuración del sistema (Singleton)");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1 -> {
                    System.out.println("\n--- TIPOS DE REPORTE ---");
                    System.out.println("1. PDF");
                    System.out.println("2. EXCEL");
                    System.out.println("3. HTML");
                    System.out.println("4. Usar formato por defecto (" + config.getFormatoPorDefecto() + ")");
                    System.out.print("Opción: ");
                    int tipo = sc.nextInt();
                    sc.nextLine();

                    String formato = switch (tipo) {
                        case 1 -> "PDF";
                        case 2 -> "EXCEL";
                        case 3 -> "HTML";
                        case 4 -> config.getFormatoPorDefecto();
                        default -> null;
                    };

                    if (formato == null) {
                        System.out.println("Opción inválida.");
                    } else {
                        reporte = factory.crearReporte(formato);
                        System.out.println("Reporte creado: " + formato);
                    }
                }

                case 2 -> {
                    if (reporte == null) {
                        System.out.println("Primero debe crear un reporte.");
                        break;
                    }

                    int opcionDeco;

                    do {
                        System.out.println("\n--- MENÚ DE DECORADORES ---");
                        System.out.println("\nEscoja una o varias opciones de decoración, al terminar seleccione la opción 5:");
                        System.out.println("1. Encabezado");
                        System.out.println("2. Marca de agua");
                        System.out.println("3. Pie con fecha");
                        System.out.println("4. Aplicar marca de agua automática (Singleton)");
                        System.out.println("5. Volver");
                        System.out.print("Opción: ");
                        opcionDeco = sc.nextInt();
                        sc.nextLine(); // limpiar

                        switch (opcionDeco) {

                            case 1 -> {
                                System.out.print("Texto del encabezado: ");
                                String txt = sc.nextLine();
                                reporte = new EncabezadoDecorador(reporte, txt);
                                System.out.println("Encabezado agregado.");
                            }

                            case 2 -> {
                                reporte = new MarcaAguaDecorador(reporte);
                                System.out.println("Marca de agua agregada.");
                            }

                            case 3 -> {
                                reporte = new PieConFechaDecorator(reporte);
                                System.out.println("Pie con fecha agregado.");
                            }

                            case 4 -> {
                                if (config.isMostrarMarcaAgua()) {
                                    reporte = new MarcaAguaDecorador(reporte);
                                    System.out.println("Marca de agua agregada automáticamente por configuración.");
                                } else {
                                    System.out.println("Marca de agua global está desactivada en configuración.");
                                }
                            }

                            case 5 -> System.out.println("Volviendo al menú principal...");

                            default -> System.out.println("Opción inválida.");
                        }

                    } while (opcionDeco != 5); // repetir hasta que el usuario decida volver
                }


                case 3 -> {
                    if (reporte == null) {
                        System.out.println("No hay reporte creado.");
                    } else {
                        System.out.println("\n    REPORTE    ");
                        System.out.println(reporte.generarContenido());
                        System.out.println("___________________");
                    }
                }

                case 4 -> {
                    System.out.println("\n    CONFIGURACIÓN DEL SISTEMA (Singleton)     ");
                    System.out.println("Directorio de salida: " + config.getDirectorioSalida());
                    System.out.println("Formato por defecto: " + config.getFormatoPorDefecto());
                    System.out.println("Marca de agua global: " + config.isMostrarMarcaAgua());
                    System.out.println("____________________________________________________");
                }

                case 5 -> System.out.println("Saliendo...");

                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}
