
public class Rey extends Pieza {

    public Rey(TiposColor color) {
        super(color);
    }

    @Override
    public boolean validarMovimiento(int filaOrigen, int columnaOrigen,
                                     int filaDestino, int columnaDestino) {
        int difFila    = Math.abs(filaDestino - filaOrigen);
        int difColumna = Math.abs(columnaDestino - columnaOrigen);

        return (difFila <= 1 && difColumna <= 1) && (difFila + difColumna > 0);
    }

    @Override
    public String obtenerRepresentacion() {
        return (getColor() == TiposColor.BLANCO) ? "♔" : "♚";
    }

    @Override
    protected int getPrioridad() {
        return 1;
    }
}