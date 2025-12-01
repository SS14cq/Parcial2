package decorador.decoradorConcreto;
import decorador.ReporteDecorador;
import factory.reporte.Reporte;

import java.time.LocalDate;

public class PieConFechaDecorator extends ReporteDecorador {

    public PieConFechaDecorator(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return reporte.generarContenido() +
                "\nFecha de generación: " + LocalDate.now();
    }
}


