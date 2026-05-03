
public class Jugador implements Color {

    private TiposColor color;
    private ListaOrdenada<Pieza> piezas;
    private ListaOrdenada<Pieza> comidas;

    public Jugador(TiposColor color) {
        this.color   = color;
        this.piezas  = new ListaOrdenada<Pieza>();
        this.comidas = new ListaOrdenada<Pieza>();

        crearPiezasIniciales();
    }

    private void crearPiezasIniciales() {
        // 1 rey
        piezas.insertar(new Rey(color));

        // 1 reina
        piezas.insertar(new Reina(color));

        // 2 alfiles
        piezas.insertar(new Alfil(color));
        piezas.insertar(new Alfil(color));

        // 2 caballos
        piezas.insertar(new Caballo(color));
        piezas.insertar(new Caballo(color));

        // 2 torres
        piezas.insertar(new Torre(color));
        piezas.insertar(new Torre(color));

        // 8 peones
        for (int i = 0; i < 8; i++) {
            piezas.insertar(new Peon(color));
        }
    }

    // --- Interfaz Color ---

    @Override
    public void setColor(TiposColor color) {
        this.color = color;
    }

    @Override
    public TiposColor getColor() {
        return this.color;
    }

    // --- Getters ---

    public ListaOrdenada<Pieza> getPiezas() {
        return piezas;
    }

    public ListaOrdenada<Pieza> getComidas() {
        return comidas;
    }



    public void registrarPiezaComida(Pieza pieza) {
        boolean eliminada = piezas.eliminar(pieza);
        if (eliminada) {
            comidas.insertar(pieza);
        }
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Jugador ").append(color).append("\n");
        sb.append("  Piezas en juego (").append(piezas.getTamanio()).append("): ");
        sb.append(piezas.toString()).append("\n");
        sb.append("  Piezas comidas  (").append(comidas.getTamanio()).append("): ");
        sb.append(comidas.toString());
        return sb.toString();
    }
}
