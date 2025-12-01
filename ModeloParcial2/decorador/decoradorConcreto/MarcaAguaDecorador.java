package decorador.decoradorConcreto;
import decorador.ReporteDecorador;
import factory.reporte.Reporte;

public class MarcaAguaDecorador extends ReporteDecorador {

    public MarcaAguaDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return reporte.generarContenido() +
                "\n[M A R C A  D E  A G U A]";
    }
}
