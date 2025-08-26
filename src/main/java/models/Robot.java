/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Sebastian
 */
public class Robot {
    private int[] posicion;
    private Terreno terreno;
    private int comandosExitosos;
    private int comandosFallidos;
    private List<String> syslog;
    private final int[] posicionInicial;

    public Robot(Terreno terreno) {
        this.posicion = new int[]{0, 0}; // Posición inicial en (0,0)
        this.posicionInicial = new int[]{0, 0}; // Posicion euclediana
        this.comandosExitosos = 0;
        this.comandosFallidos = 0;
        this.syslog = new ArrayList<>();
        this.terreno = terreno;
        
    }

    public int[] getPosicionFinal() {
        return posicion;
    }

    public boolean avanzarEnY(int pasos) {
        return mover(1, pasos);
    }

    public boolean retrocederEnY(int pasos) {
        return mover(1, -pasos);
    }
    
    public boolean avanzarEnX(int pasos) {
        return mover(0, pasos);
    }

    public boolean retrocederEnX(int pasos) {
        return mover(0, -pasos);
    }

    public boolean mover(int direccion, int pasos) {
        int nuevaPosicion = posicion[direccion] + pasos;
        if (nuevaPosicion < 0 || nuevaPosicion >= Terreno.TAMANO || 
            terreno.getCelda(posicion[0], posicion[1]).getEstado() == Celda.ROCA) {
            comandosFallidos++;
            syslog.add("No se puede avanzar más en la dirección actual.\n" + pasos);
            return false;
        }
        posicion[direccion] = nuevaPosicion;
        comandosExitosos++;
        return true;
    }

    public void desactivarMina() {
        if (terreno.getCelda(posicion[0], posicion[1]).getEstado() == Celda.MINA) {
            terreno.setCelda(posicion[0], posicion[1], Celda.ESPACIO_LIBRE);
            comandosExitosos++;
            syslog.add(String.format("Mina desactivada en ( " + posicion[0] + "," +posicion[1])+ ")");
        } else {
            comandosFallidos++;
            syslog.add(String.format("No hay mina para desactivar en ( " + posicion[0] + "," +posicion[1])+ ")");
        }
    }

    public void rescatarHerido() {
        if (terreno.getCelda(posicion[0], posicion[1]).getEstado() ==Celda.HERIDO) {
            terreno.setCelda(posicion[0], posicion[1], Celda.ESPACIO_LIBRE);
            comandosExitosos++;
            syslog.add(String.format("Herido rescatado en ( " + posicion[0] + "," + posicion[1])+ ")");
        } else {
            comandosFallidos++;
            syslog.add(String.format("No hay herido para rescatar e( " + posicion[0] + "," +posicion[1])+ ")");
        }
    }

    public int getComandosExitosos() {
        return comandosExitosos;
    }

    public int getComandosFallidos() {
        return comandosFallidos;
    }

    public String getSyslog() {
        return String.join("\n", syslog);
    }

    public double obtenerDistanciaRecorrida() {
        return Math.sqrt(Math.pow(posicion[0] - posicionInicial[0], 2) + Math.pow(posicion[1] - posicionInicial[1], 2));
    }

    public int[] getPosicion() {
        return posicion;
    }
}

