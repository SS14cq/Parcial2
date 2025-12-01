package decorador;

import factory.reporte.Reporte;

public abstract class ReporteDecorador implements Reporte {
    protected Reporte reporte;

    public ReporteDecorador(Reporte reporte) {
        this.reporte = reporte;
    }

    @Override
    public String generarContenido() {
        return reporte.generarContenido();
    }
}
