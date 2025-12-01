package decorador.decoradorConcreto;
import decorador.ReporteDecorador;
import factory.reporte.Reporte;

public class EncabezadoDecorador extends ReporteDecorador {

    private String encabezado;

    public EncabezadoDecorador(Reporte reporte, String encabezado) {
        super(reporte);
        this.encabezado = encabezado;
    }

    @Override
    public String generarContenido() {
        return "ENCABEZADO: " + encabezado + "\n" +
                reporte.generarContenido();
    }
}
