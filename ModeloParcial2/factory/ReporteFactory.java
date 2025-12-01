package factory;
import factory.reporte.Reporte;

public class ReporteFactory {
    public Reporte crearReporte(String tipoReporte) {

        Reporte reporte = null;

        if (tipoReporte.equalsIgnoreCase("PDF")) {
            reporte = new factory.reporte.ReportePDF();
        } else if (tipoReporte.equalsIgnoreCase("HTML")) {
            reporte = new factory.reporte.ReporteHTML();
        } else if (tipoReporte.equalsIgnoreCase("Excel")) {
            reporte = new factory.reporte.ReporteExcel();
        }
        return reporte;
    }
}
