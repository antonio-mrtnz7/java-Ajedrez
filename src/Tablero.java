public class Tablero {

    private static final int TAMANIO = 8;
    private Celda[][] celdas;

    private Jugador jugadorBlanco;
    private Jugador jugadorNegro;

    private int filaPeonAlPaso    = -1;
    private int columnaPeonAlPaso = -1;

    public Tablero(Jugador jugadorBlanco, Jugador jugadorNegro) {
        this.jugadorBlanco = jugadorBlanco;
        this.jugadorNegro  = jugadorNegro;
        this.celdas        = new Celda[TAMANIO][TAMANIO];

        for (int f = 0; f < TAMANIO; f++) {
            for (int c = 0; c < TAMANIO; c++) {
                celdas[f][c] = new Celda();
            }
        }

        colocarPiezasIniciales();
    }

    private void colocarPiezasIniciales() {
        colocarFila(jugadorBlanco, 0, 1, TiposColor.BLANCO);
        colocarFila(jugadorNegro,  7, 6, TiposColor.NEGRO);
    }

    private void colocarFila(Jugador jugador, int filaPiezas, int filaPeones, TiposColor color) {
        Pieza[] fila = {
                new Torre(color),
                new Caballo(color),
                new Alfil(color),
                new Reina(color),
                new Rey(color),
                new Alfil(color),
                new Caballo(color),
                new Torre(color)
        };

        for (int c = 0; c < 8; c++) {
            celdas[filaPiezas][c].setPieza(fila[c]);
            celdas[filaPiezas][c].setJugador(jugador);
            jugador.getPiezas().insertar(fila[c]);
        }

        for (int c = 0; c < 8; c++) {
            Peon peon = new Peon(color);
            celdas[filaPeones][c].setPieza(peon);
            celdas[filaPeones][c].setJugador(jugador);
            jugador.getPiezas().insertar(peon);
        }
    }

    public boolean mover(Jugador jugadorActual, int filaO, int colO, int filaD, int colD) {

        if (!enRango(filaO, colO) || !enRango(filaD, colD)) {
            System.out.println("  ✗ Posición fuera del tablero.");
            return false;
        }

        Celda origen  = celdas[filaO][colO];
        Celda destino = celdas[filaD][colD];

        if (origen.estaVacia() || origen.getJugador() != jugadorActual) {
            System.out.println("  ✗ No hay pieza tuya en esa casilla.");
            return false;
        }

        Pieza pieza = origen.getPieza();

        if (!destino.estaVacia() && destino.getJugador() == jugadorActual) {
            System.out.println("  ✗ La casilla destino está ocupada por tu propia pieza.");
            return false;
        }

        if (!pieza.validarMovimiento(filaO, colO, filaD, colD)) {
            System.out.println("  ✗ Movimiento no válido para " + pieza.obtenerRepresentacion());
            return false;
        }

        if (pieza instanceof Peon) {
            if (!validarMovimientoPeon((Peon) pieza, filaO, colO, filaD, colD, jugadorActual, destino)) {
                return false;
            }
        }

        if (!(pieza instanceof Caballo)) {
            if (hayObstruccion(filaO, colO, filaD, colD)) {
                System.out.println("  ✗ Hay piezas en el camino.");
                return false;
            }
        }

        ejecutarMovimiento(jugadorActual, pieza, filaO, colO, filaD, colD, destino);

        if (estaEnJaque(jugadorActual)) {
            System.out.println("  ✗ Ese movimiento deja a tu rey en jaque. Movimiento cancelado.");
            deshacerMovimiento(jugadorActual, pieza, filaO, colO, filaD, colD, destino);
            return false;
        }

        Jugador oponente = (jugadorActual == jugadorBlanco) ? jugadorNegro : jugadorBlanco;
        if (estaEnJaque(oponente)) {
            System.out.println("  JAQUE al rey " + oponente.getColor() + "!");
        }

        return true;
    }

    private boolean validarMovimientoPeon(Peon peon, int filaO, int colO,
                                          int filaD, int colD,
                                          Jugador jugadorActual, Celda destino) {
        int difColumna = Math.abs(colD - colO);

        if (difColumna == 0) {
            if (!destino.estaVacia()) {
                System.out.println("  El peon no puede avanzar: casilla ocupada.");
                return false;
            }
            if (Math.abs(filaD - filaO) == 2) {
                int filaMedio = (filaO + filaD) / 2;
                if (!celdas[filaMedio][colO].estaVacia()) {
                    System.out.println("  El peon no puede avanzar 2: casilla intermedia ocupada.");
                    return false;
                }
            }
        } else {
            boolean capturaAlPaso = (filaD == filaPeonAlPaso && colD == columnaPeonAlPaso);
            if (destino.estaVacia() && !capturaAlPaso) {
                System.out.println("  El peon solo captura en diagonal si hay pieza enemiga.");
                return false;
            }
            if (!destino.estaVacia() && destino.getJugador() == jugadorActual) {
                System.out.println("  No puedes capturar tu propia pieza.");
                return false;
            }
        }
        return true;
    }

    private boolean hayObstruccion(int filaO, int colO, int filaD, int colD) {
        int pasoFila = Integer.compare(filaD, filaO);
        int pasoCol  = Integer.compare(colD, colO);

        int f = filaO + pasoFila;
        int c = colO  + pasoCol;

        while (f != filaD || c != colD) {
            if (!celdas[f][c].estaVacia()) return true;
            f += pasoFila;
            c += pasoCol;
        }
        return false;
    }

    private void ejecutarMovimiento(Jugador jugadorActual, Pieza pieza,
                                    int filaO, int colO, int filaD, int colD,
                                    Celda destino) {
        Jugador oponente = (jugadorActual == jugadorBlanco) ? jugadorNegro : jugadorBlanco;

        filaPeonAlPaso    = -1;
        columnaPeonAlPaso = -1;

        if (!destino.estaVacia()) {
            Pieza piezaCapturada = destino.getPieza();
            oponente.registrarPiezaComida(piezaCapturada);
            System.out.println("  " + jugadorActual.getColor() + " captura " + piezaCapturada);
        }

        if (pieza instanceof Peon && Math.abs(colD - colO) == 1 && destino.estaVacia()) {
            Celda celdaPeonCapturado = celdas[filaO][colD];
            if (!celdaPeonCapturado.estaVacia()) {
                Pieza peonCapturado = celdaPeonCapturado.getPieza();
                oponente.registrarPiezaComida(peonCapturado);
                celdaPeonCapturado.setPieza(null);
                celdaPeonCapturado.setJugador(null);
                System.out.println("  Captura al paso: " + peonCapturado);
            }
        }

        destino.setPieza(pieza);
        destino.setJugador(jugadorActual);
        celdas[filaO][colO].setPieza(null);
        celdas[filaO][colO].setJugador(null);

        if (pieza instanceof Peon) {
            Peon peon = (Peon) pieza;
            if (Math.abs(filaD - filaO) == 2) {
                filaPeonAlPaso    = filaD;
                columnaPeonAlPaso = colD;
            }
            peon.setPrimerMovimiento(false);
        }
    }

    private void deshacerMovimiento(Jugador jugadorActual, Pieza pieza,
                                    int filaO, int colO, int filaD, int colD,
                                    Celda destinoOriginal) {
        celdas[filaO][colO].setPieza(pieza);
        celdas[filaO][colO].setJugador(jugadorActual);
        celdas[filaD][colD].setPieza(destinoOriginal.getPieza());
        celdas[filaD][colD].setJugador(destinoOriginal.getJugador());
    }

    public boolean estaEnJaque(Jugador jugador) {
        int reyFila = -1, reyCol = -1;
        for (int f = 0; f < TAMANIO; f++) {
            for (int c = 0; c < TAMANIO; c++) {
                Celda celda = celdas[f][c];
                if (!celda.estaVacia() && celda.getJugador() == jugador
                        && celda.getPieza() instanceof Rey) {
                    reyFila = f;
                    reyCol  = c;
                }
            }
        }
        if (reyFila == -1) return false;

        Jugador oponente = (jugador == jugadorBlanco) ? jugadorNegro : jugadorBlanco;
        for (int f = 0; f < TAMANIO; f++) {
            for (int c = 0; c < TAMANIO; c++) {
                Celda celda = celdas[f][c];
                if (!celda.estaVacia() && celda.getJugador() == oponente) {
                    Pieza p = celda.getPieza();
                    if (p.validarMovimiento(f, c, reyFila, reyCol)) {
                        if (p instanceof Caballo) return true;
                        if (!hayObstruccion(f, c, reyFila, reyCol)) return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean enRango(int fila, int col) {
        return fila >= 0 && fila < TAMANIO && col >= 0 && col < TAMANIO;
    }

    public Celda getCelda(int fila, int col) {
        return celdas[fila][col];
    }

    public void imprimir() {
        System.out.println();
        System.out.println("    a  b  c  d  e  f  g  h");
        System.out.println("  +--+--+--+--+--+--+--+--+");

        for (int f = TAMANIO - 1; f >= 0; f--) {
            System.out.print((f + 1) + " |");
            for (int c = 0; c < TAMANIO; c++) {
                String simbolo = celdas[f][c].toString();
                System.out.print(simbolo + " |");
            }
            System.out.println(" " + (f + 1));
            if (f > 0) System.out.println("  +--+--+--+--+--+--+--+--+");
        }

        System.out.println("  +--+--+--+--+--+--+--+--+");
        System.out.println("    a  b  c  d  e  f  g  h");
        System.out.println();
    }
}