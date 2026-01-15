package edu.masanz.da.prog.tronfx;

public class Game {

    private static final int TAM_TABLERO = 20;
    private char[][] matriz;

    private Player player1;
    private Player player2;


    public Game() {
        matriz = new char[TAM_TABLERO][TAM_TABLERO];
        player1 = new Player();
        player2 = new Player();
        inicializar();
    }

    public void inicializar() {
        for (int i = 0; i < TAM_TABLERO; i++) {
            for (int j = 0; j < TAM_TABLERO; j++) {
                if (i == 0 || j == 0 || i == TAM_TABLERO - 1 || j == TAM_TABLERO - 1) {
                    matriz[i][j] = '#'; // Paredes
                } else {
                    matriz[i][j] = '.'; // Espacio vacío
                }
            }
        }
        inicializarJugadores();
    }

    private void inicializarJugadores() {
        player1.setVivo(true);
        player2.setVivo(true);
        while (true) {
            setPosicionAleatoria(player1);
            setPosicionAleatoria(player2);
            if (player1.getFila() != player2.getFila() || player1.getColumna() != player2.getColumna()) {
                setDireccionCentro(player1);
                setDireccionCentro(player2);
                matriz[player1.getFila()][player1.getColumna()] = '1';
                matriz[player2.getFila()][player2.getColumna()] = '2';
                break;
            }
        }
    }

    private void setPosicionAleatoria(Player player) {
        int fila1 = (int)(Math.random() * (TAM_TABLERO - 2)) + 1;
        int columna1 = (int)(Math.random() * (TAM_TABLERO - 2)) + 1;
        player.setPosicion(fila1, columna1);
    }

    private void setDireccionCentro(Player player) {
        int fila = player.getFila();
        int columna = player.getColumna();
        if (Math.abs(fila - TAM_TABLERO / 2) > Math.abs(columna - TAM_TABLERO / 2)) {
            if (fila - TAM_TABLERO / 2 < 0) {
                player.setDireccion('S');
            } else {
                player.setDireccion('N');
            }
        } else {
            if (columna - TAM_TABLERO / 2 < 0) {
                player.setDireccion('E');
            } else {
                player.setDireccion('O');
            }
        }
    }

    public void cambiarJugadorDireccion(int jugador, char direccion) {
        if (jugador == 1) {
            player1.setDireccion(direccion);
        } else {
            player2.setDireccion(direccion);
        }
    }

    public void avanzarJugadores() {
        player1.avanzar();
        player2.avanzar();
        if ( player1.getFila() == player2.getFila() &&
             player1.getColumna() == player2.getColumna() ) {
            player1.muere();
            player2.muere();
            matriz[player1.getFila()][player1.getColumna()] = 'X';
        }else {
            if (matriz[player1.getFila()][player1.getColumna()] != '.') {
                player1.muere();
                matriz[player1.getFila()][player1.getColumna()] = 'V';
            }else {
                matriz[player1.getFila()][player1.getColumna()] = '1';
            }
            if (matriz[player2.getFila()][player2.getColumna()] != '.') {
                player2.muere();
                matriz[player2.getFila()][player2.getColumna()] = 'W';
            }else {
                matriz[player2.getFila()][player2.getColumna()] = '2';
            }
        }
    }

    public boolean juegoTerminado() {
        return !player1.isVivo() || !player2.isVivo();
    }

    public char[][] getMatriz() {
        return matriz;
    }

    public void escribirMatriz() {
        for (int i = 0; i < TAM_TABLERO; i++) {
            for (int j = 0; j < TAM_TABLERO; j++) {
                System.out.print(matriz[i][j]);
            }
            System.out.println();
        }
    }

}
