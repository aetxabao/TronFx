package edu.masanz.da.prog.tronfx;

public class Player {
    private int fila;
    private int columna;
    private char direccion;
    private boolean vivo;


    public Player() {
        this.fila = 0;
        this.columna = 0;
        this.direccion = 'S';
        this.vivo = true;
    }

    public void setPosicion(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public void setDireccion(char direccion) {
        this.direccion = direccion;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public char getDireccion() {
        return direccion;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void muere() {
        vivo = false;
    }

    public void avanzar() {
        switch (direccion) {
            case 'N':
                fila--;
                break;
            case 'S':
                fila++;
                break;
            case 'E':
                columna++;
                break;
            case 'O':
                columna--;
                break;
        }
    }

}
