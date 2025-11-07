/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

/**
 *
 * @author garri
 */

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class cliente {
    public static void main(String[] args) {
        String host = "192.168.1.11"; // cambiar cuando configures tu IP del servidor
        int puerto = 5000;
        System.out.println("=== Cliente Iniciado ===");

        try (Socket socket = new Socket(host, puerto)) {
            System.out.println("Conectado al servidor.");

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in);

            // Hilo para recibir mensajes
            Thread recibir = new Thread(() -> {
                try {
                    String mensaje;
                    while ((mensaje = entrada.readLine()) != null) {
                        System.out.println("Servidor: " + mensaje);
                    }
                } catch (IOException e) {
                    System.out.println("Conexión finalizada por el servidor.");
                }
            });
            recibir.start();

            // Enviar mensajes
            while (true) {
                String texto = scanner.nextLine();
                salida.println(texto);
                if (texto.equalsIgnoreCase("salir")) break;
            }

            socket.close();
            System.out.println("Cliente cerrado.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}