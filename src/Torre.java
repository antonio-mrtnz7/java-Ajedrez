
public class Torre extends Pieza {

    public Torre(TiposColor color) {
        super(color);
    }

    @Override
    public boolean validarMovimiento(int filaOrigen, int columnaOrigen,
                                     int filaDestino, int columnaDestino) {
        // Sin movimiento
        if (filaOrigen == filaDestino && columnaOrigen == columnaDestino) return false;


        return filaOrigen == filaDestino || columnaOrigen == columnaDestino;
    }

    @Override
    public String obtenerRepresentacion() {
        return (getColor() == TiposColor.BLANCO) ? "♖" : "♜";
    }

    @Override
    protected int getPrioridad() {
        return 5;
    }
}
