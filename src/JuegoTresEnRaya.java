public class JuegoTresEnRaya {

    private char[][] tablero;

    public JuegoTresEnRaya() {
        tablero = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = ' ';
            }
        }
    }

    public char[][] getTablero() {
        return tablero;
    }

    public boolean hacerMovimiento(int fila, int columna, char jugador) {

        if (tablero[fila][columna] == ' ') {
            tablero[fila][columna] = jugador;
            return true;
        }

        return false;
    }

    public boolean tableroLleno() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (tablero[i][j] == ' ') {
                    return false;
                }
            }
        }

        return true;
    }

    public char verificarGanador() {

        for (int i = 0; i < 3; i++) {

            if (tablero[i][0] != ' ' &&
                    tablero[i][0] == tablero[i][1] &&
                    tablero[i][1] == tablero[i][2]) {

                return tablero[i][0];
            }

            if (tablero[0][i] != ' ' &&
                    tablero[0][i] == tablero[1][i] &&
                    tablero[1][i] == tablero[2][i]) {

                return tablero[0][i];
            }
        }

        if (tablero[0][0] != ' ' &&
                tablero[0][0] == tablero[1][1] &&
                tablero[1][1] == tablero[2][2]) {

            return tablero[0][0];
        }

        if (tablero[0][2] != ' ' &&
                tablero[0][2] == tablero[1][1] &&
                tablero[1][1] == tablero[2][0]) {

            return tablero[0][2];
        }

        return ' ';
    }

    // UTILIDAD
    // IA = O = +1
    // Humano = X = -1
    // Empate = 0

    private int minimax(boolean esMax) {

        char ganador = verificarGanador();

        if (ganador == 'O') return 1;
        if (ganador == 'X') return -1;
        if (tableroLleno()) return 0;

        if (esMax) {

            int mejor = Integer.MIN_VALUE;

            for (int i = 0; i < 3; i++) {

                for (int j = 0; j < 3; j++) {

                    if (tablero[i][j] == ' ') {

                        tablero[i][j] = 'O';

                        mejor = Math.max(mejor,
                                minimax(false));

                        tablero[i][j] = ' ';
                    }
                }
            }

            return mejor;

        } else {

            int mejor = Integer.MAX_VALUE;

            for (int i = 0; i < 3; i++) {

                for (int j = 0; j < 3; j++) {

                    if (tablero[i][j] == ' ') {

                        tablero[i][j] = 'X';

                        mejor = Math.min(mejor,
                                minimax(true));

                        tablero[i][j] = ' ';
                    }
                }
            }

            return mejor;
        }
    }

    public int[] mejorMovimientoIA() {

        int mejorValor = Integer.MIN_VALUE;

        int[] movimiento = {-1, -1};

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (tablero[i][j] == ' ') {

                    tablero[i][j] = 'O';

                    int valor = minimax(false);

                    tablero[i][j] = ' ';

                    if (valor > mejorValor) {

                        mejorValor = valor;

                        movimiento[0] = i;
                        movimiento[1] = j;
                    }
                }
            }
        }

        return movimiento;
    }
}