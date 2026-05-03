import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("    --- AJEDREZ---    ");
        System.out.println();

        // 1. Crear jugadores
        Jugador jugadorBlanco = new Jugador(TiposColor.BLANCO);
        Jugador jugadorNegro  = new Jugador(TiposColor.NEGRO);

        // 2. Mostrar piezas iniciales de cada jugador
        System.out.println(jugadorBlanco);
        System.out.println(jugadorNegro);
        System.out.println();

        // 3. Crear tablero
        Tablero tablero = new Tablero(jugadorBlanco, jugadorNegro);
        tablero.imprimir();

        // 4. Bucle del juego
        Scanner teclado = new Scanner(System.in);
        Jugador[] jugadores = { jugadorBlanco, jugadorNegro };
        int turno = 0; // 0 = blancas, 1 = negras

        System.out.println("Introduce movimientos en formato: 'e2 e4'");
        System.out.println("Escribe 'salir' para terminar, 'estado' para ver piezas.");
        System.out.println();

        while (true) {
            Jugador actual = jugadores[turno % 2];
            System.out.print("Turno " + actual.getColor() + " > ");

            String entrada;
            try {
                entrada = teclado.nextLine().trim().toLowerCase();
            } catch (Exception e) {
                break;
            }

            if (entrada.equals("salir")) {
                System.out.println("¡Hasta la próxima partida!");
                break;
            }

            if (entrada.equals("estado")) {
                System.out.println(jugadorBlanco);
                System.out.println(jugadorNegro);
                continue;
            }

            // Parsear la entrada "xy ab" -> origen (x,y) destino (a,b)
            int[] coordenadas = parsearMovimiento(entrada);
            if (coordenadas == null) {
                System.out.println("  ✗ Formato incorrecto. Usa: 'e2 e4'");
                continue;
            }

            int filaO = coordenadas[0];
            int colO  = coordenadas[1];
            int filaD = coordenadas[2];
            int colD  = coordenadas[3];

            boolean exito = tablero.mover(actual, filaO, colO, filaD, colD);

            if (exito) {
                tablero.imprimir();
                System.out.println(jugadorBlanco);
                System.out.println(jugadorNegro);
                System.out.println();
                turno++;
            }
        }

        teclado.close();
    }

    private static int[] parsearMovimiento(String entrada) {
        // Eliminar espacios múltiples
        String[] partes = entrada.split("\\s+");
        if (partes.length != 2) return null;

        int[] coords = new int[4];
        try {
            coords[1] = parsearColumna(partes[0].charAt(0)); // colO
            coords[0] = parsearFila(partes[0].charAt(1));    // filaO
            coords[3] = parsearColumna(partes[1].charAt(0)); // colD
            coords[2] = parsearFila(partes[1].charAt(1));    // filaD
        } catch (Exception e) {
            return null;
        }

        if (coords[0] < 0 || coords[1] < 0 || coords[2] < 0 || coords[3] < 0) {
            return null;
        }

        return coords;
    }


    private static int parsearColumna(char c) {
        if (c >= 'a' && c <= 'h') return c - 'a';
        return -1;
    }


    private static int parsearFila(char c) {
        if (c >= '1' && c <= '8') return c - '1';
        return -1;
    }
}
