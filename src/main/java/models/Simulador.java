/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author Sebastian
 */
public class Simulador {
    
    

    public static void ejecutarComandos(Robot robot, String rutaArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                
                String[] partes = linea.split(" ");
                String comando = partes[0];
                try {
                    switch (comando) {
                        case "AVANZAR_Y":
                            int pasosAvanzarY = Integer.parseInt(partes[1]);
                            if (!robot.avanzarEnY(pasosAvanzarY)) {
                                System.out.println("En la fila " + robot.getPosicion()[0] + " hay algo que impide avanzar.");
                            }
                            break;
                        case "RETROCEDER_Y":
                            int pasosRetrocederY = Integer.parseInt(partes[1]);
                            if (!robot.retrocederEnY(pasosRetrocederY)) {
                                System.out.println("No se puede retroceder");
                            }
                            break;
                        case "AVANZAR_X":
                            int pasosAvanzarX = Integer.parseInt(partes[1]);
                            if (!robot.avanzarEnX(pasosAvanzarX)) {
                                System.out.println("En la columna " + robot.getPosicion()[1] + " hay algo que impide avanzar.");
                            }
                            break;
                        case "RETROCEDER_X":
                            int pasosRetrocederX = Integer.parseInt(partes[1]);
                            if (!robot.retrocederEnX(pasosRetrocederX)) {
                                System.out.println("No se puede retroceder mas");
                            }
                            break;
                        case "DESACTIVAR":
                            robot.desactivarMina();
                            break;
                        case "RESCATAR":
                            robot.rescatarHerido();
                            break;
                        case "TERMINAR":
                            obtenerResultados(robot);
                            System.exit(0);
                        default:
                            System.out.println("Línea " + linea + ": comando desconocido.");
                            break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Línea " + linea + ": error en formato de número.");
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo de comandos: " + e.getMessage());
        }
        obtenerResultados(robot);
    }

    private static void obtenerResultados(Robot robot) {
        System.out.println("Resultados de la Simulación:");
        System.out.println("Comandos ejecutados exitosamente: " + robot.getComandosExitosos());
        System.out.println("Comandos fallidos: " + robot.getComandosFallidos());
        System.out.println("SYSLOG:");
        System.out.println(robot.getSyslog());
        System.out.println("Posición final del Robot: (" + robot.getPosicion()[0] + ", " + robot.getPosicion()[1] + ")");
        System.out.println("Distancia recorrida desde el punto inicial: " + robot.obtenerDistanciaRecorrida());
    }
}

