package factory.reporte;

public class ReporteHTML implements Reporte{
    @Override
    public String generarContenido() {
        return "Contenido en formato HTML";
    }
}
