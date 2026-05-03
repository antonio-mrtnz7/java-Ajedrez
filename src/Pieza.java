
public abstract class Pieza implements Color, Comparable<Pieza> {

    private TiposColor color;

    // Constructor
    public Pieza(TiposColor color) {
        this.color = color;
    }


    @Override
    public void setColor(TiposColor color) {
        this.color = color;
    }

    @Override
    public TiposColor getColor() {
        return this.color;
    }




    public abstract boolean validarMovimiento(int filaOrigen, int columnaOrigen,
                                              int filaDestino, int columnaDestino);

    public abstract String obtenerRepresentacion();

    protected abstract int getPrioridad();


    @Override
    public String toString() {
        return obtenerRepresentacion() + " (" + color + ")";
    }

    @Override
    public int compareTo(Pieza otra) {

        int miColor    = (this.color == TiposColor.BLANCO) ? 0 : 1;
        int otroColor  = (otra.getColor() == TiposColor.BLANCO) ? 0 : 1;

        if (miColor != otroColor) {
            return miColor - otroColor;
        }


        return this.getPrioridad() - otra.getPrioridad();
    }
}