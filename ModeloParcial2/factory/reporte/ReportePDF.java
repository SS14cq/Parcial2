package factory.reporte;

public class ReportePDF implements Reporte{
    @Override
    public String generarContenido() {
        return "Contenido en formato PDF";
    }
}
