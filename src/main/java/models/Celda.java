/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Sebastian
 */
public class Celda {
    
       public static final char ESPACIO_LIBRE = ' ';
    public static final char MINA = 'B';
    public static final char HERIDO = 'H';
    public static final char ROCA = 'P';
    private char estado;

    public Celda(char  estado) {
        this.estado =  estado;
    }

    public char getEstado() {
        return  estado;
    }

    public void setEstado(char  estado) {
        this. estado =  estado;
    }
}
