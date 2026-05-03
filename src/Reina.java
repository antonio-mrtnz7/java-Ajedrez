
public class Reina extends Pieza {

    public Reina(TiposColor color) {
        super(color);
    }

    @Override
    public boolean validarMovimiento(int filaOrigen, int columnaOrigen,
                                     int filaDestino, int columnaDestino) {
        int difFila    = Math.abs(filaDestino - filaOrigen);
        int difColumna = Math.abs(columnaDestino - columnaOrigen);


        if (difFila == 0 && difColumna == 0) return false;


        boolean esRecta = (filaOrigen == filaDestino || columnaOrigen == columnaDestino);


        boolean esDiagonal = (difFila == difColumna);

        return esRecta || esDiagonal;
    }

    @Override
    public String obtenerRepresentacion() {
        return (getColor() == TiposColor.BLANCO) ? "♕" : "♛";
    }

    @Override
    protected int getPrioridad() {
        return 2;
    }
}
