
import java.util.Random;
import java.util.Scanner;
import util.coloresANSI;

public class Oldiland {

    public static void main(String[] args) {

            Scanner teclado = new Scanner(System.in);
            Random random = new Random();
           
           
            
            // Estado inicial del jugador
            int salud = 100;
            int energia = 100;
            int comida = 5;
            int agua = 5;
            int madera = 0;
            int cuerda = 0;
            
            boolean jugando = true;
            
            System.out.println(coloresANSI.CIAN + coloresANSI.NEGRITA);
            System.out.println("========================================");
            System.out.println("              THE OLD ISLAND             ");
            System.out.println("========================================");
            System.out.println(coloresANSI.RESET);
            
            System.out.println(coloresANSI.AZUL + "Has naufragado en una isla.");
            System.out.println(coloresANSI.AZUL + "Ahora debes, explorar, cazar, construir e intentar sobrevivir a esta isla, buena suerte guerrero!!!");
            System.out.println();
            
            while (jugando && salud > 0) {
                
            // Tabla de estado del jugador
            System.out.println(coloresANSI.CIAN + coloresANSI.NEGRITA);
            System.out.println("╔══════════════════════════════════╗");
            System.out.println("║       ESTADO DEL JUGADOR         ║");
            System.out.println("╠════════════════╦═════════════════╣");
            System.out.println("║    RECURSO     ║    CANTIDAD     ║");
            System.out.println("╠════════════════╬═════════════════╣");
                
            System.out.printf(coloresANSI.ROJO + "║ %-14s ║ %15d ║%n", "Salud", salud);
            System.out.printf(coloresANSI.AMARILLO + "║ %-14s ║ %15d ║%n", "Energia", energia);
            System.out.printf(coloresANSI.VERDE + "║ %-14s ║ %15d ║%n", "Comida", comida);
            System.out.printf(coloresANSI.AZUL + "║ %-14s ║ %15d ║%n", "Agua", agua);
            System.out.printf(coloresANSI.CIAN + "║ %-14s ║ %15d ║%n", "Madera", madera);
            System.out.printf(coloresANSI.CIAN + "║ %-14s ║ %15d ║%n", "Cuerda", cuerda);
            System.out.println(coloresANSI.RESET + "╚════════════════╩═════════════════╝");
                
            // Menu de acciones
            System.out.println(coloresANSI.AMARILLO + coloresANSI.NEGRITA);
            System.out.println("╔══════════════════════════════════╗");
            System.out.println("║          MENU DE ACCIONES        ║");
            System.out.println("╠══════════════════════════════════╣");
            System.out.println(coloresANSI.VERDE + "║  [1] Buscar comida               ║");
            System.out.println(coloresANSI.AZUL + "║  [2] Buscar agua                 ║");
            System.out.println(coloresANSI.CIAN + "║  [3] Explorar la isla            ║");
            System.out.println(coloresANSI.AMARILLO + "║  [4] Descansar                   ║");
            System.out.println(coloresANSI.VERDE + "║  [5] Construir una balsa         ║");
            System.out.println(coloresANSI.ROJO + "║  [6] Salir del juego             ║");
            System.out.println(coloresANSI.RESET + "╚══════════════════════════════════╝");
                
            System.out.print("Elige una opcion: ");
            int opcion = teclado.nextInt();
                
                switch (opcion) {
                    
                    case 1 -> {
                        if (energia >= 20) {
                            int encontrada = random.nextInt(10) + 1;
                            comida += encontrada;
                            energia -= 20;
                            System.out.println(coloresANSI.VERDE
                                    + "Has encontrado " + encontrada
                                    + " unidades de comida." + coloresANSI.RESET);
                        } else {
                            System.out.println(coloresANSI.ROJO
                                    + "No tienes energia." + coloresANSI.RESET);
                        }
                    }
                    
                    case 2 -> {
                        if (energia >= 20) {
                            int encontrada = random.nextInt(10) + 1;
                            agua += encontrada;
                            energia -= 20;
                            System.out.println(coloresANSI.AZUL
                                    + "Has encontrado " + encontrada
                                    + " unidades de agua." + coloresANSI.RESET);
                        } else {
                            System.out.println(coloresANSI.ROJO
                                    + "Tu energia es insuficiente." + coloresANSI.RESET);
                        }
                    }
                    
                    case 3 -> {
                        if (energia >= 20) {
                            energia -= 20;
                            int resultado = random.nextInt(5);
                            if (resultado != 0) {
                            if (resultado == 1) {
                                    cuerda += 1;
                            System.out.println(coloresANSI.VERDE
                                     + "Enhorabuena, ahora tienes una cuerda." + coloresANSI.RESET);
                        } else {
                            salud -= 1;
                                System.out.println(coloresANSI.ROJO
                                    + "Te has lastimado. Pierdes 1 de vida."
                                    + coloresANSI.RESET);
                                }       
                        } else {
                            madera += 3;
                                System.out.println(coloresANSI.VERDE
                                    + "Obtienes 3 unidades de madera."
                                    + coloresANSI.RESET);
                            }
                        } else {
                            System.out.println(coloresANSI.ROJO
                                    + "Necesitas descansar, te hace falta energia" + coloresANSI.RESET);
                        }
                    }
                     
                    case 4 -> {
                        energia += 30;
                        if (energia > 100) {
                            energia = 100;
                        }
                        System.out.println(coloresANSI.AMARILLO
                                + "Muy bien!, descansaste y recuperaste energia."
                                + coloresANSI.RESET);
                    }
                    
                    case 5 -> {
                        if (madera >= 4 && cuerda >= 2) {
                            madera -= 4;
                            cuerda -= 2;
                            System.out.println(coloresANSI.VERDE + coloresANSI.NEGRITA
                                    + "Conseguiste construir una balsa."
                                    + coloresANSI.RESET);
                            System.out.println(coloresANSI.VERDE
                                    + "¡¡Lograste sobrevivir a la isla, estas preparado para mas!!"
                                    + coloresANSI.RESET);
                            jugando = false;
                        } else {
                            System.out.println(coloresANSI.ROJO
                                    + "Materiales insuficientes, no seria posible construir."
                                    + coloresANSI.RESET);
                            System.out.println("Necesitas 4 de madera y 2 de cuerda.");
                        }
                    }
                    
                    case 6 -> {
                        jugando = false;
                        System.out.println(coloresANSI.AMARILLO
                                + "Has abandonado el juego, no lograste sobrevivir a la isla." + coloresANSI.RESET);

                    }
                }
                    if (opcion < 1 || opcion > 6) {
                        System.out.println(coloresANSI.ROJO + "Opcion no valida." + coloresANSI.RESET);
                    }
                
                // Consumo de comida y agua al final del turno
                if (jugando) {
                    
                    if (comida > 0) {
                        comida--;
                    } else {
                        salud -= +26;
                        System.out.println(coloresANSI.ROJO
                                + "No tienes comida. Pierdes vida." + coloresANSI.RESET);
                    }
                    if (agua > 0) {
                        agua--;
                    } else {
                        salud -= +26;
                        System.out.println(coloresANSI.ROJO
                                + "No tienes agua, estas cerca de morir." + coloresANSI.RESET);
                    }
                    if (salud > 0) {
                        System.out.println(coloresANSI.CIAN + "Fin del turno." + coloresANSI.RESET);
                    }
                }
            }
            
        // Resultado final
         if (salud <= 0) {
            System.out.println(coloresANSI.ROJO + coloresANSI.NEGRITA);
            System.out.println("========================================");
            System.out.println("       HAS PERDIDO LA PARTIDA");
            System.out.println("                 :c                     ");
            System.out.println("========================================");
            System.out.println(coloresANSI.RESET);
            System.out.println("No has sobrevivido a la isla.");
                
            }
        }
    }


