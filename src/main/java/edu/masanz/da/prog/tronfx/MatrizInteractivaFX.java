package edu.masanz.da.prog.tronfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MatrizInteractivaFX extends Application {

    private static final Color[] COLORES = {
            Color.BLACK,
            Color.WHITE,
            Color.BLUE,
            Color.GREEN,
            Color.CYAN,
            Color.LIME,
            Color.BROWN,
    };

    private static final char[] VALORES = {'#', '.', '1', '2', 'V', 'W', 'X'};

    private static final int TAMANO_CELDA = 10;
    private GridPane gridPane;

    private Label infoLabel;

    private Game game;

    private Timeline timeline;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setStyle("-fx-background-color: white;");

        infoLabel = new Label("¡Has ganado!");
        infoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        infoLabel.setVisible(false);

        StackPane stackPane = new StackPane(gridPane, infoLabel);

        game = new Game();
        char[][] matriz = game.getMatriz();
        pintarMatriz(matriz);

        Scene scene = new Scene(stackPane, 200, 200);

        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case SPACE -> {
                    if (game.juegoTerminado()) {
                        System.out.println("Resetea");
                        game.inicializar();
                        pintarMatriz(matriz);
                    }else {
                        System.out.println("Empieza");
                        timeline.play();
                    }
                }
                case W -> game.cambiarJugadorDireccion(1, 'N');
                case S -> game.cambiarJugadorDireccion(1, 'S');
                case A -> game.cambiarJugadorDireccion(1, 'O');
                case D -> game.cambiarJugadorDireccion(1, 'E');
                case UP -> game.cambiarJugadorDireccion(2, 'N');
                case DOWN -> game.cambiarJugadorDireccion(2, 'S');
                case LEFT -> game.cambiarJugadorDireccion(2, 'O');
                case RIGHT -> game.cambiarJugadorDireccion(2, 'E');
            }
        });

        stage.setResizable(false);
        stage.setTitle("TronFx");
        stage.setScene(scene);
        stage.show();

        timeline = new Timeline(
                new KeyFrame(Duration.millis(300.0), e -> {
                    game.avanzarJugadores();
                    pintarMatriz(matriz);
                    if (game.juegoTerminado()) {
                        System.out.println("Termina");
                        timeline.stop();
                    }
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);

    }

    public void pintarMatriz(char[][] matriz) {
        gridPane.getChildren().clear();

        int filas = matriz.length;
        int cols = matriz[0].length;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < cols; j++) {
                char valor = matriz[i][j];

                Rectangle fondo = new Rectangle(TAMANO_CELDA, TAMANO_CELDA);
                fondo.setFill(obtenerColorSegunValor(valor));
                StackPane celda = new StackPane(fondo);

                gridPane.add(celda, j, i);
            }
        }
    }

    private Color obtenerColorSegunValor(char letra) {
        int index = 0;
        for (int i = 0; i < VALORES.length; i++) {
            if (VALORES[i] == letra) {
                index = i;
                break;
            }
        }
        return COLORES[index];
    }

}
