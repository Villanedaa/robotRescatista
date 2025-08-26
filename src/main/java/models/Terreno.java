/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Sebastian
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


/**
 *
 * @author Sebastian
 */


public class Terreno {
    public static final int TAMANO = 10;
 

    private final Celda[][] matriz;

    public Terreno() {
        matriz = new Celda[TAMANO][TAMANO];
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                matriz[i][j] = new Celda(Celda.ESPACIO_LIBRE);
            }
        }
    }

    public void cargarTerreno(String rutaArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int fila = 0;
            while ((linea = br.readLine()) != null && fila < TAMANO) {
                String[] elementos = linea.split(",");
                for (int columna = 0; columna < TAMANO && columna < elementos.length; columna++) {
                    matriz[fila][columna].setEstado(elementos[columna].charAt(0));
                }
                fila++;
            }
        } catch (IOException e) {
            System.out.println("No senior, Esa ruta no existe");
        }
    }

    public void obtenerMapa(int[] posicionRobot) {
        
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
               
                
                if (i == posicionRobot[0] && j == posicionRobot[1]) {
                    System.out.print("R "); // robot
                } else {
                    System.out.print(matriz[i][j].getEstado() + " ");
                }
                
              
            }
            System.out.println();
        }
        
       
    }

    public Celda getCelda(int fila, int columna) {
        return matriz[fila][columna];
    }

    public void setCelda(int fila, int columna, char estado) {
        matriz[fila][columna].setEstado(estado);
    }
}
