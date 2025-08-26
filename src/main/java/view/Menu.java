/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;


/**
 *
 * @author Sebastian
 */

import java.util.Scanner;
import models.Robot;
import models.Simulador;
import models.Terreno;


public class Menu {
    private  Terreno terreno;
    private Robot robot;

    public Menu() {
        terreno = new Terreno();
        robot = new Robot(terreno);
    }
    
    public void mostrarMenu() {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("--- Menú de Usuario ---");
            System.out.println("1. Cargar mapa");
            System.out.println("2. Ver mapa actual");
            System.out.println("3. Cargar y ejecutar programa");
            System.out.println("4. Terminar simulación");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            switch (opcion) {
                case 1:
                    cargarMapa();
                    break;
                case 2:
                    verMapa();
                    break;
                case 3:
                    cargarYEjecutarPrograma();
                    break;
                case 4:
                    System.out.println("Terminando ");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
                    
                    
            }
        } while (opcion != 4);
    }
    
    
    
    

   public void cargarMapa() {

        terreno.cargarTerreno("mapa.txt"); //accede al archivo del mapa
        
        robot = new Robot(terreno); // Reiniciar la posición del robot
        
    }

    public void verMapa() {
       
        terreno.obtenerMapa(robot.getPosicion());
    }

   public void cargarYEjecutarPrograma() {
       
        Simulador.ejecutarComandos(robot, "comandos.txt");
       //accede  al archivo
    }

    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.mostrarMenu();
    }
}