public class Celda {

    private Jugador jugador; // jugador dueño de la pieza (null si vacía)
    private Pieza   pieza;   // pieza en esta celda (null si vacía)

    public Celda() {
        this.jugador = null;
        this.pieza   = null;
    }

    public Celda(Jugador jugador, Pieza pieza) {
        this.jugador = jugador;
        this.pieza   = pieza;
    }

    // --- Getters y setters ---

    public Jugador getJugador() {
        return jugador;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public Pieza getPieza() {
        return pieza;
    }

    public void setPieza(Pieza pieza) {
        this.pieza = pieza;
    }

    public boolean estaVacia() {
        return pieza == null;
    }

    // --- toString ---

    @Override
    public String toString() {
        if (estaVacia()) return "·";
        return pieza.obtenerRepresentacion();
    }
}
