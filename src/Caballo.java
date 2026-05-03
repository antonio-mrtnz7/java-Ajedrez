
public class Caballo extends Pieza {

    public Caballo(TiposColor color) {
        super(color);
    }

    @Override
    public boolean validarMovimiento(int filaOrigen, int columnaOrigen,
                                     int filaDestino, int columnaDestino) {
        int difFila    = Math.abs(filaDestino - filaOrigen);
        int difColumna = Math.abs(columnaDestino - columnaOrigen);

        // Movimiento en L: (2,1) o (1,2)
        return (difFila == 2 && difColumna == 1) || (difFila == 1 && difColumna == 2);
    }

    @Override
    public String obtenerRepresentacion() {
        return (getColor() == TiposColor.BLANCO) ? "♘" : "♞";
    }

    @Override
    protected int getPrioridad() {
        return 4;
    }
}
