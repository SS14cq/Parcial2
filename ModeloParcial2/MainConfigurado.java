import decorador.decoradorConcreto.EncabezadoDecorador;
import decorador.decoradorConcreto.MarcaAguaDecorador;
import decorador.decoradorConcreto.PieConFechaDecorator;
import factory.ReporteFactory;
import factory.reporte.Reporte;
import singleton.ConfiguracionSistema;

public class MainConfigurado {
    public static void main(String[] args) {

        // ============================
        // PUNTO 3 — SINGLETON
        // ============================

        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        config.directorioSalida = "/reportesFinal/";
        config.formatoPorDefecto = "pdf";
        config.mostrarMarcaAgua = true;

        System.out.println("=== Configuración del Sistema (Singleton) ===");
        System.out.println("Directorio salida: " + config.directorioSalida);
        System.out.println("Formato por defecto: " + config.formatoPorDefecto);
        System.out.println("¿Marca de agua?: " + config.mostrarMarcaAgua);


        // ============================
        // PUNTO 1 — FACTORY METHOD
        // ============================

        Reporte reporte = ReporteFactory.crearReporte(config.formatoPorDefecto);

        System.out.println("\n=== Reporte creado con Factory ===");
        System.out.println(reporte.generarContenido());


        // ============================
        // PUNTO 2 — DECORATOR
        // ============================

        Reporte reporteDecorado = new EncabezadoDecorador(
                                      new MarcaAguaDecorador(
                                          new PieConFechaDecorator(
                                              reporte)), null);

        System.out.println("\n=== Reporte Decorado (Decorator) ===");
        System.out.println(reporteDecorado.generarContenido());


        // ============================
        // VALIDACIÓN FINAL DEL SINGLETON
        // ============================

        ConfiguracionSistema otra = ConfiguracionSistema.getInstancia();

        System.out.println("\n¿Es la misma instancia de configuración?: " + (config == otra));
    }
}

