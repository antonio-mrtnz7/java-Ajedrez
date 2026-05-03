
public class Peon extends Pieza {

    private boolean primerMovimiento; // true si aún no se ha movido

    public Peon(TiposColor color) {
        super(color);
        this.primerMovimiento = true;
    }

    public boolean isPrimerMovimiento() {
        return primerMovimiento;
    }

    public void setPrimerMovimiento(boolean primerMovimiento) {
        this.primerMovimiento = primerMovimiento;
    }

    @Override
    public boolean validarMovimiento(int filaOrigen, int columnaOrigen,
                                     int filaDestino, int columnaDestino) {
        // Dirección de avance según color
        int direccion = (getColor() == TiposColor.BLANCO) ? 1 : -1;

        int difFila    = filaDestino - filaOrigen;       // con signo
        int difColumna = Math.abs(columnaDestino - columnaOrigen);


        if (difFila == direccion && difColumna == 0) {
            return true;
        }


        if (primerMovimiento && difFila == 2 * direccion && difColumna == 0) {
            return true;
        }


        if (difFila == direccion && difColumna == 1) {
            return true;
        }

        return false;
    }

    @Override
    public String obtenerRepresentacion() {
        return (getColor() == TiposColor.BLANCO) ? "♙" : "♟";
    }

    @Override
    protected int getPrioridad() {
        return 6;
    }
}