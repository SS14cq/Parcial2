package factory.reporte;

public class ReporteExcel implements Reporte{
    @Override
    public String generarContenido() {
        return "Contenido en formato Excel";
    }
}
